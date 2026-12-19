package lib.ds.arrays;

import java.util.*;
import java.util.function.*;

import lib.ds.*;

/**
 * 変更不可の累積和。get は元の値を返します。sum(i) は [0, i] の和です。逆順なら 0 です。
 * 範囲外では IndexOutOfBoundsException を投げます。法は正とし、入力値・結果は [0, mod) に収めます。
 */
public final class LongPrefixModSum implements LongArray {
	public final int size;
	public final long mod;
	private final long[] pref;

	public LongPrefixModSum(final int n, final long mod, final IntToLongFunction init) {
		this(n, mod);
		for (int i = 0; i < n; i++) pref[i + 1] = init.applyAsLong(i);
		build();
	}

	public LongPrefixModSum(final long[] a, final long mod) {
		this(a.length, mod);
		System.arraycopy(a, 0, pref, 1, size);
		build();
	}

	public LongPrefixModSum(final LongCollection a, final long mod) {
		this(a.size(), mod);
		final PrimitiveIterator.OfLong it = a.iterator();
		for (int i = 0; i < size; i++) pref[i + 1] = it.nextLong();
		build();
	}

	private LongPrefixModSum(final int n, final long mod) {
		size = n;
		this.mod = mod;
		pref = new long[n + 1];
	}

	public int size() {
		return size;
	}

	public long get(final int i) {
		final long res = pref[i + 1] - pref[i];
		return res < 0 ? res + mod : res;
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
		final long res = pref[j + 1] - pref[i];
		return res < 0 ? res + mod : res;
	}

	public PrimitiveIterator.OfLong iterator() {
		return new PrimitiveIterator.OfLong() {
			private int i = 0;

			public boolean hasNext() {
				return i < size;
			}

			public long nextLong() {
				if (!hasNext()) throw new NoSuchElementException();
				return get(i++);
			}
		};
	}

	public String toString() {
		if (isEmpty()) return "";
		final StringBuilder sb = new StringBuilder(20 * size - 1);
		sb.append(get(0));
		for (int i = 1; i < size; i++) sb.append(' ').append(get(i));
		return sb.toString();
	}

	private void build() {
		for (int i = 0; i < size; i++) {
			final long v = pref[i] + pref[i + 1];
			pref[i + 1] = v >= mod ? v - mod : v;
		}
	}
}
