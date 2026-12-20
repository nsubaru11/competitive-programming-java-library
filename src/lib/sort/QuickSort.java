package lib.sort;

import java.util.*;

/** クイックソート。ピボットは区間の中央の値です。安定ソートではありません。 */
public final class QuickSort {
	private QuickSort() {}

	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		quickSort(a, l, r - 1);
	}

	private static void quickSort(final int[] a, final int i, final int j) {
		if (j <= i) return;
		int p = i;
		int q = j;
		final int mid = (i + j) >>> 1;
		final int pivot = a[mid];
		while (p < q) {
			while (p < q && pivot > a[p]) p++;
			while (p < q && pivot <= a[q]) q--;
			if (p >= q) break;
			swap(a, p, q);
			p++;
			q--;
		}
		while (q < j && a[q] <= pivot) q++;
		if (mid > q) {
			swap(a, mid, q);
			q += 1;
		}
		quickSort(a, i, p);
		quickSort(a, q, j);
	}

	private static void swap(final int[] a, final int i, final int j) {
		final int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
