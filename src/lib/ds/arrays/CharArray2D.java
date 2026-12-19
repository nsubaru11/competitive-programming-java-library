package lib.ds.arrays;

import java.util.*;
import java.util.function.*;

import lib.ds.*;

/**
 * 要素を移動せずに左右 90 度の回転・転置・反転ができます。現在の向きで 0 始まりの (行, 列) を使い、範囲外では IndexOutOfBoundsException を投げます。
 * set は旧値、他の点更新は新値、全体の更新は自身を返します。apply と setAll は関数の結果を char に変換します。toString は行間だけ改行します。
 */
public final class CharArray2D implements IntCollection {
	public final int size;
	private final char[] a;
	private int h, w, base, di, dj;

	public CharArray2D(final int h, final int w) {
		this.h = h;
		this.w = w;
		di = w;
		dj = 1;
		size = h * w;
		a = new char[size];
	}

	public CharArray2D(final int h, final int w, final char v) {
		this(h, w);
		fill(v);
	}

	/** 先頭 h × w 要素を行優先順にコピーします。 */
	public CharArray2D(final int h, final int w, final char[] a) {
		this(h, w);
		System.arraycopy(a, 0, this.a, 0, size);
	}

	public CharArray2D(final char[][] a) {
		this(a.length, a[0].length);
		for (int i = 0, p = 0; i < h; i++, p += w) System.arraycopy(a[i], 0, this.a, p, w);
	}

	/** 各文字列を 1 行とし、先頭行の長さまでコピーします。各行は先頭行以上の長さが必要です。 */
	public CharArray2D(final String[] s) {
		this(s.length, s[0].length());
		for (int i = 0, p = 0; i < h; i++, p += w) s[i].getChars(0, w, a, p);
	}

	public CharArray2D(final CharArray2D other) {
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

	public char get(final int i, final int j) {
		return a[checkedIndex(i, j)];
	}

	public char getOrDefault(final int i, final int j, final char defaultValue) {
		return inRange(i, j) ? a[index(i, j)] : defaultValue;
	}

	public char set(final int i, final int j, final char v) {
		final int p = checkedIndex(i, j);
		final char old = a[p];
		a[p] = v;
		return old;
	}

	public char apply(final int i, final int j, final char x, final IntBinaryOperator f) {
		final int p = checkedIndex(i, j);
		return a[p] = (char) f.applyAsInt(a[p], x);
	}

	public CharArray2D fill(final char v) {
		Arrays.fill(a, v);
		return this;
	}

	public CharArray2D setAll(final IntBinaryOperator init) {
		for (int i = 0; i < h; i++) {
			for (int j = 0; j < w; j++) {
				a[index(i, j)] = (char) init.applyAsInt(i, j);
			}
		}
		return this;
	}

	public CharArray2D rotateLeft() {
		base += (w - 1) * dj;
		final int t = di;
		di = -dj;
		dj = t;
		final int s = h;
		h = w;
		w = s;
		return this;
	}

	public CharArray2D rotateLeft(final int distance) {
		for (int k = distance & 3; k > 0; k--) rotateLeft();
		return this;
	}

	public CharArray2D rotateRight() {
		base += (h - 1) * di;
		final int t = di;
		di = dj;
		dj = -t;
		final int s = h;
		h = w;
		w = s;
		return this;
	}

	public CharArray2D rotateRight(final int distance) {
		for (int k = distance & 3; k > 0; k--) rotateRight();
		return this;
	}

	public CharArray2D transpose() {
		int t = di;
		di = dj;
		dj = t;
		t = h;
		h = w;
		w = t;
		return this;
	}

	public CharArray2D flipHorizontal() {
		base += (w - 1) * dj;
		dj = -dj;
		return this;
	}

	public CharArray2D flipVertical() {
		base += (h - 1) * di;
		di = -di;
		return this;
	}

	public char[][] toArray2D() {
		final char[][] res = new char[h][w];
		for (int i = 0; i < h; i++) {
			for (int j = 0; j < w; j++) {
				res[i][j] = a[index(i, j)];
			}
		}
		return res;
	}

	public PrimitiveIterator.OfInt iterator() {
		return new PrimitiveIterator.OfInt() {
			private int j = 0, k = 0, s = base, p = base;

			public boolean hasNext() {
				return k < size;
			}

			public int nextInt() {
				if (!hasNext()) throw new NoSuchElementException();
				k++;
				final int v = a[p];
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

	public Spliterator.OfInt spliterator() {
		return Spliterators.spliterator(iterator(), size, Spliterator.ORDERED);
	}

	public String toString() {
		if (isEmpty()) return "";
		final StringBuilder sb = new StringBuilder(size + h - 1);
		for (int j = 0; j < w; j++) sb.append(a[index(0, j)]);
		for (int i = 1; i < h; i++) {
			sb.append('\n');
			for (int j = 0; j < w; j++) {
				sb.append(a[index(i, j)]);
			}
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
