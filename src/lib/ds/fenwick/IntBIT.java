package lib.ds.fenwick;

import java.util.*;
import java.util.function.*;

import lib.ds.*;

/**
 * Fenwick 木。点更新・区間和・二分探索は O(log n) です。要素は int に収め、和は long で返します。
 * sum(i) は [0, i] の和です。逆順なら 0、範囲外では IndexOutOfBoundsException を投げます。
 * set は旧値、他の点更新は新値を返します。affine は旧値 × m + d、apply は f(旧値, x) に更新します。
 * 全要素が非負のとき、累積和が w 以上になる最初の添字を lowerBound、w を超える最初の添字を upperBound が返します。該当しなければ size です。
 */
public final class IntBIT implements IntCollection {
	public final int size;
	private final int headBit;
	private final int[] raw;
	private final long[] tree;
	private long total;

	public IntBIT(final int n) {
		size = n;
		headBit = Integer.highestOneBit(n);
		raw = new int[n];
		tree = new long[n + 1];
	}

	public IntBIT(final int[] a) {
		this(a.length);
		for (int i = 0; i < size; i++) total += tree[i + 1] = raw[i] = a[i];
		build();
	}

	public IntBIT(final IntCollection a) {
		this(a.size());
		final PrimitiveIterator.OfInt it = a.iterator();
		for (int i = 0; i < size; i++) total += tree[i + 1] = raw[i] = it.nextInt();
		build();
	}

	public IntBIT(final IntBIT other) {
		size = other.size;
		headBit = other.headBit;
		raw = other.raw.clone();
		tree = other.tree.clone();
		total = other.total;
	}

	public int size() {
		return size;
	}

	public int get(final int i) {
		return raw[i];
	}

	public int set(final int i, final int v) {
		final int old = raw[i];
		add(i, (long) v - old);
		return old;
	}

	public int add(final int i, final int d) {
		return add(i, (long) d);
	}

	public int multiply(final int i, final int m) {
		return add(i, raw[i] * (m - 1L));
	}

	public int affine(final int i, final int m, final int d) {
		return add(i, raw[i] * (m - 1L) + d);
	}

	public int apply(final int i, final int x, final IntBinaryOperator f) {
		return add(i, (long) f.applyAsInt(raw[i], x) - raw[i]);
	}

	public IntBIT fill(final int v) {
		total = (long) size * v;
		for (int i = 0; i < size; i++) tree[i + 1] = raw[i] = v;
		build();
		return this;
	}

	public IntBIT setAll(final IntUnaryOperator init) {
		total = 0;
		for (int i = 0; i < size; i++) total += tree[i + 1] = raw[i] = init.applyAsInt(i);
		build();
		return this;
	}

	public long sum(final int i) {
		return prefixSum(Objects.checkIndex(i, size) + 1);
	}

	public long sum(final int i, final int j) {
		Objects.checkIndex(i, size);
		Objects.checkIndex(j, size);
		if (i > j) return 0;
		return prefixSum(j + 1) - prefixSum(i);
	}

	public long sumAll() {
		return total;
	}

	public int lowerBound(long w) {
		if (w <= 0) return 0;
		int i = 0;
		for (int k = headBit; k > 0; k >>= 1) {
			if (i + k <= size && tree[i + k] < w) {
				w -= tree[i + k];
				i += k;
			}
		}
		return i;
	}

	public int upperBound(long w) {
		if (w < 0) return 0;
		int i = 0;
		for (int k = headBit; k > 0; k >>= 1) {
			if (i + k <= size && tree[i + k] <= w) {
				w -= tree[i + k];
				i += k;
			}
		}
		return i;
	}

	public int[] toArray() {
		return raw.clone();
	}

	public void forEachInt(final IntConsumer action) {
		for (int i = 0; i < size; i++) action.accept(raw[i]);
	}

	public PrimitiveIterator.OfInt iterator() {
		return new PrimitiveIterator.OfInt() {
			private int i = 0;

			public boolean hasNext() {
				return i < size;
			}

			public int nextInt() {
				if (!hasNext()) throw new NoSuchElementException();
				return raw[i++];
			}
		};
	}

	public String toString() {
		if (isEmpty()) return "";
		final StringBuilder sb = new StringBuilder(12 * size - 1);
		sb.append(raw[0]);
		for (int i = 1; i < size; i++) sb.append(' ').append(raw[i]);
		return sb.toString();
	}

	private void build() {
		for (int i = 1; i <= size; i++) {
			final int j = i + (i & -i);
			if (j <= size) tree[j] += tree[i];
		}
	}

	private int add(final int i, final long d) {
		raw[i] += (int) d;
		total += d;
		for (int cur = i + 1; cur <= size; cur += cur & -cur) tree[cur] += d;
		return raw[i];
	}

	private long prefixSum(int r) {
		long s = 0;
		for (; r > 0; r -= r & -r) s += tree[r];
		return s;
	}
}
