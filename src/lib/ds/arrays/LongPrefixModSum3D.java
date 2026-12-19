package lib.ds.arrays;

import java.util.*;

import lib.ds.*;
import lib.util.function.*;

/**
 * 各軸の長さが 1 以上の変更不可の 3 次元累積和。座標は 0 始まりです。
 * sum は両端を含む直方体を集計します。始点の既定は原点で、逆順の軸があれば和は 0 です。
 * 範囲外では IndexOutOfBoundsException を投げます。法は正とし、入力値・結果は [0, mod) に収めます。
 */
public final class LongPrefixModSum3D implements LongCollection {
	public final int d, h, w, size;
	public final long mod;
	private final int strideI, strideJ;
	private final long[] pref;

	public LongPrefixModSum3D(final int d, final int h, final int w, final long mod, final IntTernaryToLongFunction init) {
		this(d, h, w, mod);
		for (int i = 0; i < d; i++) {
			for (int j = 0; j < h; j++) {
				int p = index(i + 1, j + 1, 1);
				for (int k = 0; k < w; k++, p++) pref[p] = init.applyAsLong(i, j, k);
			}
		}
		build();
	}

	public LongPrefixModSum3D(final long[][][] a, final long mod) {
		this(a.length, a[0].length, a[0][0].length, mod);
		for (int i = 0; i < d; i++) {
			for (int j = 0; j < h; j++) {
				int p = index(i + 1, j + 1, 1);
				for (int k = 0; k < w; k++, p++) pref[p] = a[i][j][k];
			}
		}
		build();
	}

	private LongPrefixModSum3D(final int d, final int h, final int w, final long mod) {
		this.d = d;
		this.h = h;
		this.w = w;
		this.mod = mod;
		size = d * h * w;
		strideJ = w + 1;
		strideI = (h + 1) * strideJ;
		pref = new long[(d + 1) * strideI];
	}

	public int size() {
		return size;
	}

	public boolean inRange(final int i, final int j, final int k) {
		return (i | j | k | (d - 1 - i) | (h - 1 - j) | (w - 1 - k)) >= 0;
	}

	public long get(final int i, final int j, final int k) {
		Objects.checkIndex(j, h);
		Objects.checkIndex(k, w);
		final int p = index(i + 1, j + 1, k + 1);
		final long res = (pref[p] - pref[p - strideI] - pref[p - strideJ] - pref[p - 1] + pref[p - strideI - strideJ] + pref[p - strideI - 1] + pref[p - strideJ - 1] - pref[p - strideI - strideJ - 1]) % mod;
		return res < 0 ? res + mod : res;
	}

	public long getOrDefault(final int i, final int j, final int k, final long defaultValue) {
		return inRange(i, j, k) ? get(i, j, k) : defaultValue;
	}

	public long sumAll() {
		return pref[pref.length - 1];
	}

	public long sum(final int i, final int j, final int k) {
		Objects.checkIndex(i, d);
		Objects.checkIndex(j, h);
		Objects.checkIndex(k, w);
		return pref[index(i + 1, j + 1, k + 1)];
	}

	public long sum(final int i1, final int j1, final int k1, final int i2, final int j2, final int k2) {
		Objects.checkIndex(i1, d);
		Objects.checkIndex(j1, h);
		Objects.checkIndex(k1, w);
		Objects.checkIndex(i2, d);
		Objects.checkIndex(j2, h);
		Objects.checkIndex(k2, w);
		if (i1 > i2 || j1 > j2 || k1 > k2) return 0;
		final int i = i2 + 1, j = j2 + 1, k = k2 + 1;
		final long res = (pref[index(i, j, k)] - pref[index(i1, j, k)] - pref[index(i, j1, k)] - pref[index(i, j, k1)] + pref[index(i1, j1, k)] + pref[index(i1, j, k1)] + pref[index(i, j1, k1)] - pref[index(i1, j1, k1)]) % mod;
		return res < 0 ? res + mod : res;
	}

	public PrimitiveIterator.OfLong iterator() {
		return new PrimitiveIterator.OfLong() {
			private int i = 0, j = 0, k = 0, s = 0;

			public boolean hasNext() {
				return s < size;
			}

			public long nextLong() {
				if (!hasNext()) throw new NoSuchElementException();
				final long v = get(i, j, k);
				s++;
				if (++k == w) {
					k = 0;
					if (++j == h) {
						j = 0;
						i++;
					}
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
		final StringBuilder sb = new StringBuilder(20 * size - 1);
		for (int i = 0; i < d; i++) {
			for (int j = 0; j < h; j++) {
				if (i > 0 || j > 0) sb.append('\n');
				sb.append(get(i, j, 0));
				for (int k = 1; k < w; k++) sb.append(' ').append(get(i, j, k));
			}
		}
		return sb.toString();
	}

	private void build() {
		for (int i = 1; i <= d; i++) {
			for (int j = 1; j <= h; j++) {
				int p = index(i, j, 1);
				for (int k = 0; k < w; k++, p++) {
					final long v = (pref[p] + pref[p - strideI] + pref[p - strideJ] + pref[p - 1] - pref[p - strideI - strideJ] - pref[p - strideI - 1] - pref[p - strideJ - 1] + pref[p - strideI - strideJ - 1]) % mod;
					pref[p] = v < 0 ? v + mod : v;
				}
			}
		}
	}

	private int index(final int i, final int j, final int k) {
		return i * strideI + j * strideJ + k;
	}
}
