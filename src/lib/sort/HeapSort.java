package lib.sort;

/**
 * ヒープソートで配列を昇順に並べ替えます。安定ソートではありません。
 */
@SuppressWarnings("unused")
public final class HeapSort {
	private HeapSort() {}

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final int[] a) {
		final int n = a.length;
		for (int i = 0; i < n; i++) {
			int child = i;
			int parent = (i - 1) >> 1;
			while (child > 0 && a[parent] < a[child]) {
				swap(a, child, parent);
				child = parent;
				parent = (child - 1) >> 1;
			}
		}
		for (int i = 0; i < n; i++) {
			final int end = n - i - 1;
			swap(a, 0, end);
			int parent = 0;
			while (true) {
				int child = ((parent + 1) << 1) - 1;
				if (child >= end) break;
				if (child + 1 < end && a[child] < a[child + 1]) child++;
				if (a[parent] < a[child]) {
					swap(a, parent, child);
					parent = child;
				} else {
					break;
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
