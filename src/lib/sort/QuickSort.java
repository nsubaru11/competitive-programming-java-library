package lib.sort;

import java.util.*;

/**
 * クイックソートで配列を昇順に並べ替えます。ピボットは区間の中央の値です。安定ソートではありません。
 */
@SuppressWarnings("unused")
public final class QuickSort {
	private QuickSort() {}

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	/**
	 * 半開区間 {@code [l, r)} を昇順に並べ替えます。
	 */
	public static void sort(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		quickSort(a, l, r - 1);
	}

	/**
	 * 閉区間 {@code [left, right]} を並べ替えます。
	 */
	private static void quickSort(final int[] a, final int left, final int right) {
		if (right <= left) return;
		int i = left;
		int j = right;
		final int mid = (left + right) >>> 1;
		final int pivot = a[mid];
		while (i < j) {
			while (i < j && pivot > a[i]) i++;
			while (i < j && pivot <= a[j]) j--;
			if (i >= j) break;
			swap(a, i, j);
			i++;
			j--;
		}
		while (j < right && a[j] <= pivot) j++;
		if (mid > j) {
			swap(a, mid, j);
			j += 1;
		}
		quickSort(a, left, i);
		quickSort(a, j, right);
	}

	private static void swap(final int[] a, final int i, final int j) {
		final int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
