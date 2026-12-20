package lib.sort;

/** シェイカーソート（双方向のバブルソート）。安定ソートです。 */
public final class ShakerSort {
	private ShakerSort() {}

	public static void sort(final int[] a) {
		final int n = a.length;
		int l = 0, r = n; // 位置が確定していない範囲 [l, r)
		for (int i = 0; i < n; i++) {
			boolean sorted = true;
			int last = 0;
			for (int j = l + 1; j < r; j++) {
				if (a[j - 1] > a[j]) {
					last = j;
					swap(a, j - 1, j);
					sorted = false;
				}
			}
			if (sorted) break;
			sorted = true;
			r = last;
			last = 0;
			for (int j = r - 1; j > l; j--) {
				if (a[j - 1] > a[j]) {
					last = j;
					swap(a, j - 1, j);
					sorted = false;
				}
			}
			if (sorted) break;
			l = last;
		}
	}

	private static void swap(final int[] a, final int i, final int j) {
		final int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
