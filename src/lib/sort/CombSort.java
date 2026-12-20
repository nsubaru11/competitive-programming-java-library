package lib.sort;

/** コムソート。比べる間隔を約1.3分の1ずつ縮めます。間隔が9か10になるときは、性能が落ちるため11にします。安定ソートではありません。 */
public final class CombSort {
	private static final double SHRINK_FACTOR = 1.3;

	private CombSort() {}

	public static void sort(final int[] a) {
		final int n = a.length;
		boolean sorted = false;
		for (int gap = n; gap > 1 || !sorted; ) {
			gap = (int) (gap / SHRINK_FACTOR);
			if (gap == 9 || gap == 10) gap = 11;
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
