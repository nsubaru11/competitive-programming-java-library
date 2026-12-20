package lib.sort;

/** バブルソート。安定ソートです。最後に交換した位置より後ろは、以降の走査から外します。 */
public final class BubbleSort {
	private BubbleSort() {}

	public static void sort(final int[] a) {
		final int n = a.length;
		for (int i = 0, r = n; i < n; i++) {
			int last = 0;
			for (int j = 1; j < r; j++) {
				if (a[j - 1] > a[j]) {
					last = j;
					swap(a, j - 1, j);
				}
			}
			if (last == 0) break;
			r = last;
		}
	}

	private static void swap(final int[] a, final int i, final int j) {
		final int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
