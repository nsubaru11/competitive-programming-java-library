package lib.sort;

/**
 * ヒープソートで配列を昇順に並べ替えます。安定ソートではありません。
 */
@SuppressWarnings("unused")
public final class HeapSort {
	// この要素数以下は挿入ソートで並べ替える
	private static final int THRESHOLD = 256;

	private HeapSort() {}

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final int[] a) {
		final int n = a.length;
		if (n <= THRESHOLD) {
			InsertionSort.sort(a);
			return;
		}
		final int firstLeaf = (n + 2) >> 2;
		for (int i = firstLeaf - 1; i >= 0; i--) {
			shiftDown(a, i, a[i], n);
		}
		for (int i = 0; i < n; i++) {
			final int end = n - i - 1;
			final int v = a[end];
			a[end] = a[0];
			shiftDownBottomUp(a, v, end);
		}
	}

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final long[] a) {
		final int n = a.length;
		if (n <= THRESHOLD) {
			InsertionSort.sort(a);
			return;
		}
		final int firstLeaf = (n + 2) >> 2;
		for (int i = firstLeaf - 1; i >= 0; i--) {
			shiftDown(a, i, a[i], n);
		}
		for (int i = 0; i < n; i++) {
			final int end = n - i - 1;
			final long v = a[end];
			a[end] = a[0];
			shiftDownBottomUp(a, v, end);
		}
	}

	private static void shiftDown(final int[] a, int p, final int v, final int n) {
		final int firstLeaf = (n + 2) >> 2;
		while (p < firstLeaf) {
			final int j = maxChild(a, p << 2 | 1, n);
			if (v >= a[j]) break;
			a[p] = a[j];
			p = j;
		}
		a[p] = v;
	}

	private static void shiftDown(final long[] a, int p, final long v, final int n) {
		final int firstLeaf = (n + 2) >> 2;
		while (p < firstLeaf) {
			final int j = maxChild(a, p << 2 | 1, n);
			if (v >= a[j]) break;
			a[p] = a[j];
			p = j;
		}
		a[p] = v;
	}

	private static void shiftDownBottomUp(final int[] a, final int v, final int n) {
		int p = 0;
		final int firstLeaf = (n + 2) >> 2;
		while (p < firstLeaf) {
			final int j = maxChild(a, p << 2 | 1, n);
			a[p] = a[j];
			p = j;
		}
		while (p > 0) {
			final int parent = (p - 1) >> 2;
			if (a[parent] >= v) break;
			a[p] = a[parent];
			p = parent;
		}
		a[p] = v;
	}

	private static void shiftDownBottomUp(final long[] a, final long v, final int n) {
		int p = 0;
		final int firstLeaf = (n + 2) >> 2;
		while (p < firstLeaf) {
			final int j = maxChild(a, p << 2 | 1, n);
			a[p] = a[j];
			p = j;
		}
		while (p > 0) {
			final int parent = (p - 1) >> 2;
			if (a[parent] >= v) break;
			a[p] = a[parent];
			p = parent;
		}
		a[p] = v;
	}

	private static int maxChild(final int[] a, final int first, final int n) {
		int max = first;
		if (first + 1 < n && a[max] < a[first + 1]) max = first + 1;
		if (first + 2 < n && a[max] < a[first + 2]) max = first + 2;
		if (first + 3 < n && a[max] < a[first + 3]) max = first + 3;
		return max;
	}

	private static int maxChild(final long[] a, final int first, final int n) {
		int max = first;
		if (first + 1 < n && a[max] < a[first + 1]) max = first + 1;
		if (first + 2 < n && a[max] < a[first + 2]) max = first + 2;
		if (first + 3 < n && a[max] < a[first + 3]) max = first + 3;
		return max;
	}
}
