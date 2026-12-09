package lib.sort;

import java.util.*;

/**
 * マージソートで配列を昇順に並べ替えます。安定ソートです。転倒数も数えられます。
 */
@SuppressWarnings("unused")
public final class MergeSort {
	private MergeSort() {}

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
		final int n = r - l;
		for (int i = l; i < r; i += 16) InsertionSort.sort(a, i, Math.min(i + 16, r));
		if (n <= 16) return;
		final int[] tmp = new int[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = Math.min(mid + len, r);
				if (a[mid - 1] <= a[mid]) continue;
				System.arraycopy(a, lo, tmp, 0, len);
				int i = 0, j = mid, k = lo;
				while (i < len && j < hi) a[k++] = a[j] < tmp[i] ? a[j++] : tmp[i++];
				while (i < len) a[k++] = tmp[i++];
			}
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
		final int n = r - l;
		for (int i = l; i < r; i += 16) InsertionSort.sort(a, i, Math.min(i + 16, r));
		if (n <= 16) return;
		final long[] tmp = new long[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = Math.min(mid + len, r);
				if (a[mid - 1] <= a[mid]) continue;
				System.arraycopy(a, lo, tmp, 0, len);
				int i = 0, j = mid, k = lo;
				while (i < len && j < hi) a[k++] = a[j] < tmp[i] ? a[j++] : tmp[i++];
				while (i < len) a[k++] = tmp[i++];
			}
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
		final int n = r - l;
		long cnt = 0;
		for (int i = l; i < r; i += 16) cnt += InsertionSort.sortAndCount(a, i, Math.min(i + 16, r));
		if (n <= 16) return cnt;
		final int[] tmp = new int[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = Math.min(mid + len, r);
				if (a[mid - 1] <= a[mid]) continue;
				System.arraycopy(a, lo, tmp, 0, len);
				int i = 0, j = mid, k = lo;
				while (i < len && j < hi) {
					if (a[j] < tmp[i]) {
						cnt += len - i;
						a[k++] = a[j++];
					} else {
						a[k++] = tmp[i++];
					}
				}
				while (i < len) a[k++] = tmp[i++];
			}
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
		final int n = r - l;
		long cnt = 0;
		for (int i = l; i < r; i += 16) cnt += InsertionSort.sortAndCount(a, i, Math.min(i + 16, r));
		if (n <= 16) return cnt;
		final long[] tmp = new long[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = Math.min(mid + len, r);
				if (a[mid - 1] <= a[mid]) continue;
				System.arraycopy(a, lo, tmp, 0, len);
				int i = 0, j = mid, k = lo;
				while (i < len && j < hi) {
					if (a[j] < tmp[i]) {
						cnt += len - i;
						a[k++] = a[j++];
					} else {
						a[k++] = tmp[i++];
					}
				}
				while (i < len) a[k++] = tmp[i++];
			}
		}
		return cnt;
	}
}
