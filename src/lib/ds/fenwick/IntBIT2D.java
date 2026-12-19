package lib.ds.fenwick;

import java.util.*;
import java.util.function.*;

import lib.ds.*;

/**
 * 2 次元 Fenwick 木。点更新・矩形和は O(log h log w) です。要素は int に収め、和は long で返します。
 * 0 始まりの (行, 列) で両端を含む矩形を指定します。始点の既定は原点です。逆順の軸があれば和は 0 です。範囲外では IndexOutOfBoundsException を投げます。
 * set は旧値、他の点更新は新値を返します。affine は旧値 × m + d、apply は f(旧値, x) に更新します。
 */
public final class IntBIT2D implements IntCollection {
	public final int h, w, size;
	private final int[] raw;
	private final long[] tree;
	private long total;

	public IntBIT2D(final int h, final int w) {
		this.h = h;
		this.w = w;
		size = h * w;
		raw = new int[size];
		tree = new long[(h + 1) * (w + 1)];
	}

	public IntBIT2D(final int[][] a) {
		this(a.length, a[0].length);
		final int w1 = w + 1;
		for (int i = 0, p = 0; i < h; i++) {
			for (int j = 0; j < w; j++, p++) {
				total += tree[(i + 1) * w1 + (j + 1)] = raw[p] = a[i][j];
			}
		}
		build();
	}

	public IntBIT2D(final IntBIT2D other) {
		h = other.h;
		w = other.w;
		size = other.size;
		raw = other.raw.clone();
		tree = other.tree.clone();
		total = other.total;
	}

	public int size() {
		return size;
	}

	public int get(final int i, final int j) {
		return raw[checkedIndex(i, j)];
	}

	public int set(final int i, final int j, final int v) {
		final int p = checkedIndex(i, j);
		final int old = raw[p];
		add(i, j, p, (long) v - old);
		return old;
	}

	public int add(final int i, final int j, final int d) {
		return add(i, j, checkedIndex(i, j), d);
	}

	public int multiply(final int i, final int j, final int m) {
		final int p = checkedIndex(i, j);
		return add(i, j, p, raw[p] * (m - 1L));
	}

	public int affine(final int i, final int j, final int m, final int d) {
		final int p = checkedIndex(i, j);
		return add(i, j, p, raw[p] * (m - 1L) + d);
	}

	public int apply(final int i, final int j, final int x, final IntBinaryOperator f) {
		final int p = checkedIndex(i, j);
		return add(i, j, p, (long) f.applyAsInt(raw[p], x) - raw[p]);
	}

	public IntBIT2D fill(final int v) {
		total = (long) size * v;
		final int w1 = w + 1;
		for (int i = 0, p = 0; i < h; i++) {
			for (int j = 0; j < w; j++, p++) {
				tree[(i + 1) * w1 + (j + 1)] = raw[p] = v;
			}
		}
		build();
		return this;
	}

	public IntBIT2D setAll(final IntBinaryOperator init) {
		total = 0;
		final int w1 = w + 1;
		for (int i = 0, p = 0; i < h; i++) {
			for (int j = 0; j < w; j++, p++) {
				total += tree[(i + 1) * w1 + (j + 1)] = raw[p] = init.applyAsInt(i, j);
			}
		}
		build();
		return this;
	}

	public long sum(final int i, final int j) {
		Objects.checkIndex(i, h);
		Objects.checkIndex(j, w);
		return prefixSum(i + 1, j + 1);
	}

	public long sum(final int i1, final int j1, final int i2, final int j2) {
		Objects.checkIndex(i1, h);
		Objects.checkIndex(j1, w);
		Objects.checkIndex(i2, h);
		Objects.checkIndex(j2, w);
		if (i1 > i2 || j1 > j2) return 0;
		return prefixSum(i2 + 1, j2 + 1) - prefixSum(i1, j2 + 1) - prefixSum(i2 + 1, j1) + prefixSum(i1, j1);
	}

	public long sumAll() {
		return total;
	}

	public int[] toArray() {
		return raw.clone();
	}

	public int[][] toArray2D() {
		final int[][] res = new int[h][w];
		for (int i = 0; i < h; i++) System.arraycopy(raw, i * w, res[i], 0, w);
		return res;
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
		for (int i = 0, p = 0; i < h; i++) {
			if (i > 0) sb.append('\n');
			sb.append(raw[p++]);
			for (int j = 1; j < w; j++) sb.append(' ').append(raw[p++]);
		}
		return sb.toString();
	}

	private void build() {
		final int w1 = w + 1;
		for (int i = 1; i <= h; i++) {
			final int p = i * w1;
			for (int j = 1; j <= w; j++) {
				final int nj = j + (j & -j);
				if (nj <= w) tree[p + nj] += tree[p + j];
			}
		}
		for (int i = 1; i <= h; i++) {
			final int ni = i + (i & -i);
			if (ni > h) continue;
			final int p = i * w1, q = ni * w1;
			for (int j = 1; j <= w; j++) tree[q + j] += tree[p + j];
		}
	}

	private int add(final int i, final int j, final int p, final long d) {
		raw[p] += (int) d;
		total += d;
		final int w1 = w + 1;
		for (int ci = i + 1; ci <= h; ci += ci & -ci) {
			final int q = ci * w1;
			for (int cj = j + 1; cj <= w; cj += cj & -cj) tree[q + cj] += d;
		}
		return raw[p];
	}

	private int checkedIndex(final int i, final int j) {
		return i * w + Objects.checkIndex(j, w);
	}

	private long prefixSum(final int i, final int j) {
		long s = 0;
		final int w1 = w + 1;
		for (int ci = i; ci > 0; ci -= ci & -ci) {
			final int p = ci * w1;
			for (int cj = j; cj > 0; cj -= cj & -cj) s += tree[p + cj];
		}
		return s;
	}
}
