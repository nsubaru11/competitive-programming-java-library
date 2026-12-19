package lib.ds.arrays;

import java.util.*;
import java.util.function.*;

import lib.ds.*;

/**
 * 長さ 1 以上の固定長配列を O(1) で回転します。現在の先頭が 0 で、範囲外では IndexOutOfBoundsException を投げます。set は旧値、全体の更新は自身を返します。
 * rotation は左を正、右を負とする総回転数です。剰余は取らず、fill・setAll・resetRotation で 0 に戻ります。
 */
public final class IntCircularArray implements IntMutableArray {
	public final int size;
	private final int[] a;
	private long rotation;
	private int offset;

	public IntCircularArray(final int n) {
		size = n;
		a = new int[n];
	}

	public IntCircularArray(final int n, final int v) {
		this(n);
		fill(v);
	}

	public IntCircularArray(final int[] a) {
		size = a.length;
		this.a = a.clone();
	}

	public IntCircularArray(final IntCollection a) {
		size = a.size();
		this.a = a.toArray();
	}

	public IntCircularArray(final IntCircularArray other) {
		size = other.size;
		a = other.a.clone();
		rotation = other.rotation;
		offset = other.offset;
	}

	public int size() {
		return size;
	}

	public long rotation() {
		return rotation;
	}

	public int get(final int i) {
		int p = offset + Objects.checkIndex(i, size);
		if (p >= size) p -= size;
		return a[p];
	}

	public int set(final int i, final int v) {
		int p = offset + Objects.checkIndex(i, size);
		if (p >= size) p -= size;
		final int old = a[p];
		a[p] = v;
		return old;
	}

	public IntCircularArray fill(final int v) {
		Arrays.fill(a, v);
		rotation = 0;
		offset = 0;
		return this;
	}

	public IntCircularArray setAll(final IntUnaryOperator init) {
		for (int i = 0; i < size; i++) a[i] = init.applyAsInt(i);
		rotation = 0;
		offset = 0;
		return this;
	}

	public IntCircularArray swap(final int i, final int j) {
		IntMutableArray.super.swap(i, j);
		return this;
	}

	public IntCircularArray reverse() {
		return reverse(0, size);
	}

	public IntCircularArray reverse(final int l, final int r) {
		IntMutableArray.super.reverse(l, r);
		return this;
	}

	public IntCircularArray rotateLeft() {
		offset++;
		if (offset == size) offset = 0;
		rotation++;
		return this;
	}

	public IntCircularArray rotateLeft(final int distance) {
		if (distance < 0) return rotateRight(-distance);
		offset += distance % size;
		if (offset >= size) offset -= size;
		rotation += distance;
		return this;
	}

	public IntCircularArray rotateRight() {
		offset--;
		if (offset == -1) offset = size - 1;
		rotation--;
		return this;
	}

	public IntCircularArray rotateRight(final int distance) {
		if (distance < 0) return rotateLeft(-distance);
		offset -= distance % size;
		if (offset < 0) offset += size;
		rotation -= distance;
		return this;
	}

	public IntCircularArray resetRotation() {
		rotation = 0;
		offset = 0;
		return this;
	}

	public int[] toArray() {
		final int[] res = new int[size];
		final int n = size - offset;
		System.arraycopy(a, offset, res, 0, n);
		System.arraycopy(a, 0, res, n, offset);
		return res;
	}

	public PrimitiveIterator.OfInt iterator() {
		return new PrimitiveIterator.OfInt() {
			private int i = 0;

			public boolean hasNext() {
				return i < size;
			}

			public int nextInt() {
				if (!hasNext()) throw new NoSuchElementException();
				return get(i++);
			}
		};
	}

	public String toString() {
		if (isEmpty()) return "";
		final StringBuilder sb = new StringBuilder(12 * size - 1);
		sb.append(a[offset]);
		for (int i = 1; i < size; i++) sb.append(' ').append(get(i));
		return sb.toString();
	}
}
