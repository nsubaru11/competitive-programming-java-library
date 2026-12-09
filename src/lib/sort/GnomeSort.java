package lib.sort;

/**
 * ノームソートで配列を昇順に並べ替えます。安定ソートです。
 */
@SuppressWarnings("unused")
public final class GnomeSort {
	private GnomeSort() {}

	/**
	 * 配列全体を昇順に並べ替えます。戻ったあとは、確定済みの先頭の位置まで一度に進みます。
	 */
	public static void sort(final int[] a) {
		final int n = a.length;
		for (int i = 0, maxIdx = 0; i < n - 1; ) {
			if (a[i] > a[i + 1]) {
				swap(a, i, i + 1);
				i = i > 1 ? i - 1 : 0;
			} else {
				i = ++maxIdx;
			}
		}
	}

	/**
	 * 配列全体を昇順に並べ替えます。戻ったあとは、1つずつ進みます。
	 */
	public static void basicSort(final int[] a) {
		final int n = a.length;
		for (int i = 0; i < n - 1; ) {
			if (a[i] > a[i + 1]) {
				swap(a, i, i + 1);
				i = i > 1 ? i - 1 : 0;
			} else {
				i++;
			}
		}
	}

	private static void swap(final int[] a, final int i, final int j) {
		final int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
