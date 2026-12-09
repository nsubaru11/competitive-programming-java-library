package lib.sort;

/**
 * 選択ソートで配列を昇順に並べ替えます。安定ソートではありません。
 */
@SuppressWarnings("unused")
public final class SelectionSort {
	private SelectionSort() {}

	/**
	 * 配列全体を昇順に並べ替えます。残りの最小値を、先頭から順に置きます。
	 */
	public static void sort(final int[] a) {
		final int n = a.length;
		for (int i = 0; i < n; i++) {
			int min = a[i];
			int minIdx = i;
			for (int j = i + 1; j < n; j++) {
				if (min > a[j]) {
					min = a[j];
					minIdx = j;
				}
			}
			swap(a, i, minIdx);
		}
	}

	/**
	 * 配列全体を昇順に並べ替えます。残りの最小値と最大値を、両端に同時に置きます。
	 */
	public static void doubleEndedSort(final int[] a) {
		int l = 0;
		int r = a.length;
		while (l < r) {
			int min = a[l];
			int minIdx = l;
			int max = a[l];
			int maxIdx = l;
			for (int i = l + 1; i < r; i++) {
				if (a[i] < min) {
					min = a[i];
					minIdx = i;
				}
				if (a[i] > max) {
					max = a[i];
					maxIdx = i;
				}
			}
			if (l == maxIdx && r - 1 == minIdx) {
				swap(a, l, r - 1);
			} else if (l == maxIdx) {
				swap(a, r - 1, maxIdx);
				swap(a, l, minIdx);
			} else {
				swap(a, l, minIdx);
				swap(a, r - 1, maxIdx);
			}
			l++;
			r--;
		}
	}

	private static void swap(final int[] a, final int i, final int j) {
		final int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
