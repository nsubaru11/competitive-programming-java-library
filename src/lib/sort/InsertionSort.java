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
