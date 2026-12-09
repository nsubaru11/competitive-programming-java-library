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

	static long inversionCount(final int[] a) {
		return inversionCount(a, 0, a.length);
	}

	static long inversionCount(final int[] a, int left, int right) {
		Objects.checkFromToIndex(left, right, a.length);
		final int[] b = Arrays.copyOfRange(a, left, right);
		final int n = right - left;
		long cnt = 0;
		for (int i = 0; i < n; i += 16) cnt += InsertionSort.sortAndCount(b, i, Math.min(i + 16, n));
		if (n <= 16) return cnt;
		final int[] tmp = new int[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int l = 0; l + len < n; l += len << 1) {
				final int m = l + len, r = Math.min(m + len, n);
				if (b[m - 1] <= b[m]) continue;
				System.arraycopy(b, l, tmp, 0, len);
				int i = 0, j = m, k = l;
				while (i < len && j < r) {
					if (b[j] < tmp[i]) {
						cnt += len - i;
						b[k++] = b[j++];
					} else {
						b[k++] = tmp[i++];
					}
				}
				while (i < len) b[k++] = tmp[i++];
			}
		}
		return cnt;
	}

	static long inversionCount(final long[] a) {
		return inversionCount(a, 0, a.length);
	}

	static long inversionCount(final long[] a, int left, int right) {
		Objects.checkFromToIndex(left, right, a.length);
		final long[] b = Arrays.copyOfRange(a, left, right);
		final int n = right - left;
		long cnt = 0;
		for (int i = 0; i < n; i += 16) cnt += InsertionSort.sortAndCount(b, i, Math.min(i + 16, n));
		if (n <= 16) return cnt;
		final long[] tmp = new long[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int l = 0; l + len < n; l += len << 1) {
				final int m = l + len, r = Math.min(m + len, n);
				if (b[m - 1] <= b[m]) continue;
				System.arraycopy(b, l, tmp, 0, len);
				int i = 0, j = m, k = l;
				while (i < len && j < r) {
					if (b[j] < tmp[i]) {
						cnt += len - i;
						b[k++] = b[j++];
					} else {
						b[k++] = tmp[i++];
					}
				}
				while (i < len) b[k++] = tmp[i++];
			}
		}
		return cnt;
	}
}
