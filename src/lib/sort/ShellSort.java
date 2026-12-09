package lib.sort;

/**
 * シェルソートで配列を昇順に並べ替えます。間隔は {@code 4^k + 3 * 2^(k - 1) + 1} と1です。安定ソートではありません。
 */
@SuppressWarnings("unused")
public final class ShellSort {
	private ShellSort() {}

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final int[] a) {
		final int n = a.length;
		int h = 1;
		int k = 1;
		while (n > h) {
			h = (int) (Math.pow(4, k) + 3 * Math.pow(2, k - 1) + 1);
			k++;
		}
		k--;
		while (k >= 0) {
			if (k == 0) {
				h = 1;
			} else {
				h = (int) (Math.pow(4, k) + 3 * Math.pow(2, k - 1) + 1);
			}
			for (int i = 0; i < h; i++) {
				for (int j = i + h - 1; j < n; j += h) {
					int idx = j;
					while (idx >= h && a[idx - h] > a[idx]) {
						swap(a, idx - h, idx);
						idx -= h;
					}
				}
			}
			k--;
		}
	}

	private static void swap(final int[] a, final int i, final int j) {
		final int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
