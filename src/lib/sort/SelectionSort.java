package lib.sort;

/** 選択ソート。安定ソートではありません。 */
public final class SelectionSort {
	private SelectionSort() {}

	public static void sort(final int[] a) {
		final int n = a.length;
		for (int i = 0; i < n; i++) {
			int mnIdx = i;
			for (int j = i + 1; j < n; j++) if (a[j] < a[mnIdx]) mnIdx = j;
			swap(a, i, mnIdx);
		}
	}

	/** 残りの最小値と最大値を、両端に同時に置きます。 */
	public static void doubleEndedSort(final int[] a) {
		int l = 0, r = a.length;
		while (l < r) {
			int mnIdx = l, mxIdx = l;
			for (int i = l + 1; i < r; i++) {
				if (a[i] < a[mnIdx]) mnIdx = i;
				if (a[i] > a[mxIdx]) mxIdx = i;
			}
			if (l == mxIdx && r - 1 == mnIdx) {
				swap(a, l, r - 1);
			} else if (l == mxIdx) {
				swap(a, r - 1, mxIdx);
				swap(a, l, mnIdx);
			} else {
				swap(a, l, mnIdx);
				swap(a, r - 1, mxIdx);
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
