package lib.sort;

import java.util.*;

@SuppressWarnings("unused")
public class MergeSort {

	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final int[] a, int left, int right) {
		Objects.checkFromToIndex(left, right, a.length);
		final int n = right - left;
		for (int i = left; i < right; i += 16) InsertionSort.sort(a, i, Math.min(i + 16, right));
		if (n <= 16) return;
		final int[] tmp = new int[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int l = left; l + len < right; l += len << 1) {
				final int m = l + len, r = Math.min(m + len, right);
				if (a[m - 1] <= a[m]) continue;
				System.arraycopy(a, l, tmp, 0, len);
				int i = 0, j = m, k = l;
				while (i < len && j < r) a[k++] = a[j] < tmp[i] ? a[j++] : tmp[i++];
				while (i < len) a[k++] = tmp[i++];
			}
		}
	}

	public static void sort(final long[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final long[] a, int left, int right) {
		Objects.checkFromToIndex(left, right, a.length);
		final int n = right - left;
		for (int i = left; i < right; i += 16) InsertionSort.sort(a, i, Math.min(i + 16, right));
		if (n <= 16) return;
		final long[] tmp = new long[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int l = left; l + len < right; l += len << 1) {
				final int m = l + len, r = Math.min(m + len, right);
				if (a[m - 1] <= a[m]) continue;
				System.arraycopy(a, l, tmp, 0, len);
				int i = 0, j = m, k = l;
				while (i < len && j < r) a[k++] = a[j] < tmp[i] ? a[j++] : tmp[i++];
				while (i < len) a[k++] = tmp[i++];
			}
		}
	}

	/**
	 * 配列全体の転倒数（{@code i < j && a[i] > a[j]} を満たす組の個数）を返します。a は変更しません。
	 */
	public static long inversionCount(final int[] a) {
		return inversionCount(a, 0, a.length);
	}

	/**
	 * 半開区間 [left, right) の転倒数（{@code i < j && a[i] > a[j]} を満たす組の個数）を返します。a は変更しません。
	 */
	public static long inversionCount(final int[] a, final int left, final int right) {
		Objects.checkFromToIndex(left, right, a.length);
		return sortAndCount(Arrays.copyOfRange(a, left, right));
	}

	/**
	 * 配列全体の転倒数（{@code i < j && a[i] > a[j]} を満たす組の個数）を返します。a は変更しません。
	 */
	public static long inversionCount(final long[] a) {
		return inversionCount(a, 0, a.length);
	}

	/**
	 * 半開区間 [left, right) の転倒数（{@code i < j && a[i] > a[j]} を満たす組の個数）を返します。a は変更しません。
	 */
	public static long inversionCount(final long[] a, final int left, final int right) {
		Objects.checkFromToIndex(left, right, a.length);
		return sortAndCount(Arrays.copyOfRange(a, left, right));
	}

	/**
	 * 配列全体を昇順に並べ替え、並べ替え前の転倒数を返します。
	 */
	public static long sortAndCount(final int[] a) {
		return sortAndCount(a, 0, a.length);
	}

	/**
	 * 半開区間 [left, right) を昇順に並べ替え、並べ替え前の転倒数を返します。
	 */
	public static long sortAndCount(final int[] a, final int left, final int right) {
		Objects.checkFromToIndex(left, right, a.length);
		final int n = right - left;
		long cnt = 0;
		for (int i = left; i < right; i += 16) cnt += InsertionSort.sortAndCount(a, i, Math.min(i + 16, right));
		if (n <= 16) return cnt;
		final int[] tmp = new int[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int l = left; l + len < right; l += len << 1) {
				final int m = l + len, r = Math.min(m + len, right);
				if (a[m - 1] <= a[m]) continue;
				System.arraycopy(a, l, tmp, 0, len);
				int i = 0, j = m, k = l;
				while (i < len && j < r) {
					if (a[j] < tmp[i]) {
						cnt += len - i;
						a[k++] = a[j++];
					} else {
						a[k++] = tmp[i++];
					}
				}
				while (i < len) a[k++] = tmp[i++];
			}
		}
		return cnt;
	}

	/**
	 * 配列全体を昇順に並べ替え、並べ替え前の転倒数を返します。
	 */
	public static long sortAndCount(final long[] a) {
		return sortAndCount(a, 0, a.length);
	}

	/**
	 * 半開区間 [left, right) を昇順に並べ替え、並べ替え前の転倒数を返します。
	 */
	public static long sortAndCount(final long[] a, final int left, final int right) {
		Objects.checkFromToIndex(left, right, a.length);
		final int n = right - left;
		long cnt = 0;
		for (int i = left; i < right; i += 16) cnt += InsertionSort.sortAndCount(a, i, Math.min(i + 16, right));
		if (n <= 16) return cnt;
		final long[] tmp = new long[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int l = left; l + len < right; l += len << 1) {
				final int m = l + len, r = Math.min(m + len, right);
				if (a[m - 1] <= a[m]) continue;
				System.arraycopy(a, l, tmp, 0, len);
				int i = 0, j = m, k = l;
				while (i < len && j < r) {
					if (a[j] < tmp[i]) {
						cnt += len - i;
						a[k++] = a[j++];
					} else {
						a[k++] = tmp[i++];
					}
				}
				while (i < len) a[k++] = tmp[i++];
			}
		}
		return cnt;
	}
}
