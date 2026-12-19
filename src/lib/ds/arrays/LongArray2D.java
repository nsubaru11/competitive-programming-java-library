package lib.ds.arrays;

import java.util.*;
import java.util.function.*;

import lib.ds.*;
import lib.util.function.*;

/**
 * 要素を移動せずに90 度単位で左右に回転でき、転置・反転もできます。現在の向きで 0 始まりの (行, 列) を使い、範囲外では IndexOutOfBoundsException を投げます。
 * set は旧値、他の点更新は新値、全体の更新は自身を返します。現在の向きで行優先順に走査します。
 */
public final class LongArray2D implements LongCollection {
	public final int size;
	private final long[] a;
	private int h, w, base, di, dj;

	public LongArray2D(final int h, final int w) {
		this.h = h;
		this.w = w;
		di = w;
		dj = 1;
		size = h * w;
		a = new long[size];
	}

	public LongArray2D(final int h, final int w, final long v) {
		this(h, w);
		fill(v);
	}

	/** 先頭 h × w 要素を行優先順にコピーします。 */
	public LongArray2D(final int h, final int w, final long[] a) {
		this(h, w);
		System.arraycopy(a, 0, this.a, 0, size);
	}

	public LongArray2D(final long[][] a) {
		this(a.length, a[0].length);
		for (int i = 0, p = 0; i < h; i++, p += w) System.arraycopy(a[i], 0, this.a, p, w);
	}

	public LongArray2D(final LongArray2D other) {
		h = other.h;
		w = other.w;
		base = other.base;
		di = other.di;
		dj = other.dj;
		size = other.size;
		a = other.a.clone();
	}

	public int size() {
		return size;
	}

	public int h() {
		return h;
	}

	public int w() {
		return w;
	}

	public boolean inRange(final int i, final int j) {
		return (i | j | (h - 1 - i) | (w - 1 - j)) >= 0;
	}

	public long get(final int i, final int j) {
		return a[checkedIndex(i, j)];
	}

	public long getOrDefault(final int i, final int j, final long defaultValue) {
		return inRange(i, j) ? a[index(i, j)] : defaultValue;
	}

	public long set(final int i, final int j, final long v) {
		final int p = checkedIndex(i, j);
		final long old = a[p];
		a[p] = v;
		return old;
	}

	public long add(final int i, final int j, final long d) {
		return affine(i, j, 1, d);
	}

	public long multiply(final int i, final int j, final long m) {
		return affine(i, j, m, 0);
	}

	public long affine(final int i, final int j, final long m, final long d) {
		final int p = checkedIndex(i, j);
		return a[p] = a[p] * m + d;
	}

	public long apply(final int i, final int j, final long x, final LongBinaryOperator f) {
		final int p = checkedIndex(i, j);
		return a[p] = f.applyAsLong(a[p], x);
	}

	public LongArray2D fill(final long v) {
		Arrays.fill(a, v);
		return this;
	}

	public LongArray2D setAll(final IntBinaryToLongFunction init) {
		for (int i = 0; i < h; i++) {
			for (int j = 0; j < w; j++) {
				a[index(i, j)] = init.applyAsLong(i, j);
			}
		}
		return this;
	}

	public LongArray2D rotateLeft() {
		base += (w - 1) * dj;
		final int t = di;
		di = -dj;
		dj = t;
		final int s = h;
		h = w;
		w = s;
		return this;
	}

	public LongArray2D rotateLeft(final int distance) {
		for (int k = distance & 3; k > 0; k--) rotateLeft();
		return this;
	}

	public LongArray2D rotateRight() {
		base += (h - 1) * di;
		final int t = di;
		di = dj;
		dj = -t;
		final int s = h;
		h = w;
		w = s;
		return this;
	}

	public LongArray2D rotateRight(final int distance) {
		for (int k = distance & 3; k > 0; k--) rotateRight();
		return this;
	}

	public LongArray2D transpose() {
		int t = di;
		di = dj;
		dj = t;
		t = h;
		h = w;
		w = t;
		return this;
	}

	public LongArray2D flipHorizontal() {
		base += (w - 1) * dj;
		dj = -dj;
		return this;
	}

	public LongArray2D flipVertical() {
		base += (h - 1) * di;
		di = -di;
		return this;
	}

	public long[][] toArray2D() {
		final long[][] res = new long[h][w];
		for (int i = 0; i < h; i++) {
			for (int j = 0; j < w; j++) {
				res[i][j] = a[index(i, j)];
			}
		}
		return res;
	}

	public PrimitiveIterator.OfLong iterator() {
		return new PrimitiveIterator.OfLong() {
			private int j = 0, k = 0, s = base, p = base;

			public boolean hasNext() {
				return k < size;
			}

			public long nextLong() {
				if (!hasNext()) throw new NoSuchElementException();
				k++;
				final long v = a[p];
				if (++j == w) {
					j = 0;
					s += di;
					p = s;
				} else {
					p += dj;
				}
				return v;
			}
		};
	}

	public Spliterator.OfLong spliterator() {
		return Spliterators.spliterator(iterator(), size, Spliterator.ORDERED);
	}

	public String toString() {
		if (isEmpty()) return "";
		final StringBuilder sb = new StringBuilder(21 * size - 1);
		for (int i = 0; i < h; i++) {
			if (i > 0) sb.append('\n');
			sb.append(a[index(i, 0)]);
			for (int j = 1; j < w; j++) sb.append(' ').append(a[index(i, j)]);
		}
		return sb.toString();
	}

	private int checkedIndex(final int i, final int j) {
		Objects.checkIndex(i, h);
		Objects.checkIndex(j, w);
		return index(i, j);
	}

	private int index(final int i, final int j) {
		return base + i * di + j * dj;
	}
}
