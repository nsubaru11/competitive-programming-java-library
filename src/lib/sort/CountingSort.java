package lib.sort;

import java.util.*;

/**
 * Counting Sort。値域が小さい整数配列を O(N + K) でソートする。
 */
@SuppressWarnings("unused")
public final class CountingSort {
	private CountingSort() {}

	/**
	 * char 配列を昇順に整列する。値の幅（最大値 - 最小値）に比例するメモリを使う。
	 *
	 * @param a 整列する配列
	 */
	public static void sort(final char[] a) {
		sort(a, 0, a.length);
	}

	/**
	 * char 配列の半開区間 {@code [l, r)} を昇順に整列する。値の幅（最大値 - 最小値）に比例するメモリを使う。
	 *
	 * @param a 整列する配列
	 * @param l 区間の左端（含む）
	 * @param r 区間の右端（含まない）
	 */
	public static void sort(final char[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		if (l == r) return;
		char min = a[l], max = a[l];
		for (int i = l + 1; i < r; i++) {
			final char v = a[i];
			if (v < min) min = v;
			else if (v > max) max = v;
		}
		sort(a, l, r, min, max);
	}

	/**
	 * int 配列を昇順に整列する。値の幅（最大値 - 最小値）に比例するメモリを使う。
	 *
	 * @param a 整列する配列
	 */
	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	/**
	 * int 配列の半開区間 {@code [l, r)} を昇順に整列する。値の幅（最大値 - 最小値）に比例するメモリを使う。
	 *
	 * @param a 整列する配列
	 * @param l 区間の左端（含む）
	 * @param r 区間の右端（含まない）
	 */
	public static void sort(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		if (l == r) return;
		int min = a[l], max = a[l];
		for (int i = l + 1; i < r; i++) {
			final int v = a[i];
			if (v < min) min = v;
			else if (v > max) max = v;
		}
		sort(a, l, r, min, max);
	}

	/**
	 * 区間の値がすべて {@code [min, max]} にあると分かっている場合の本体。{@link Sorter} が走査を繰り返さないために使う。
	 */
	static void sort(final char[] a, final int l, final int r, final char min, final char max) {
		final int[] count = new int[max - min + 1];
		for (int i = l; i < r; i++) count[a[i] - min]++;
		for (int i = l, v = 0; i < r; v++) {
			final int c = count[v];
			if (c != 0) Arrays.fill(a, i, i += c, (char) (v + min));
		}
	}

	/**
	 * 区間の値がすべて {@code [min, max]} にあると分かっている場合の本体。{@link Sorter} が走査を繰り返さないために使う。
	 */
	static void sort(final int[] a, final int l, final int r, final int min, final int max) {
		final int[] count = new int[max - min + 1];
		for (int i = l; i < r; i++) count[a[i] - min]++;
		for (int i = l, v = 0; i < r; v++) {
			final int c = count[v];
			if (c != 0) Arrays.fill(a, i, i += c, v + min);
		}
	}
}
