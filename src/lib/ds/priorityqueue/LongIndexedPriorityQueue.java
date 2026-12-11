package lib.ds.priorityqueue;

import java.util.*;
import java.util.function.*;

import lib.ds.*;
import lib.util.function.*;

/**
 * 添字 {@code 0 <= i < n} に long のコストを対応付ける優先度キュー。Dijkstra 法などで、添字ごとのコストを更新しながら優先されるものから取り出す用途に使う。
 * n は構築時に決め、添字の範囲は検査しない。比較順は昇順・降順・LongComparator・LongIntComparator から選ぶ。コストが同順位の添字は、添字の小さい方を先に取り出す。
 * 各添字は「未追加」「キュー内」「取り出し済み」のいずれかの状態を持つ。poll 系と remove で取り出した添字は取り出し済みになり、clear で全添字が未追加に戻る。
 * 空の peek・poll 系は NoSuchElementException を投げ、OrDefault 系は指定した既定値を返す。走査と toString はキュー内のコストを内部配列の順に返す。
 * 内部は4分ヒープで、コストと添字を交互に並べた1本の long 配列に持つ。
 */
public final class LongIndexedPriorityQueue implements LongCollection {
	public final int indexCount;
	private final long flip;
	private final LongIntComparator comparator;
	private final long[] heap, cost;
	private final int[] position;
	private int size, unsortedCount, stamp;

	public LongIndexedPriorityQueue(final int n) {
		this(n, false, null);
	}

	public LongIndexedPriorityQueue(final int n, final boolean isDescendingOrder) {
		this(n, isDescendingOrder, null);
	}

	public LongIndexedPriorityQueue(final int n, final LongComparator comparator) {
		this(n, false, adapt(comparator));
	}

	/**
	 * コストと添字の両方を見る比較関数で構築する。比較関数が 0 を返したときは、添字の小さい方を先に取り出す。
	 */
	public LongIndexedPriorityQueue(final int n, final LongIntComparator comparator) {
		this(n, false, Objects.requireNonNull(comparator));
	}

	/**
	 * costs[i] を添字 i のコストとして、全添字をキューに入れる。
	 */
	public LongIndexedPriorityQueue(final long[] costs) {
		this(costs, false);
	}

	public LongIndexedPriorityQueue(final long[] costs, final boolean isDescendingOrder) {
		this(costs.length, isDescendingOrder, null);
		System.arraycopy(costs, 0, cost, 0, costs.length);
		build();
	}

	public LongIndexedPriorityQueue(final long[] costs, final LongComparator comparator) {
		this(costs.length, false, adapt(comparator));
		System.arraycopy(costs, 0, cost, 0, costs.length);
		build();
	}

	public LongIndexedPriorityQueue(final long[] costs, final LongIntComparator comparator) {
		this(costs.length, false, Objects.requireNonNull(comparator));
		System.arraycopy(costs, 0, cost, 0, costs.length);
		build();
	}

	/**
	 * iterator の j 番目の値を添字 j のコストとして、全添字をキューに入れる。
	 */
	public LongIndexedPriorityQueue(final LongCollection costs) {
		this(costs, false);
	}

	public LongIndexedPriorityQueue(final LongCollection costs, final boolean isDescendingOrder) {
		this(costs.size(), isDescendingOrder, null);
		copyCosts(costs);
	}

	public LongIndexedPriorityQueue(final LongCollection costs, final LongComparator comparator) {
		this(costs.size(), false, adapt(comparator));
		copyCosts(costs);
	}

	public LongIndexedPriorityQueue(final LongCollection costs, final LongIntComparator comparator) {
		this(costs.size(), false, Objects.requireNonNull(comparator));
		copyCosts(costs);
	}

	public LongIndexedPriorityQueue(final LongIndexedPriorityQueue other) {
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

	private LongIndexedPriorityQueue(final int n, final boolean isDescendingOrder, final LongIntComparator comparator) {
		this.flip = isDescendingOrder ? -1L : 0L;
		this.comparator = comparator;
		indexCount = n;
		heap = new long[2 * n];
		position = new int[n];
		cost = new long[n];
		stamp = -1;
	}

	private static LongIntComparator adapt(final LongComparator comparator) {
		Objects.requireNonNull(comparator);
		return (a, i, b, j) -> comparator.compare(a, b);
	}

	/**
	 * キュー内にある添字の数を返す。
	 */
	public int size() {
		return size;
	}

	/**
	 * 使用できる添字の数 n を返す。
	 */
	public int indexCount() {
		return indexCount;
	}

	/**
	 * 添字 i がキュー内にあるか判定する。コストを探す contains とは異なる。
	 */
	public boolean containsIndex(final int i) {
		return isActive(i);
	}

	/**
	 * 添字 i がキュー内にあるか、取り出し済みか判定する。true なら getCost でコストを取得できる。
	 */
	public boolean hasCost(final int i) {
		return !isUnseen(i);
	}

	/**
	 * キュー内にある添字 i のコストを返す。キュー内になければ NoSuchElementException を投げる。
	 */
	public long get(final int i) {
		if (!isActive(i)) throw new NoSuchElementException();
		return cost[i];
	}

	public long getOrDefault(final int i, final long defaultValue) {
		return isActive(i) ? cost[i] : defaultValue;
	}

	/**
	 * 添字 i が最後に持っていたコストを返す。取り出し済みの添字にも使え、Dijkstra 法の確定距離の取得に使える。
	 * 未追加の添字では NoSuchElementException を投げる。
	 */
	public long getCost(final int i) {
		if (isUnseen(i)) throw new NoSuchElementException();
		return cost[i];
	}

	public long getCostOrDefault(final int i, final long defaultValue) {
		return isUnseen(i) ? defaultValue : cost[i];
	}

	public long peek() {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		return cost[(int) heap[1]];
	}

	public long peekOrDefault(final long defaultValue) {
		return isEmpty() ? defaultValue : peek();
	}

	public int peekIndex() {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		return (int) heap[1];
	}

	public int peekIndexOrDefault(final int defaultIndex) {
		return isEmpty() ? defaultIndex : peekIndex();
	}

	/**
	 * 2番目に優先されるコストを返す。要素数は2以上とする。
	 */
	public long peekSecond() {
		return cost[peekSecondIndex()];
	}

	public long peekSecondOrDefault(final long defaultValue) {
		return size < 2 ? defaultValue : peekSecond();
	}

	/**
	 * 2番目に優先される添字を返す。要素数は2以上とする。
	 */
	public int peekSecondIndex() {
		if (size < 2) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		int best = 1;
		final int end = Math.min(5, size);
		for (int j = 2; j < end; j++) if (before(heap[2 * j], indexAt(j), heap[2 * best], indexAt(best))) best = j;
		return indexAt(best);
	}

	public int peekSecondIndexOrDefault(final int defaultIndex) {
		return size < 2 ? defaultIndex : peekSecondIndex();
	}

	/**
	 * 添字 i のコストを c にする。キュー内になければ c でキューに入れる。キューに入れた場合に true を返す。
	 */
	public boolean set(final int i, final long c) {
		if (!isActive(i)) {
			append(i, c);
			return true;
		}
		update(i, c);
		return false;
	}

	/**
	 * 添字 i がキュー内になければ c でキューに入れて true を返す。キュー内なら何もせず false を返す。取り出し済みの添字も入れ直す。
	 */
	public boolean add(final int i, final long c) {
		if (isActive(i)) return false;
		append(i, c);
		return true;
	}

	/**
	 * c が添字 i の現在のコストより優先される場合だけ更新し、未追加の添字はキューに入れる。更新した場合に true を返す。
	 * 取り出し済みの添字は入れ直さずに false を返す。
	 */
	public boolean relax(final int i, final long c) {
		if (isRemoved(i)) return false;
		if (!isActive(i)) {
			append(i, c);
			return true;
		}
		final int p = position[i];
		final long k = c ^ flip;
		if (!before(k, i, heap[2 * p], i)) return false;
		cost[i] = c;
		if (p < size - unsortedCount) siftUp(k, i, p);
		else heap[2 * p] = k;
		return true;
	}

	/**
	 * 添字 i のコストに 1 を加え、加えた後のコストを返す。キュー内になければ、コスト 1 でキューに入れる。
	 */
	public long increment(final int i) {
		return addCostOrDefault(i, 1, 1);
	}

	/**
	 * 添字 i のコストから 1 を引き、引いた後のコストを返す。キュー内になければ、コスト -1 でキューに入れる。
	 */
	public long decrement(final int i) {
		return addCostOrDefault(i, -1, -1);
	}

	/**
	 * 添字 i のコストに delta を加え、加えた後のコストを返す。キュー内になければ、コスト delta でキューに入れる。
	 */
	public long addCost(final int i, final long delta) {
		return addCostOrDefault(i, delta, delta);
	}

	/**
	 * 添字 i のコストに delta を加え、加えた後のコストを返す。キュー内になければ、コスト absentCost でキューに入れる。取り出し済みの添字も入れ直す。
	 */
	public long addCostOrDefault(final int i, final long delta, final long absentCost) {
		if (!isActive(i)) {
			append(i, absentCost);
			return absentCost;
		}
		final long c = cost[i] + delta;
		update(i, c);
		return c;
	}

	public long poll() {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		final int i = (int) heap[1];
		position[i] = stamp;
		if (--size > 0) siftDown(heap[2 * size], (int) heap[2 * size + 1], 0, size);
		return cost[i];
	}

	public long pollOrDefault(final long defaultValue) {
		return isEmpty() ? defaultValue : poll();
	}

	public int pollIndex() {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		final int i = (int) heap[1];
		position[i] = stamp;
		if (--size > 0) siftDown(heap[2 * size], (int) heap[2 * size + 1], 0, size);
		return i;
	}

	public int pollIndexOrDefault(final int defaultIndex) {
		return isEmpty() ? defaultIndex : pollIndex();
	}

	/**
	 * 最優先の添字のコストを c に置き換え、置き換える前のコストを返す。poll と set を続けて呼ぶより速い。
	 */
	public long replaceTop(final long c) {
		if (isEmpty()) throw new NoSuchElementException();
		if (unsortedCount > 0) ensureHeapProperty();
		final int i = (int) heap[1];
		final long old = cost[i];
		cost[i] = c;
		siftDown(c ^ flip, i, 0, size);
		return old;
	}

	/**
	 * 添字 i がキュー内にあれば取り出し済みにして true、なければ false を返す。
	 */
	public boolean remove(final int i) {
		if (!isActive(i)) return false;
		if (position[i] >= size - unsortedCount) {
			removeUnsorted(i);
			return true;
		}
		if (unsortedCount > 0) ensureHeapProperty();
		final int p = position[i];
		final long removed = heap[2 * p];
		position[i] = stamp;
		if (--size != p) {
			final long k = heap[2 * size];
			final int j = (int) heap[2 * size + 1];
			if (before(k, j, removed, i)) siftUp(k, j, p);
			else siftDown(k, j, p, size);
		}
		return true;
	}

	/**
	 * 全添字の状態を消去し、全添字をコスト c でキューに入れる。
	 */
	public LongIndexedPriorityQueue fill(final long c) {
		clear();
		Arrays.fill(cost, c);
		build();
		return this;
	}

	/**
	 * 全添字の状態を消去し、{@code init(i)} を添字 i のコストとして全添字をキューに入れる。
	 */
	public LongIndexedPriorityQueue setAll(final IntToLongFunction init) {
		clear();
		for (int i = 0; i < indexCount; i++) cost[i] = init.applyAsLong(i);
		build();
		return this;
	}

	public void clear() {
		size = unsortedCount = 0;
		stamp--;
	}

	/**
	 * 全添字のコストを添字順に並べた配列を返す。未追加の添字には defaultValue を入れる。取り出し済みの添字は最後に持っていたコストになる。
	 */
	public long[] getCosts(final long defaultValue) {
		final long[] res = new long[indexCount];
		for (int i = 0; i < indexCount; i++) res[i] = isUnseen(i) ? defaultValue : cost[i];
		return res;
	}

	/**
	 * キュー内の各添字について、{@code action(添字, コスト)} を内部配列の順に呼ぶ。
	 */
	public void forEachEntry(final IntLongConsumer action) {
		for (int p = 0; p < size; p++) {
			final int i = indexAt(p);
			action.accept(i, cost[i]);
		}
	}

	public PrimitiveIterator.OfLong iterator() {
		return new PrimitiveIterator.OfLong() {
			private int i;

			public boolean hasNext() {
				return i < size;
			}

			public long nextLong() {
				if (!hasNext()) throw new NoSuchElementException();
				return cost[indexAt(i++)];
			}
		};
	}

	public String toString() {
		if (isEmpty()) return "";
		final StringBuilder sb = new StringBuilder(21 * size - 1);
		sb.append(cost[(int) heap[1]]);
		for (int i = 1; i < size; i++) sb.append(' ').append(cost[indexAt(i)]);
		return sb.toString();
	}

	private void build() {
		size = unsortedCount = indexCount;
		for (int i = 0; i < size; i++) {
			heap[2 * i] = cost[i] ^ flip;
			heap[2 * i + 1] = i;
			position[i] = i;
		}
	}

	private void copyCosts(final LongCollection costs) {
		final PrimitiveIterator.OfLong it = costs.iterator();
		for (int i = 0; i < indexCount; i++) cost[i] = it.nextLong();
		build();
	}

	/**
	 * 位置 p の添字を返す。ヒープは、位置 p のコストを heap[2p]、添字を heap[2p+1] に持つ。
	 * コストは、降順なら全ビットを反転した値で、Comparator を使うときはそのまま。
	 */
	private int indexAt(final int p) {
		return (int) heap[2 * p + 1];
	}

	/**
	 * 並べ替え用の値 ka・kb と添字 i・j の組で、a が b より先に取り出されるか。値が同じなら添字の小さい方が先。
	 */
	private boolean before(final long ka, final int i, final long kb, final int j) {
		if (comparator == null) return ka < kb || ka == kb && i < j;
		final int order = comparator.compare(ka, i, kb, j);
		return order < 0 || order == 0 && i < j;
	}

	private void update(final int i, final long c) {
		final int p = position[i];
		cost[i] = c;
		final long k = c ^ flip;
		final int sortedSize = size - unsortedCount;
		if (p >= sortedSize) {
			heap[2 * p] = k;
			return;
		}
		final long old = heap[2 * p];
		if (k == old) return;
		if (before(k, i, old, i)) siftUp(k, i, p);
		else siftDown(k, i, p, sortedSize);
	}

	private void append(final int i, final long c) {
		cost[i] = c;
		heap[2 * size] = c ^ flip;
		heap[2 * size + 1] = i;
		position[i] = size++;
		unsortedCount++;
	}

	private void removeUnsorted(final int i) {
		final int p = position[i];
		position[i] = stamp;
		unsortedCount--;
		if (--size != p) {
			final int j = (int) heap[2 * size + 1];
			heap[2 * p] = heap[2 * size];
			heap[2 * p + 1] = j;
			position[j] = p;
		}
	}

	private boolean isActive(final int i) {
		final int p = position[i];
		return p >= 0 && p < size && (int) heap[2 * p + 1] == i;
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
		else for (int p = size - unsortedCount; p < size; p++) siftUp(heap[2 * p], (int) heap[2 * p + 1], p);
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
		for (int p = (size - 2) >> 2; p >= 0; p--) siftDown(heap[2 * p], (int) heap[2 * p + 1], p, size);
	}

	private void siftUp(final long k, final int i, int p) {
		while (p > 0) {
			final int q = (p - 1) >> 2;
			final long fk = heap[2 * q];
			final int fi = (int) heap[2 * q + 1];
			if (!before(k, i, fk, fi)) break;
			heap[2 * p] = fk;
			heap[2 * p + 1] = fi;
			position[fi] = p;
			p = q;
		}
		heap[2 * p] = k;
		heap[2 * p + 1] = i;
		position[i] = p;
	}

	private void siftDown(final long k, final int i, int p, final int n) {
		int c;
		while ((c = (p << 2) + 1) < n) {
			int best = c;
			long bk = heap[2 * c];
			int bi = (int) heap[2 * c + 1];
			final int end = Math.min(c + 4, n);
			for (int j = c + 1; j < end; j++) {
				final long jk = heap[2 * j];
				final int ji = (int) heap[2 * j + 1];
				if (before(jk, ji, bk, bi)) {
					best = j;
					bk = jk;
					bi = ji;
				}
			}
			if (before(k, i, bk, bi)) break;
			heap[2 * p] = bk;
			heap[2 * p + 1] = bi;
			position[bi] = p;
			p = best;
		}
		heap[2 * p] = k;
		heap[2 * p + 1] = i;
		position[i] = p;
	}
}
