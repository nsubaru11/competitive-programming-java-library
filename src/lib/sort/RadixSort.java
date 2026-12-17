package lib.sort;

import java.util.*;

/**
 * Radix Sort。int / long 配列を固定基数の複数パスで線形時間ソートする。
 */
@SuppressWarnings("unused")
public final class RadixSort {
	static final int INT_THRESHOLD = 1024;
	private static final int LONG_THRESHOLD = 512;

	private RadixSort() {}

	/**
	 * int 配列を昇順に整列する。
	 *
	 * @param a 整列する配列
	 */
	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	/**
	 * int 配列の半開区間 {@code [l, r)} を昇順に整列する。要素数が1024以下の場合は {@link Arrays#sort(int[], int, int)} を使う。
	 *
	 * @param a 整列する配列
	 * @param l 区間の左端（含む）
	 * @param r 区間の右端（含まない）
	 */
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

	/**
	 * long 配列を昇順に整列する。
	 *
	 * @param a 整列する配列
	 */
	public static void sort(final long[] a) {
		sort(a, 0, a.length);
	}

	/**
	 * long 配列の半開区間 {@code [l, r)} を昇順に整列する。要素数が512以下の場合は {@link Arrays#sort(long[], int, int)} を使う。
	 *
	 * @param a 整列する配列
	 * @param l 区間の左端（含む）
	 * @param r 区間の右端（含まない）
	 */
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

		final int[][] count = new int[8][256];
		final int[] c0 = count[0], c1 = count[1], c2 = count[2], c3 = count[3];
		final int[] c4 = count[4], c5 = count[5], c6 = count[6], c7 = count[7];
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
			final int[] pos = count[d];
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

	/**
	 * 列 {@code (x[i], y[i])} を辞書順の昇順に整列する。x と y の長さは等しいものとする。
	 *
	 * @param x 1つ目の配列（先に比べる）
	 * @param y 2つ目の配列
	 */
	public static void sort(final int[] x, final int[] y) {
		sort(x, y, 0, x.length);
	}

	/**
	 * 半開区間 {@code [l, r)} の列 {@code (x[i], y[i])} を辞書順の昇順に整列する。
	 * 上位32ビットに x、下位32ビットに符号ビットを反転した y を詰めた long を整列し、元に戻す。
	 *
	 * @param x 1つ目の配列（先に比べる）
	 * @param y 2つ目の配列
	 * @param l 区間の左端（含む）
	 * @param r 区間の右端（含まない）
	 */
	public static void sort(final int[] x, final int[] y, final int l, final int r) {
		Objects.checkFromToIndex(l, r, x.length);
		Objects.checkFromToIndex(l, r, y.length);
		final int n = r - l;
		final long[] a = new long[n];
		for (int i = 0; i < n; i++) a[i] = (long) x[l + i] << 32 | (y[l + i] ^ Integer.MIN_VALUE) & 0xFFFFFFFFL;
		sort(a, 0, n);
		for (int i = 0; i < n; i++) {
			final long v = a[i];
			x[l + i] = (int) (v >> 32);
			y[l + i] = (int) v ^ Integer.MIN_VALUE;
		}
	}

	/**
	 * 桁ごとの個数を、first の桁から順に offset から並べたときの開始位置に置き換える。
	 */
	private static void toStartIndexes(final int[] count, final int first, final int offset) {
		for (int i = 0, sum = offset; i < 256; i++) {
			final int digit = (first + i) & 255, c = count[digit];
			count[digit] = sum;
			sum += c;
		}
	}
}
