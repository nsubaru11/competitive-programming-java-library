package lib.sort;

import java.util.*;

@SuppressWarnings("unused")
public class InsertionSort {

	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		for (int i = l + 1; i < r; i++) {
			int j = i;
			final int v = a[j];
			while (j > l && a[j - 1] > v) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = v;
		}
	}

	public static void sort(final long[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final long[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		for (int i = l + 1; i < r; i++) {
			int j = i;
			final long v = a[j];
			while (j > l && a[j - 1] > v) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = v;
		}
	}

	public static long inversionCount(final int[] a) {
		return inversionCount(a, 0, a.length);
	}

	public static long inversionCount(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		return sortAndCount(Arrays.copyOfRange(a, l, r), 0, r - l);
	}

	public static long inversionCount(final long[] a) {
		return inversionCount(a, 0, a.length);
	}

	public static long inversionCount(final long[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		return sortAndCount(Arrays.copyOfRange(a, l, r), 0, r - l);
	}

	static long sortAndCount(final int[] a, final int l, final int r) {
		long cnt = 0;
		for (int i = l + 1; i < r; i++) {
			int j = i;
			final int v = a[j];
			while (j > l && a[j - 1] > v) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = v;
			cnt += i - j;
		}
		return cnt;
	}

	static long sortAndCount(final long[] a, final int l, final int r) {
		long cnt = 0;
		for (int i = l + 1; i < r; i++) {
			int j = i;
			final long v = a[j];
			while (j > l && a[j - 1] > v) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = v;
			cnt += i - j;
		}
		return cnt;
	}
}
