package lib.sort;

import java.util.*;

/**
 * 挿入ソートで配列を昇順に並べ替えます。安定ソートです。転倒数も数えられます。
 */
@SuppressWarnings("unused")
public final class InsertionSort {
	private InsertionSort() {}

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final char[] a) {
		sort(a, 0, a.length);
	}

	/**
	 * 半開区間 {@code [l, r)} を昇順に並べ替えます。
	 */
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

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	/**
	 * 半開区間 {@code [l, r)} を昇順に並べ替えます。
	 */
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

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final long[] a) {
		sort(a, 0, a.length);
	}

	/**
	 * 半開区間 {@code [l, r)} を昇順に並べ替えます。
	 */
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

	/**
	 * 列を辞書順の昇順に並べ替えます。{@code a[k][i]} の列 i を、0行目、1行目の順に比べます。各行の長さは等しいものとします。
	 */
	public static void sort(final int[][] a) {
		sort(a, 0, a[0].length);
	}

	/**
	 * 半開区間 {@code [l, r)} の列を辞書順の昇順に並べ替えます。各行の同じ位置の値を一緒に動かします。
	 */
	public static void sort(final int[][] a, final int l, final int r) {
		for (final int[] row : a) Objects.checkFromToIndex(l, r, row.length);
		sort(a, l, r, new int[a.length][1]);
	}

	/**
	 * 各行の0列目を作業用に使う版。{@link MergeSort} が作業用の配列を使い回すために使う。
	 */
	static void sort(final int[][] a, final int l, final int r, final int[][] tmp) {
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

	/**
	 * x の列 i が y の列 j より辞書順で小さいか。0行目から順に比べ、最初に値が違った行で決める。
	 */
	static boolean less(final int[][] x, final int i, final int[][] y, final int j) {
		for (int p = 0; p < x.length; p++) {
			final int u = x[p][i], v = y[p][j];
			if (u != v) return u < v;
		}
		return false;
	}

	/**
	 * 列を辞書順の昇順に並べ替えます。{@code a[k][i]} の列 i を、0行目、1行目の順に比べます。各行の長さは等しいものとします。
	 */
	public static void sort(final long[][] a) {
		sort(a, 0, a[0].length);
	}

	/**
	 * 半開区間 {@code [l, r)} の列を辞書順の昇順に並べ替えます。各行の同じ位置の値を一緒に動かします。
	 */
	public static void sort(final long[][] a, final int l, final int r) {
		for (final long[] row : a) Objects.checkFromToIndex(l, r, row.length);
		sort(a, l, r, new long[a.length][1]);
	}

	/**
	 * 各行の0列目を作業用に使う版。{@link MergeSort} が作業用の配列を使い回すために使う。
	 */
	static void sort(final long[][] a, final int l, final int r, final long[][] tmp) {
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

	/**
	 * x の列 i が y の列 j より辞書順で小さいか。0行目から順に比べ、最初に値が違った行で決める。
	 */
	static boolean less(final long[][] x, final int i, final long[][] y, final int j) {
		for (int p = 0; p < x.length; p++) {
			final long u = x[p][i], v = y[p][j];
			if (u != v) return u < v;
		}
		return false;
	}

	/**
	 * 配列全体の転倒数（{@code i < j && a[i] > a[j]} を満たす組の個数）を返します。a は変更しません。
	 */
	public static long inversionCount(final int[] a) {
		return inversionCount(a, 0, a.length);
	}

	/**
	 * 半開区間 {@code [l, r)} の転倒数（{@code i < j && a[i] > a[j]} を満たす組の個数）を返します。a は変更しません。
	 */
	public static long inversionCount(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		return sortAndCount(Arrays.copyOfRange(a, l, r));
	}

	/**
	 * 配列全体の転倒数（{@code i < j && a[i] > a[j]} を満たす組の個数）を返します。a は変更しません。
	 */
	public static long inversionCount(final long[] a) {
		return inversionCount(a, 0, a.length);
	}

	/**
	 * 半開区間 {@code [l, r)} の転倒数（{@code i < j && a[i] > a[j]} を満たす組の個数）を返します。a は変更しません。
	 */
	public static long inversionCount(final long[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		return sortAndCount(Arrays.copyOfRange(a, l, r));
	}

	/**
	 * 配列全体を昇順に並べ替え、並べ替え前の転倒数を返します。
	 */
	public static long sortAndCount(final int[] a) {
		return sortAndCount(a, 0, a.length);
	}

	/**
	 * 半開区間 {@code [l, r)} を昇順に並べ替え、並べ替え前の転倒数を返します。
	 */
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

	/**
	 * 配列全体を昇順に並べ替え、並べ替え前の転倒数を返します。
	 */
	public static long sortAndCount(final long[] a) {
		return sortAndCount(a, 0, a.length);
	}

	/**
	 * 半開区間 {@code [l, r)} を昇順に並べ替え、並べ替え前の転倒数を返します。
	 */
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
