package lib.sort;

/**
 * コムソートで配列を昇順に並べ替えます。比べる間隔を約1.3分の1ずつ縮めます。安定ソートではありません。
 */
@SuppressWarnings("unused")
public final class CombSort {
	private static final double SHRINK_FACTOR = 1.3;

	private CombSort() {}

	/**
	 * 配列全体を昇順に並べ替えます。間隔が9か10になるときは、11にします。
	 */
	public static void sort(final int[] a) {
		final int n = a.length;
		int gap = n;
		boolean sorted = false;
		while (gap > 1 || !sorted) {
			gap = (int) (gap / SHRINK_FACTOR);
			if (gap == 9 || gap == 10) gap = 11; // 9と10は性能が落ちるため11にする
			if (gap < 1) gap = 1;

			sorted = true;
			for (int i = 0; i + gap < n; i++) {
				if (a[i] > a[i + gap]) {
					swap(a, i, i + gap);
					sorted = false;
				}
			}
		}
	}

	/**
	 * 配列全体を昇順に並べ替えます。間隔を調整しない版です。
	 */
	public static void basicSort(final int[] a) {
		final int n = a.length;
		int gap = n;
		boolean sorted = false;
		while (gap > 1 || !sorted) {
			gap = (int) (gap / SHRINK_FACTOR);
			if (gap < 1) gap = 1;

			sorted = true;
			for (int i = 0; i + gap < n; i++) {
				if (a[i] > a[i + gap]) {
					swap(a, i, i + gap);
					sorted = false;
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
