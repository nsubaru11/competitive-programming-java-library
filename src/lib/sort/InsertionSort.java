package lib.sort;

import java.util.*;

import lib.util.function.*;

/**
 * 挿入ソート。安定ソートです。
 *
 * <p>{@code sortAndCount} は、並べ替えながら、並べ替え前の転倒数（{@code i < j && a[i] > a[j]} を満たす組の個数）を返します。
 * <p>{@code sortLinked} は、{@code a[k][i]} の位置 i を1組として、a[0]、a[1]、… の順に比べる辞書順で並べ替え、全配列の同じ位置の値を一緒に動かします。
 * 各配列の長さは等しいものとします。
 */
public final class InsertionSort {
	private InsertionSort() {}

	public static void sort(final char[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final char[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		for (int i = l + 1; i < r; i++) {
			int j = i;
			final char v = a[j];
			while (j > l && a[j - 1] > v) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = v;
		}
	}

	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		for (int i = l + 1; i < r; i++) {
			int j = i;
			final int v = a[j];
			while (j > l && a[j - 1] > v) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = v;
		}
	}

	/** 比較関数で並べ替える版です。{@link MergeSort} が短い区間の整列に使います。 */
	static void sort(final int[] a, final int l, final int r, final IntComparator c) {
		for (int i = l + 1; i < r; i++) {
			int j = i;
			final int v = a[j];
			while (j > l && c.compare(a[j - 1], v) > 0) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = v;
		}
	}

	public static void sort(final long[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final long[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		for (int i = l + 1; i < r; i++) {
			int j = i;
			final long v = a[j];
			while (j > l && a[j - 1] > v) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = v;
		}
	}

	/** 比較関数で並べ替える版です。{@link MergeSort} が短い区間の整列に使います。 */
	static void sort(final long[] a, final int l, final int r, final LongComparator c) {
		for (int i = l + 1; i < r; i++) {
			int j = i;
			final long v = a[j];
			while (j > l && c.compare(a[j - 1], v) > 0) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = v;
		}
	}

	public static void sortLinked(final int[][] a) {
		sortLinked(a, 0, a[0].length);
	}

	public static void sortLinked(final int[][] a, final int l, final int r) {
		for (final int[] row : a) Objects.checkFromToIndex(l, r, row.length);
		sortLinked(a, l, r, new int[a.length][1]);
	}

	/** 各配列の位置0を作業用に使う版です。{@link MergeSort} が作業用の配列を使い回すために使います。 */
	static void sortLinked(final int[][] a, final int l, final int r, final int[][] tmp) {
		final int n = a.length;
		for (int i = l + 1; i < r; i++) {
			if (!less(a, i, a, i - 1)) continue;
			for (int p = 0; p < n; p++) tmp[p][0] = a[p][i];
			int j = i;
			do {
				for (int p = 0; p < n; p++) a[p][j] = a[p][j - 1];
				j--;
			} while (j > l && less(tmp, 0, a, j - 1));
			for (int p = 0; p < n; p++) a[p][j] = tmp[p][0];
		}
	}

	/** x の位置 i が y の位置 j より辞書順で小さいかを返します。 */
	static boolean less(final int[][] x, final int i, final int[][] y, final int j) {
		for (int p = 0; p < x.length; p++) {
			final int u = x[p][i], v = y[p][j];
			if (u != v) return u < v;
		}
		return false;
	}

	public static void sortLinked(final long[][] a) {
		sortLinked(a, 0, a[0].length);
	}

	public static void sortLinked(final long[][] a, final int l, final int r) {
		for (final long[] row : a) Objects.checkFromToIndex(l, r, row.length);
		sortLinked(a, l, r, new long[a.length][1]);
	}

	/** 各配列の位置0を作業用に使う版です。{@link MergeSort} が作業用の配列を使い回すために使います。 */
	static void sortLinked(final long[][] a, final int l, final int r, final long[][] tmp) {
		final int n = a.length;
		for (int i = l + 1; i < r; i++) {
			if (!less(a, i, a, i - 1)) continue;
			for (int p = 0; p < n; p++) tmp[p][0] = a[p][i];
			int j = i;
			do {
				for (int p = 0; p < n; p++) a[p][j] = a[p][j - 1];
				j--;
			} while (j > l && less(tmp, 0, a, j - 1));
			for (int p = 0; p < n; p++) a[p][j] = tmp[p][0];
		}
	}

	/** x の位置 i が y の位置 j より辞書順で小さいかを返します。 */
	static boolean less(final long[][] x, final int i, final long[][] y, final int j) {
		for (int p = 0; p < x.length; p++) {
			final long u = x[p][i], v = y[p][j];
			if (u != v) return u < v;
		}
		return false;
	}

	public static long sortAndCount(final int[] a) {
		return sortAndCount(a, 0, a.length);
	}

	public static long sortAndCount(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		long cnt = 0;
		for (int i = l + 1; i < r; i++) {
			int j = i;
			final int v = a[j];
			while (j > l && a[j - 1] > v) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = v;
			cnt += i - j;
		}
		return cnt;
	}

	public static long sortAndCount(final long[] a) {
		return sortAndCount(a, 0, a.length);
	}

	public static long sortAndCount(final long[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		long cnt = 0;
		for (int i = l + 1; i < r; i++) {
			int j = i;
			final long v = a[j];
			while (j > l && a[j - 1] > v) {
				a[j] = a[j - 1];
				j--;
			}
			a[j] = v;
			cnt += i - j;
		}
		return cnt;
	}
}
