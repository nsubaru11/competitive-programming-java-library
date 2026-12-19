package lib.ds.arrays;

import java.util.*;
import java.util.function.*;

import lib.ds.*;

/**
 * 変更不可の累積和。get は元の値を返します。sum(i) は [0, i] の和です。逆順なら 0 です。
 * 範囲外では IndexOutOfBoundsException を投げます。和は long で計算します。
 */
public final class IntPrefixSum implements IntArray {
	public final int size;
	private final long[] pref;

	public IntPrefixSum(final int n, final IntUnaryOperator init) {
		this(n);
		for (int i = 0; i < n; i++) pref[i + 1] = init.applyAsInt(i);
		build();
	}

	public IntPrefixSum(final int[] a) {
		this(a.length);
		for (int i = 0; i < size; i++) pref[i + 1] = a[i];
		build();
	}

	public IntPrefixSum(final IntCollection a) {
		this(a.size());
		final PrimitiveIterator.OfInt it = a.iterator();
		for (int i = 0; i < size; i++) pref[i + 1] = it.nextInt();
		build();
	}

	private IntPrefixSum(final int n) {
		size = n;
		pref = new long[n + 1];
	}

	public int size() {
		return size;
	}

	public int get(final int i) {
		return (int) (pref[i + 1] - pref[i]);
	}

	public long sumAll() {
		return pref[size];
	}

	public long sum(final int i) {
		Objects.checkIndex(i, size);
		return pref[i + 1];
	}

	public long sum(final int i, final int j) {
		Objects.checkIndex(i, size);
		Objects.checkIndex(j, size);
		if (i > j) return 0;
		return pref[j + 1] - pref[i];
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
		sb.append(get(0));
		for (int i = 1; i < size; i++) sb.append(' ').append(get(i));
		return sb.toString();
	}

	private void build() {
		for (int i = 0; i < size; i++) pref[i + 1] += pref[i];
	}
}
