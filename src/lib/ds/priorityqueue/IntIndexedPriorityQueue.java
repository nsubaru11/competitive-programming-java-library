package lib.ds.priorityqueue;

import java.util.*;
import java.util.function.*;

import lib.ds.*;
import lib.util.function.*;

/**
 * 添字 {@code 0 <= i < n} ごとにコストを持つ4分ヒープです。同順位では小さい添字を優先します。
 * 配列・コレクションから構築すると走査順に全添字を登録します。
 * <p>{@code poll}・{@code remove} 後も最後のコストを保持し、{@code clear} で全添字を未追加に戻します。
 * {@code get} はキュー内、{@code getCost}・{@code hasCost} は取り出し済みも対象です。
 * <p>対象のない取得・取り出しは {@code NoSuchElementException} を投げ、{@code OrDefault} 版は既定値を返します。
 * 走査と {@code toString} は内部配列の順です。
 */
public final class IntIndexedPriorityQueue implements IntCollection {
	public final int indexCount;
	private final int flip;
	private final IntIntComparator comparator;
	private final long[] heap;
	private final int[] position, cost;
	private int size, unsortedCount, stamp;

	public IntIndexedPriorityQueue(final int n) {
		this(n, false, null);
	}

	public IntIndexedPriorityQueue(final int n, final boolean isDescendingOrder) {
		this(n, isDescendingOrder, null);
	}

	public IntIndexedPriorityQueue(final int n, final IntComparator comparator) {
		this(n, false, adapt(comparator));
	}

	public IntIndexedPriorityQueue(final int n, final IntIntComparator comparator) {
		this(n, false, Objects.requireNonNull(comparator));
	}

	public IntIndexedPriorityQueue(final int[] costs) {
		this(costs, false);
	}

	public IntIndexedPriorityQueue(final int[] costs, final boolean isDescendingOrder) {
		this(costs.length, isDescendingOrder, null);
		System.arraycopy(costs, 0, cost, 0, costs.length);
		build();
	}

	public IntIndexedPriorityQueue(final int[] costs, final IntComparator comparator) {
		this(costs.length, false, adapt(comparator));
		System.arraycopy(costs, 0, cost, 0, costs.length);
		build();
	}

	public IntIndexedPriorityQueue(final int[] costs, final IntIntComparator comparator) {
		this(costs.length, false, Objects.requireNonNull(comparator));
		System.arraycopy(costs, 0, cost, 0, costs.length);
		build();
	}

	public IntIndexedPriorityQueue(final IntCollection costs) {
		this(costs, false);
	}

	public IntIndexedPriorityQueue(final IntCollection costs, final boolean isDescendingOrder) {
		this(costs.size(), isDescendingOrder, null);
		copyCosts(costs);
	}

	public IntIndexedPriorityQueue(final IntCollection costs, final IntComparator comparator) {
		this(costs.size(), false, adapt(comparator));
		copyCosts(costs);
	}

	public IntIndexedPriorityQueue(final IntCollection costs, final IntIntComparator comparator) {
		this(costs.size(), false, Objects.requireNonNull(comparator));
		copyCosts(costs);
	}

	public IntIndexedPriorityQueue(final IntIndexedPriorityQueue other) {
		flip = other.flip;
		comparator = other.comparator;
		indexCount = other.indexCount;
		heap = other.heap.clone();
		position = other.position.clone();
		cost = other.cost.clone();
		size = other.size;
		unsortedCount = other.unsortedCount;
		stamp = other.stamp;
	}

	private IntIndexedPriorityQueue(final int n, final boolean isDescendingOrder, final IntIntComparator comparator) {
		this.flip = isDescendingOrder ? -1 : 0;
		this.comparator = comparator;
		indexCount = n;
		heap = new long[n];
		position = new int[n];
		cost = new int[n];
		stamp = -1;
	}

	private static IntIntComparator adapt(final IntComparator comparator) {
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

	public boolean containsIndex(final int i) {
		return isActive(i);
	}

	public boolean hasCost(final int i) {
		return !isUnseen(i);
	}

	public int get(final int i) {
		if (!isActive(i)) throw new NoSuchElementException();
		return cost[i];
	}

	public int getOrDefault(final int i, final int defaultValue) {
		return isActive(i) ? cost[i] : defaultValue;
	}

	public int getCost(final int i) {
		if (isUnseen(i)) throw new NoSuchElementException();
		return cost[i];
	}

	public int getCostOrDefault(final int i, final int defaultValue) {
		return isUnseen(i) ? defaultValue : cost[i];
	}

	public int peek() {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		return cost[(int) heap[0]];
	}

	public int peekOrDefault(final int defaultValue) {
		return isEmpty() ? defaultValue : peek();
	}

	public int peekIndex() {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		return (int) heap[0];
	}

	public int peekIndexOrDefault(final int defaultIndex) {
		return isEmpty() ? defaultIndex : peekIndex();
	}

	public int peekSecond() {
		return cost[peekSecondIndex()];
	}

	public int peekSecondOrDefault(final int defaultValue) {
		return size < 2 ? defaultValue : peekSecond();
	}

	public int peekSecondIndex() {
		if (size < 2) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		int best = 1;
		final int end = Math.min(5, size);
		for (int j = 2; j < end; j++) if (before(heap[j], heap[best])) best = j;
		return (int) heap[best];
	}

	public int peekSecondIndexOrDefault(final int defaultIndex) {
		return size < 2 ? defaultIndex : peekSecondIndex();
	}

	/** コストを設定し、キューに追加した場合だけ true を返します。 */
	public boolean set(final int i, final int c) {
		if (!isActive(i)) {
			append(i, c);
			return true;
		}
		update(i, c);
		return false;
	}

	/** キュー内なら変更せず false、そうでなければ追加して true を返します。 */
	public boolean add(final int i, final int c) {
		if (isActive(i)) return false;
		append(i, c);
		return true;
	}

	/** 未追加か、優先度が上がる場合に更新して true を返します。取り出し済みなら更新しません。 */
	public boolean relax(final int i, final int c) {
		if (isRemoved(i)) return false;
		if (!isActive(i)) {
			append(i, c);
			return true;
		}
		final int p = position[i];
		final long k = key(i, c);
		if (!before(k, heap[p])) return false;
		cost[i] = c;
		if (p < size - unsortedCount) siftUp(k, p);
		else heap[p] = k;
		return true;
	}

	public int increment(final int i) {
		return addCostOrDefault(i, 1, 1);
	}

	public int decrement(final int i) {
		return addCostOrDefault(i, -1, -1);
	}

	/** 加算後のコストを返します。キュー外では increment・decrement も含めて0から加算します。 */
	public int addCost(final int i, final int delta) {
		return addCostOrDefault(i, delta, delta);
	}

	/** キュー内では加算後の値、キュー外では新たに登録した absentCost を返します。 */
	public int addCostOrDefault(final int i, final int delta, final int absentCost) {
		if (!isActive(i)) {
			append(i, absentCost);
			return absentCost;
		}
		final int c = cost[i] + delta;
		update(i, c);
		return c;
	}

	public int poll() {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		final int i = (int) heap[0];
		position[i] = stamp;
		if (--size > 0) siftDown(heap[size], 0, size);
		return cost[i];
	}

	public int pollOrDefault(final int defaultValue) {
		return isEmpty() ? defaultValue : poll();
	}

	public int pollIndex() {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		final int i = (int) heap[0];
		position[i] = stamp;
		if (--size > 0) siftDown(heap[size], 0, size);
		return i;
	}

	public int pollIndexOrDefault(final int defaultIndex) {
		return isEmpty() ? defaultIndex : pollIndex();
	}

	/** 先頭の添字のコストを置き換え、元のコストを返します。 */
	public int replaceTop(final int c) {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		final int i = (int) heap[0];
		final int old = cost[i];
		cost[i] = c;
		siftDown(key(i, c), 0, size);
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
		final long removed = heap[p];
		position[i] = stamp;
		if (--size != p) {
			final long last = heap[size];
			if (before(last, removed)) siftUp(last, p);
			else siftDown(last, p, size);
		}
		return true;
	}

	public IntIndexedPriorityQueue fill(final int c) {
		clear();
		Arrays.fill(cost, c);
		build();
		return this;
	}

	/** 全添字を {@code init(i)} のコストで登録し直します。 */
	public IntIndexedPriorityQueue setAll(final IntUnaryOperator init) {
		clear();
		for (int i = 0; i < indexCount; i++) cost[i] = init.applyAsInt(i);
		build();
		return this;
	}

	public void clear() {
		size = unsortedCount = 0;
		stamp--;
	}

	/** 取り出し済みも含む最終コストを添字順に返し、未追加の位置には defaultValue を入れます。 */
	public int[] getCosts(final int defaultValue) {
		final int[] res = new int[indexCount];
		for (int i = 0; i < indexCount; i++) res[i] = isUnseen(i) ? defaultValue : cost[i];
		return res;
	}

	/** 内部配列の順に {@code action(添字, コスト)} を呼びます。 */
	public void forEachEntry(final IntBinaryConsumer action) {
		for (int p = 0; p < size; p++) {
			final int i = (int) heap[p];
			action.accept(i, cost[i]);
		}
	}

	public PrimitiveIterator.OfInt iterator() {
		return new PrimitiveIterator.OfInt() {
			private int i;

			public boolean hasNext() {
				return i < size;
			}

			public int nextInt() {
				if (!hasNext()) throw new NoSuchElementException();
				return cost[(int) heap[i++]];
			}
		};
	}

	public String toString() {
		if (isEmpty()) return "";
		final StringBuilder sb = new StringBuilder(12 * size - 1);
		sb.append(cost[(int) heap[0]]);
		for (int i = 1; i < size; i++) sb.append(' ').append(cost[(int) heap[i]]);
		return sb.toString();
	}

	private void build() {
		size = unsortedCount = indexCount;
		for (int i = 0; i < size; i++) {
			heap[i] = key(i, cost[i]);
			position[i] = i;
		}
	}

	private void copyCosts(final IntCollection costs) {
		final PrimitiveIterator.OfInt it = costs.iterator();
		for (int i = 0; i < indexCount; i++) cost[i] = it.nextInt();
		build();
	}

	/** 上位32ビットに比較用コスト、下位32ビットに添字を格納します。 */
	private long key(final int i, final int c) {
		return ((long) (c ^ flip) << 32) | i;
	}

	private boolean before(final long a, final long b) {
		if (comparator == null) return a < b;
		final int i = (int) a, j = (int) b;
		final int order = comparator.compare((int) (a >> 32), i, (int) (b >> 32), j);
		return order < 0 || order == 0 && i < j;
	}

	private void update(final int i, final int c) {
		final int p = position[i];
		cost[i] = c;
		final long k = key(i, c);
		final int sortedSize = size - unsortedCount;
		if (p >= sortedSize) {
			heap[p] = k;
			return;
		}
		final long old = heap[p];
		if (k == old) return;
		if (before(k, old)) siftUp(k, p);
		else siftDown(k, p, sortedSize);
	}

	private void append(final int i, final int c) {
		cost[i] = c;
		heap[size] = key(i, c);
		position[i] = size++;
		unsortedCount++;
	}

	private void removeUnsorted(final int i) {
		final int p = position[i];
		position[i] = stamp;
		unsortedCount--;
		if (--size != p) {
			final long last = heap[size];
			heap[p] = last;
			position[(int) last] = p;
		}
	}

	private boolean isActive(final int i) {
		final int p = position[i];
		return p >= 0 && p < size && (int) heap[p] == i;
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

	private void siftUp(final long k, int p) {
		while (p > 0) {
			final int q = (p - 1) >> 2;
			final long f = heap[q];
			if (!before(k, f)) break;
			heap[p] = f;
			position[(int) f] = p;
			p = q;
		}
		heap[p] = k;
		position[(int) k] = p;
	}

	private void siftDown(final long k, int p, final int n) {
		int c;
		while ((c = (p << 2) + 1) < n) {
			int best = c;
			final int end = Math.min(c + 4, n);
			for (int j = c + 1; j < end; j++) if (before(heap[j], heap[best])) best = j;
			final long f = heap[best];
			if (before(k, f)) break;
			heap[p] = f;
			position[(int) f] = p;
			p = best;
		}
		heap[p] = k;
		position[(int) k] = p;
	}
}
