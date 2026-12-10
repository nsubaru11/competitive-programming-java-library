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
		if (n <= 32) {
			InsertionSort.sort(a);
			return;
		}
		final int quarter = (n + 2) >> 2;
		for (int i = quarter - 1; i >= 0; i--) {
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
		if (n <= 32) {
			InsertionSort.sort(a);
			return;
		}
		final int quarter = (n + 2) >> 2;
		for (int i = quarter - 1; i >= 0; i--) {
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
		final int quarter = (n + 2) >> 2;
		while (p < quarter) {
			final int j = maxIdx(a, p << 2 | 1, n);
			if (v >= a[j]) break;
			a[p] = a[j];
			p = j;
		}
		a[p] = v;
	}

	private static void shiftDown(final long[] a, int p, final long v, final int n) {
		final int quarter = (n + 2) >> 2;
		while (p < quarter) {
			final int j = maxIdx(a, p << 2 | 1, n);
			if (v >= a[j]) break;
			a[p] = a[j];
			p = j;
		}
		a[p] = v;
	}

	private static void shiftDownBottomUp(final int[] a, final int v, final int n) {
		int p = 0;
		final int quarter = (n + 2) >> 2;
		while (p < quarter) {
			final int j = maxIdx(a, p << 2 | 1, n);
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
		final int quarter = (n + 2) >> 2;
		while (p < quarter) {
			final int j = maxIdx(a, p << 2 | 1, n);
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

	private static int maxIdx(final int[] a, final int i, final int n) {
		int maxIdx = i;
		if (i + 3 < n) {
			if (a[maxIdx] < a[i + 1]) maxIdx = i + 1;
			if (a[maxIdx] < a[i + 2]) maxIdx = i + 2;
			if (a[maxIdx] < a[i + 3]) maxIdx = i + 3;
		} else if (i + 2 < n) {
			if (a[maxIdx] < a[i + 1]) maxIdx = i + 1;
			if (a[maxIdx] < a[i + 2]) maxIdx = i + 2;
		} else if (i + 1 < n) {
			if (a[maxIdx] < a[i + 1]) maxIdx = i + 1;
		}
		return maxIdx;
	}

	private static int maxIdx(final long[] a, final int i, final int n) {
		int maxIdx = i;
		if (i + 3 < n) {
			if (a[maxIdx] < a[i + 1]) maxIdx = i + 1;
			if (a[maxIdx] < a[i + 2]) maxIdx = i + 2;
			if (a[maxIdx] < a[i + 3]) maxIdx = i + 3;
		} else if (i + 2 < n) {
			if (a[maxIdx] < a[i + 1]) maxIdx = i + 1;
			if (a[maxIdx] < a[i + 2]) maxIdx = i + 2;
		} else if (i + 1 < n) {
			if (a[maxIdx] < a[i + 1]) maxIdx = i + 1;
		}
		return maxIdx;
	}
}
