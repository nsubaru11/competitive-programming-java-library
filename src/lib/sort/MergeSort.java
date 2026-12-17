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
	 * 列を辞書順の昇順に並べ替えます。{@code a[k][i]} の列 i を、0行目、1行目の順に比べます。各行の長さは等しく、1行以上あるものとします。
	 * 安定ソートです。
	 */
	public static void sort(final int[][] a) {
		sort(a, 0, a[0].length);
	}

	/**
	 * 半開区間 {@code [l, r)} の列を辞書順の昇順に並べ替えます。各行の同じ位置の値を一緒に動かします。安定ソートです。
	 */
	public static void sort(final int[][] a, final int l, final int r) {
		final int n = a.length, m = r - l;
		for (final int[] row : a) Objects.checkFromToIndex(l, r, row.length);
		if (m <= 16) {
			InsertionSort.sort(a, l, r);
			return;
		}
		int cap = 16;
		while (cap << 1 < m) cap <<= 1;
		final int[][] tmp = new int[n][cap];
		for (int i = l; i < r; i += 16) InsertionSort.sort(a, i, Math.min(i + 16, r), tmp);
		for (int len = 16; len < m; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = Math.min(mid + len, r);
				if (!InsertionSort.less(a, mid, a, mid - 1)) continue;
				for (int p = 0; p < n; p++) System.arraycopy(a[p], lo, tmp[p], 0, len);
				int i = 0, j = mid, k = lo;
				while (i < len && j < hi) {
					if (InsertionSort.less(a, j, tmp, i)) {
						for (int p = 0; p < n; p++) a[p][k] = a[p][j];
						j++;
					} else {
						for (int p = 0; p < n; p++) a[p][k] = tmp[p][i];
						i++;
					}
					k++;
				}
				while (i < len) {
					for (int p = 0; p < n; p++) a[p][k] = tmp[p][i];
					k++;
					i++;
				}
			}
		}
	}

	/**
	 * 列を辞書順の昇順に並べ替えます。{@code a[k][i]} の列 i を、0行目、1行目の順に比べます。各行の長さは等しく、1行以上あるものとします。
	 * 安定ソートです。
	 */
	public static void sort(final long[][] a) {
		sort(a, 0, a[0].length);
	}

	/**
	 * 半開区間 {@code [l, r)} の列を辞書順の昇順に並べ替えます。各行の同じ位置の値を一緒に動かします。安定ソートです。
	 */
	public static void sort(final long[][] a, final int l, final int r) {
		final int n = a.length, m = r - l;
		for (final long[] row : a) Objects.checkFromToIndex(l, r, row.length);
		if (m <= 16) {
			InsertionSort.sort(a, l, r);
			return;
		}
		int cap = 16;
		while (cap << 1 < m) cap <<= 1;
		final long[][] tmp = new long[n][cap];
		for (int i = l; i < r; i += 16) InsertionSort.sort(a, i, Math.min(i + 16, r), tmp);
		for (int len = 16; len < m; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = Math.min(mid + len, r);
				if (!InsertionSort.less(a, mid, a, mid - 1)) continue;
				for (int p = 0; p < n; p++) System.arraycopy(a[p], lo, tmp[p], 0, len);
				int i = 0, j = mid, k = lo;
				while (i < len && j < hi) {
					if (InsertionSort.less(a, j, tmp, i)) {
						for (int p = 0; p < n; p++) a[p][k] = a[p][j];
						j++;
					} else {
						for (int p = 0; p < n; p++) a[p][k] = tmp[p][i];
						i++;
					}
					k++;
				}
				while (i < len) {
					for (int p = 0; p < n; p++) a[p][k] = tmp[p][i];
					k++;
					i++;
				}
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
