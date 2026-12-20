package lib.sort;

import java.util.*;

/** 基数ソート。int / long 配列を固定基数の複数パスで線形時間で並べ替えます。要素数が少ないとき（int は64以下、long は128以下）は {@link Arrays#sort} を使います。 */
public final class RadixSort {
	static final int INT_THRESHOLD = 64;
	private static final int LONG_THRESHOLD = 128;

	private RadixSort() {}

	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		final int n = r - l;
		if (n <= INT_THRESHOLD) {
			Arrays.sort(a, l, r);
			return;
		}
		int sortedEnd = l + 1;
		while (sortedEnd < r && a[sortedEnd - 1] <= a[sortedEnd]) sortedEnd++;
		if (sortedEnd == r) return;

		final int[] c0 = new int[256], c1 = new int[256], c2 = new int[256], c3 = new int[256];
		for (int i = l; i < r; i++) {
			final int v = a[i];
			c0[v & 255]++;
			c1[v >>> 8 & 255]++;
			c2[v >>> 16 & 255]++;
			c3[v >>> 24]++;
		}

		int[] src = a, dst = new int[n], swap;
		int from = l;
		if (c0[src[from] & 255] != n) {
			toStartIndexes(c0, 0, 0);
			for (int i = from, end = from + n; i < end; i++) {
				final int v = src[i];
				dst[c0[v & 255]++] = v;
			}
			from = 0;
			swap = src;
			src = dst;
			dst = swap;
		}
		if (c1[src[from] >>> 8 & 255] != n) {
			toStartIndexes(c1, 0, l - from);
			for (int i = from, end = from + n; i < end; i++) {
				final int v = src[i];
				dst[c1[v >>> 8 & 255]++] = v;
			}
			from = l - from;
			swap = src;
			src = dst;
			dst = swap;
		}
		if (c2[src[from] >>> 16 & 255] != n) {
			toStartIndexes(c2, 0, l - from);
			for (int i = from, end = from + n; i < end; i++) {
				final int v = src[i];
				dst[c2[v >>> 16 & 255]++] = v;
			}
			from = l - from;
			swap = src;
			src = dst;
			dst = swap;
		}
		if (c3[src[from] >>> 24] != n) {
			toStartIndexes(c3, 128, l - from);
			for (int i = from, end = from + n; i < end; i++) {
				final int v = src[i];
				dst[c3[v >>> 24]++] = v;
			}
			src = dst;
		}
		if (src != a) System.arraycopy(src, 0, a, l, n);
	}

	public static void sort(final long[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final long[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		final int n = r - l;
		if (n <= LONG_THRESHOLD) {
			Arrays.sort(a, l, r);
			return;
		}
		int sortedEnd = l + 1;
		while (sortedEnd < r && a[sortedEnd - 1] <= a[sortedEnd]) sortedEnd++;
		if (sortedEnd == r) return;

		final int[][] cnts = new int[8][256];
		final int[] c0 = cnts[0], c1 = cnts[1], c2 = cnts[2], c3 = cnts[3];
		final int[] c4 = cnts[4], c5 = cnts[5], c6 = cnts[6], c7 = cnts[7];
		for (int i = l; i < r; i++) {
			final long v = a[i];
			final int low = (int) v, high = (int) (v >>> 32);
			c0[low & 255]++;
			c1[low >>> 8 & 255]++;
			c2[low >>> 16 & 255]++;
			c3[low >>> 24]++;
			c4[high & 255]++;
			c5[high >>> 8 & 255]++;
			c6[high >>> 16 & 255]++;
			c7[high >>> 24]++;
		}

		long[] src = a, dst = new long[n], swap;
		int from = l;
		for (int d = 0; d < 8; d++) {
			final int shift = d << 3;
			final int[] pos = cnts[d];
			if (pos[(int) (src[from] >>> shift) & 255] == n) continue;
			toStartIndexes(pos, d == 7 ? 128 : 0, l - from);
			for (int i = from, end = from + n; i < end; i++) {
				final long v = src[i];
				dst[pos[(int) (v >>> shift) & 255]++] = v;
			}
			from = l - from;
			swap = src;
			src = dst;
			dst = swap;
		}
		if (src != a) System.arraycopy(src, 0, a, l, n);
	}

	/** 桁ごとの個数を、first の桁から順に offset から並べたときの開始位置に置き換えます。 */
	private static void toStartIndexes(final int[] cnts, final int first, final int offset) {
		for (int i = 0, sum = offset; i < 256; i++) {
			final int digit = (first + i) & 255, c = cnts[digit];
			cnts[digit] = sum;
			sum += c;
		}
	}
}
