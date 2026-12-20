package lib.sort;

/** ヒープソート（4分ヒープ）。要素数が256以下のときは {@link InsertionSort} を使います。安定ソートではありません。 */
public final class HeapSort {
	private static final int THRESHOLD = 256;

	private HeapSort() {}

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
		int mx = first;
		if (first + 1 < n && a[mx] < a[first + 1]) mx = first + 1;
		if (first + 2 < n && a[mx] < a[first + 2]) mx = first + 2;
		if (first + 3 < n && a[mx] < a[first + 3]) mx = first + 3;
		return mx;
	}

	private static int maxChild(final long[] a, final int first, final int n) {
		int mx = first;
		if (first + 1 < n && a[mx] < a[first + 1]) mx = first + 1;
		if (first + 2 < n && a[mx] < a[first + 2]) mx = first + 2;
		if (first + 3 < n && a[mx] < a[first + 3]) mx = first + 3;
		return mx;
	}
}
