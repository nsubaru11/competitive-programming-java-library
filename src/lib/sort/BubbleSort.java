package lib.sort;

/**
 * バブルソートで配列を昇順に並べ替えます。安定ソートです。
 */
@SuppressWarnings("unused")
public final class BubbleSort {
	private BubbleSort() {}

	/**
	 * 配列全体を昇順に並べ替えます。最後に交換した位置より後ろは、以降の走査から外します。
	 */
	public static void sort(final int[] a) {
		final int n = a.length;
		for (int i = 0, r = n; i < n; i++) {
			boolean sorted = true;
			int last = 0;
			for (int j = 1; j < r; j++) {
				if (a[j - 1] > a[j]) {
					last = j;
					swap(a, j - 1, j);
					sorted = false;
				}
			}
			if (sorted) break;
			r = last;
		}
	}

	/**
	 * 配列全体を昇順に並べ替えます。走査する範囲を1回ごとに1つ縮め、交換が無ければ終了します。
	 */
	public static void basicSort(final int[] a) {
		final int n = a.length;
		for (int i = 0; i < n; i++) {
			boolean sorted = true;
			for (int j = 1; j < n - i; j++) {
				if (a[j - 1] > a[j]) {
					swap(a, j - 1, j);
					sorted = false;
				}
			}
			if (sorted) break;
		}
	}

	private static void swap(final int[] a, final int i, final int j) {
		final int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
