package lib.sort;

import static java.lang.Math.*;

/** シェルソート。間隔は {@code 4^k + 3 * 2^(k - 1) + 1} と1です。安定ソートではありません。 */
public final class ShellSort {
	private ShellSort() {}

	public static void sort(final int[] a) {
		final int n = a.length;
		int k = 0;
		while (gap(k + 1) < n) k++;
		for (; k >= 0; k--) {
			final int h = gap(k);
			for (int i = 0; i < h; i++) {
				for (int j = i + h - 1; j < n; j += h) {
					int idx = j;
					while (idx >= h && a[idx - h] > a[idx]) {
						swap(a, idx - h, idx);
						idx -= h;
					}
				}
			}
		}
	}

	private static int gap(final int k) {
		return k == 0 ? 1 : (int) (pow(4, k) + 3 * pow(2, k - 1) + 1);
	}

	private static void swap(final int[] a, final int i, final int j) {
		final int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
