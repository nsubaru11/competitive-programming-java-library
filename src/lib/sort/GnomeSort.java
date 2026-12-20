package lib.sort;

/** ノームソート。戻ったあとは、確定済みの先頭の位置まで一度に進みます。安定ソートです。 */
public final class GnomeSort {
	private GnomeSort() {}

	public static void sort(final int[] a) {
		final int n = a.length;
		for (int i = 0, mxIdx = 0; i < n - 1; ) {
			if (a[i] > a[i + 1]) {
				swap(a, i, i + 1);
				i = i > 1 ? i - 1 : 0;
			} else {
				i = ++mxIdx;
			}
		}
	}

	private static void swap(final int[] a, final int i, final int j) {
		final int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
