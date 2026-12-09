package lib.sort;

/**
 * 奇偶ソートで配列を昇順に並べ替えます。安定ソートです。
 */
@SuppressWarnings("unused")
public final class OddEvenSort {
	private OddEvenSort() {}

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final int[] a) {
		final int n = a.length;
		boolean swapped = true;
		while (swapped) {
			swapped = false;
			for (int i = 0; i < n - 1; i += 2) {
				if (a[i] > a[i + 1]) {
					swap(a, i, i + 1);
					swapped = true;
				}
			}
			for (int i = 1; i < n - 1; i += 2) {
				if (a[i] > a[i + 1]) {
					swap(a, i, i + 1);
					swapped = true;
				}
			}
		}
	}

	private static void swap(final int[] a, final int i, final int j) {
		final int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
