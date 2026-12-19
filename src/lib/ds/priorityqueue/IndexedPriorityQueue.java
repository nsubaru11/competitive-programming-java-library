package lib.ds.priorityqueue;

import java.util.*;
import java.util.function.*;

import lib.util.function.*;

/**
 * 添字 {@code 0 <= i < n} ごとにコストを持つ4分ヒープです。同順位では小さい添字を優先します。
 * コストは非 null とし、既定では自然順で比較します。配列・コレクションから構築すると走査順に全添字を登録します。
 * <p>{@code poll}・{@code remove} 後も最後のコストを保持し、{@code clear} で全添字を未追加に戻します。
 * {@code get} はキュー内、{@code getCost}・{@code hasCost} は取り出し済みも対象です。
 * <p>対象のない取得・取り出しは {@code NoSuchElementException} を投げ、{@code OrDefault} 版は既定値を返します。
 * 走査と {@code toString} は内部配列の順です。
 */
@SuppressWarnings("unchecked")
public final class IndexedPriorityQueue<T> implements Iterable<T> {
	public final int indexCount;
	private final ObjIntComparator<? super T> comparator;
	private final int[] heap, position;
	private final T[] cost;
	private int size, unsortedCount, stamp;

	public IndexedPriorityQueue(final int n) {
		this(n, false);
	}

	public IndexedPriorityQueue(final int n, final boolean isDescendingOrder) {
		this(n, naturalComparator(isDescendingOrder));
	}

	public IndexedPriorityQueue(final int n, final Comparator<? super T> comparator) {
		this(n, adapt(comparator));
	}

	public IndexedPriorityQueue(final int n, final ObjIntComparator<? super T> comparator) {
		this.comparator = Objects.requireNonNull(comparator);
		indexCount = n;
		heap = new int[n];
		position = new int[n];
		cost = (T[]) new Object[n];
		stamp = -1;
	}

	public IndexedPriorityQueue(final T[] costs) {
		this(costs, false);
	}

	public IndexedPriorityQueue(final T[] costs, final boolean isDescendingOrder) {
		this(costs, naturalComparator(isDescendingOrder));
	}

	public IndexedPriorityQueue(final T[] costs, final Comparator<? super T> comparator) {
		this(costs, adapt(comparator));
	}

	public IndexedPriorityQueue(final T[] costs, final ObjIntComparator<? super T> comparator) {
		this(costs.length, comparator);
		System.arraycopy(costs, 0, cost, 0, costs.length);
		build();
	}

	public IndexedPriorityQueue(final Collection<? extends T> costs) {
		this(costs, false);
	}

	public IndexedPriorityQueue(final Collection<? extends T> costs, final boolean isDescendingOrder) {
		this(costs, naturalComparator(isDescendingOrder));
	}

	public IndexedPriorityQueue(final Collection<? extends T> costs, final Comparator<? super T> comparator) {
		this(costs, adapt(comparator));
	}

	public IndexedPriorityQueue(final Collection<? extends T> costs, final ObjIntComparator<? super T> comparator) {
		this(costs.size(), comparator);
		final Iterator<? extends T> it = costs.iterator();
		for (int i = 0; i < indexCount; i++) cost[i] = it.next();
		build();
	}

	public IndexedPriorityQueue(final IndexedPriorityQueue<T> other) {
		comparator = other.comparator;
		indexCount = other.indexCount;
		heap = other.heap.clone();
		position = other.position.clone();
		cost = other.cost.clone();
		size = other.size;
		unsortedCount = other.unsortedCount;
		stamp = other.stamp;
	}

	private static <T> Comparator<? super T> naturalComparator(final boolean isDescendingOrder) {
		return isDescendingOrder ? (Comparator<? super T>) Comparator.reverseOrder() : (Comparator<? super T>) Comparator.naturalOrder();
	}

	private static <T> ObjIntComparator<T> adapt(final Comparator<? super T> comparator) {
		Objects.requireNonNull(comparator);
		return (a, i, b, j) -> comparator.compare(a, b);
	}

	public int size() {
		return size;
	}

	/** キューの要素数にかかわらず、使用できる添字の総数 n を返します。 */
	public int indexCount() {
		return indexCount;
	}

	public boolean isEmpty() {
		return size == 0;
	}

	public boolean containsIndex(final int i) {
		return isActive(i);
	}

	public boolean hasCost(final int i) {
		return !isUnseen(i);
	}

	public T get(final int i) {
		if (!isActive(i)) throw new NoSuchElementException();
		return cost[i];
	}

	public T getOrDefault(final int i, final T defaultValue) {
		return isActive(i) ? cost[i] : defaultValue;
	}

	public T getCost(final int i) {
		if (isUnseen(i)) throw new NoSuchElementException();
		return cost[i];
	}

	public T getCostOrDefault(final int i, final T defaultValue) {
		return isUnseen(i) ? defaultValue : cost[i];
	}

	public T peek() {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		return cost[heap[0]];
	}

	public T peekOrDefault(final T defaultValue) {
		return isEmpty() ? defaultValue : peek();
	}

	public int peekIndex() {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		return heap[0];
	}

	public int peekIndexOrDefault(final int defaultIndex) {
		return isEmpty() ? defaultIndex : peekIndex();
	}

	public T peekSecond() {
		return cost[peekSecondIndex()];
	}

	public T peekSecondOrDefault(final T defaultValue) {
		return size < 2 ? defaultValue : peekSecond();
	}

	public int peekSecondIndex() {
		if (size < 2) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		int best = 1;
		final int end = Math.min(5, size);
		for (int j = 2; j < end; j++) if (precedes(heap[j], heap[best])) best = j;
		return heap[best];
	}

	public int peekSecondIndexOrDefault(final int defaultIndex) {
		return size < 2 ? defaultIndex : peekSecondIndex();
	}

	/** コストを設定し、キューに追加した場合だけ true を返します。 */
	public boolean set(final int i, final T c) {
		if (!isActive(i)) {
			append(i, c);
			return true;
		}
		final int order = comparator.compare(c, i, cost[i], i);
		cost[i] = c;
		if (order == 0) return false;
		final int p = position[i], sortedSize = size - unsortedCount;
		if (p >= sortedSize) return false;
		if (order < 0) siftUp(i, p);
		else siftDown(i, p, sortedSize);
		return false;
	}

	/** キュー内なら変更せず false、そうでなければ追加して true を返します。 */
	public boolean add(final int i, final T c) {
		if (isActive(i)) return false;
		append(i, c);
		return true;
	}

	/** 未追加か、優先度が上がる場合に更新して true を返します。取り出し済みなら更新しません。 */
	public boolean relax(final int i, final T c) {
		if (isRemoved(i)) return false;
		if (!isActive(i)) {
			append(i, c);
			return true;
		}
		if (comparator.compare(c, i, cost[i], i) >= 0) return false;
		final int p = position[i];
		cost[i] = c;
		if (p < size - unsortedCount) siftUp(i, p);
		return true;
	}

	public T poll() {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		final int i = heap[0];
		final T c = cost[i];
		position[i] = stamp;
		if (--size > 0) siftDown(heap[size], 0, size);
		return c;
	}

	public T pollOrDefault(final T defaultValue) {
		return isEmpty() ? defaultValue : poll();
	}

	public int pollIndex() {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		final int i = heap[0];
		position[i] = stamp;
		if (--size > 0) siftDown(heap[size], 0, size);
		return i;
	}

	public int pollIndexOrDefault(final int defaultIndex) {
		return isEmpty() ? defaultIndex : pollIndex();
	}

	/** 先頭の添字のコストを置き換え、元のコストを返します。 */
	public T replaceTop(final T c) {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		final int i = heap[0];
		final T old = cost[i];
		cost[i] = c;
		siftDown(i, 0, size);
		return old;
	}

	public boolean remove(final int i) {
		if (!isActive(i)) return false;
		if (position[i] >= size - unsortedCount) {
			removeUnsorted(i);
			return true;
		}
		if (unsortedCount > 0) ensureHeapProperty();
		final int p = position[i];
		position[i] = stamp;
		if (--size != p) {
			final int j = heap[size];
			if (precedes(j, i)) siftUp(j, p);
			else siftDown(j, p, size);
		}
		return true;
	}

	public IndexedPriorityQueue<T> fill(final T c) {
		clear();
		Arrays.fill(cost, c);
		build();
		return this;
	}

	/** 全添字を {@code init(i)} のコストで登録し直します。 */
	public IndexedPriorityQueue<T> setAll(final IntFunction<? extends T> init) {
		clear();
		for (int i = 0; i < indexCount; i++) cost[i] = init.apply(i);
		build();
		return this;
	}

	public void clear() {
		size = unsortedCount = 0;
		stamp--;
	}

	public Iterator<T> iterator() {
		return new Iterator<>() {
			private int i;

			public boolean hasNext() {
				return i < size;
			}

			public T next() {
				if (!hasNext()) throw new NoSuchElementException();
				return cost[heap[i++]];
			}
		};
	}

	public String toString() {
		if (isEmpty()) return "";
		final StringBuilder sb = new StringBuilder();
		sb.append(cost[heap[0]]);
		for (int i = 1; i < size; i++) sb.append(' ').append(cost[heap[i]]);
		return sb.toString();
	}

	private void build() {
		size = unsortedCount = indexCount;
		for (int i = 0; i < size; i++) heap[i] = position[i] = i;
	}

	private boolean precedes(final int i, final int j) {
		final int order = comparator.compare(cost[i], i, cost[j], j);
		return order < 0 || order == 0 && i < j;
	}

	private void append(final int i, final T c) {
		cost[i] = c;
		heap[size] = i;
		position[i] = size++;
		unsortedCount++;
	}

	private void removeUnsorted(final int i) {
		final int p = position[i];
		position[i] = stamp;
		unsortedCount--;
		if (--size != p) {
			final int j = heap[size];
			heap[p] = j;
			position[j] = p;
		}
	}

	private boolean isActive(final int i) {
		final int p = position[i];
		return p >= 0 && p < size && heap[p] == i;
	}

	private boolean isRemoved(final int i) {
		return position[i] == stamp;
	}

	private boolean isUnseen(final int i) {
		return !isActive(i) && !isRemoved(i);
	}

	private void ensureHeapProperty() {
		final int log2N = 31 - Integer.numberOfLeadingZeros(size);
		final int heapifyCost = size * 2 - 2 * log2N;
		final int incrementalCost = unsortedCount <= 100 ? getIncrementalCostStrict() : getIncrementalCostApprox();
		if (heapifyCost < incrementalCost) heapify();
		else for (int p = size - unsortedCount; p < size; p++) siftUp(heap[p], p);
		unsortedCount = 0;
	}

	private int getIncrementalCostStrict() {
		int c = 0;
		final int sortedSize = size - unsortedCount;
		for (int i = 1; i <= unsortedCount; i++) c += 31 - Integer.numberOfLeadingZeros(sortedSize + i);
		return c;
	}

	private int getIncrementalCostApprox() {
		final int averageSize = size - unsortedCount + (unsortedCount >> 1);
		if (averageSize == 0) return 0;
		return unsortedCount * (31 - Integer.numberOfLeadingZeros(averageSize));
	}

	private void heapify() {
		for (int p = (size - 2) >> 2; p >= 0; p--) siftDown(heap[p], p, size);
	}

	private void siftUp(final int i, int p) {
		while (p > 0) {
			final int q = (p - 1) >> 2, j = heap[q];
			if (!precedes(i, j)) break;
			heap[p] = j;
			position[j] = p;
			p = q;
		}
		heap[p] = i;
		position[i] = p;
	}

	private void siftDown(final int i, int p, final int n) {
		int c;
		while ((c = (p << 2) + 1) < n) {
			int q = c;
			final int end = Math.min(c + 4, n);
			for (int k = c + 1; k < end; k++) if (precedes(heap[k], heap[q])) q = k;
			final int j = heap[q];
			if (precedes(i, j)) break;
			heap[p] = j;
			position[j] = p;
			p = q;
		}
		heap[p] = i;
		position[i] = p;
	}
}
