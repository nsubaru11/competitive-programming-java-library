package lib.sort;

import java.util.*;

import lib.util.function.*;

import static java.lang.Math.*;
import static java.util.Arrays.*;

/**
 * マージソート。安定ソートです。
 *
 * <p>{@code inversionCount} は転倒数（{@code i < j && a[i] > a[j]} を満たす組の個数）を返し、a は変更しません。
 * {@code sortAndCount} は、並べ替えながら、並べ替え前の転倒数を返します。
 * <p>{@code sortLinked} は、{@code a[k][i]} の位置 i を1組として、a[0]、a[1]、… の順に比べる辞書順で並べ替え、全配列の同じ位置の値を一緒に動かします。
 * 各配列の長さは等しく、1本以上あるものとします。
 * <p>{@link IntComparator}・{@link LongComparator} を受け取る版は、比較関数が負を返す側を先にします。同順位の要素は元の順序のままです。
 */
public final class MergeSort {
	private MergeSort() {}

	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		final int n = r - l;
		for (int i = l; i < r; i += 16) InsertionSort.sort(a, i, min(i + 16, r));
		if (n <= 16) return;
		final int[] tmp = new int[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = min(mid + len, r);
				if (a[mid - 1] <= a[mid]) continue;
				System.arraycopy(a, lo, tmp, 0, len);
				int i = 0, j = mid, k = lo;
				while (i < len && j < hi) a[k++] = a[j] < tmp[i] ? a[j++] : tmp[i++];
				while (i < len) a[k++] = tmp[i++];
			}
		}
	}

	public static void sort(final int[] a, final IntComparator c) {
		sort(a, 0, a.length, c);
	}

	public static void sort(final int[] a, final int l, final int r, final IntComparator c) {
		Objects.checkFromToIndex(l, r, a.length);
		final int n = r - l;
		for (int i = l; i < r; i += 16) InsertionSort.sort(a, i, min(i + 16, r), c);
		if (n <= 16) return;
		final int[] tmp = new int[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = min(mid + len, r);
				if (c.compare(a[mid - 1], a[mid]) <= 0) continue;
				System.arraycopy(a, lo, tmp, 0, len);
				int i = 0, j = mid, k = lo;
				while (i < len && j < hi) a[k++] = c.compare(a[j], tmp[i]) < 0 ? a[j++] : tmp[i++];
				while (i < len) a[k++] = tmp[i++];
			}
		}
	}

	public static void sort(final long[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final long[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		final int n = r - l;
		for (int i = l; i < r; i += 16) InsertionSort.sort(a, i, min(i + 16, r));
		if (n <= 16) return;
		final long[] tmp = new long[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = min(mid + len, r);
				if (a[mid - 1] <= a[mid]) continue;
				System.arraycopy(a, lo, tmp, 0, len);
				int i = 0, j = mid, k = lo;
				while (i < len && j < hi) a[k++] = a[j] < tmp[i] ? a[j++] : tmp[i++];
				while (i < len) a[k++] = tmp[i++];
			}
		}
	}

	public static void sort(final long[] a, final LongComparator c) {
		sort(a, 0, a.length, c);
	}

	public static void sort(final long[] a, final int l, final int r, final LongComparator c) {
		Objects.checkFromToIndex(l, r, a.length);
		final int n = r - l;
		for (int i = l; i < r; i += 16) InsertionSort.sort(a, i, min(i + 16, r), c);
		if (n <= 16) return;
		final long[] tmp = new long[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = min(mid + len, r);
				if (c.compare(a[mid - 1], a[mid]) <= 0) continue;
				System.arraycopy(a, lo, tmp, 0, len);
				int i = 0, j = mid, k = lo;
				while (i < len && j < hi) a[k++] = c.compare(a[j], tmp[i]) < 0 ? a[j++] : tmp[i++];
				while (i < len) a[k++] = tmp[i++];
			}
		}
	}

	public static void sortLinked(final int[][] a) {
		sortLinked(a, 0, a[0].length);
	}

	public static void sortLinked(final int[][] a, final int l, final int r) {
		final int n = a.length, m = r - l;
		for (final int[] row : a) Objects.checkFromToIndex(l, r, row.length);
		if (m <= 16) {
			InsertionSort.sortLinked(a, l, r);
			return;
		}
		int cap = 16;
		while (cap << 1 < m) cap <<= 1;
		final int[][] tmp = new int[n][cap];
		for (int i = l; i < r; i += 16) InsertionSort.sortLinked(a, i, min(i + 16, r), tmp);
		for (int len = 16; len < m; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = min(mid + len, r);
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

	public static void sortLinked(final long[][] a) {
		sortLinked(a, 0, a[0].length);
	}

	public static void sortLinked(final long[][] a, final int l, final int r) {
		final int n = a.length, m = r - l;
		for (final long[] row : a) Objects.checkFromToIndex(l, r, row.length);
		if (m <= 16) {
			InsertionSort.sortLinked(a, l, r);
			return;
		}
		int cap = 16;
		while (cap << 1 < m) cap <<= 1;
		final long[][] tmp = new long[n][cap];
		for (int i = l; i < r; i += 16) InsertionSort.sortLinked(a, i, min(i + 16, r), tmp);
		for (int len = 16; len < m; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = min(mid + len, r);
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

	public static long inversionCount(final int[] a) {
		return inversionCount(a, 0, a.length);
	}

	public static long inversionCount(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		return sortAndCount(copyOfRange(a, l, r));
	}

	public static long inversionCount(final long[] a) {
		return inversionCount(a, 0, a.length);
	}

	public static long inversionCount(final long[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		return sortAndCount(copyOfRange(a, l, r));
	}

	public static long sortAndCount(final int[] a) {
		return sortAndCount(a, 0, a.length);
	}

	public static long sortAndCount(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		final int n = r - l;
		long cnt = 0;
		for (int i = l; i < r; i += 16) cnt += InsertionSort.sortAndCount(a, i, min(i + 16, r));
		if (n <= 16) return cnt;
		final int[] tmp = new int[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = min(mid + len, r);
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

	public static long sortAndCount(final long[] a) {
		return sortAndCount(a, 0, a.length);
	}

	public static long sortAndCount(final long[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		final int n = r - l;
		long cnt = 0;
		for (int i = l; i < r; i += 16) cnt += InsertionSort.sortAndCount(a, i, min(i + 16, r));
		if (n <= 16) return cnt;
		final long[] tmp = new long[n];
		for (int len = 16; len < n; len <<= 1) {
			for (int lo = l; lo + len < r; lo += len << 1) {
				final int mid = lo + len, hi = min(mid + len, r);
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
