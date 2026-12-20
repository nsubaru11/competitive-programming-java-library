package lib.sort;

import java.util.*;

import lib.ds.arrays.*;
import lib.util.*;
import lib.util.function.*;

/**
 * 整列と、整列に関する操作をまとめて提供します。
 *
 * <p>{@code int[]} は、要素数が少ないとき {@link Arrays#sort}、値の幅が要素数の半分より小さいとき {@link CountingSort}、それ以外は {@link RadixSort} を使います。
 * {@code char[]} は、要素数が32以下のとき {@link InsertionSort}、それ以外は {@link CountingSort} を使います。{@code long[]} は {@link RadixSort} を使います。
 * <p>{@code sortLinked} は、{@code a[k][i]} の位置 i を1組として、a[0]、a[1]、… の順に比べる辞書順で並べ替え、全配列の同じ位置の値を一緒に動かします。各配列の長さは等しいものとします。
 * 2本の {@code int[]} は1つの long にまとめて整列し、それ以外は {@link MergeSort} を使います。
 * {@link IntComparator} を受け取る版は、並べ替え前の位置 i と j を渡し、負を返した側を先にします。比較の間は配列を変更せず、同順位は元の順序のままです。
 * <p>{@link IntComparator}・{@link LongComparator} を受け取る {@code sort} は、値を比べる関数で {@link MergeSort} を使って並べ替えます。標準ライブラリで {@code Integer[]} と {@code Comparator} を使う書き方より速く、同順位は元の順序のままです。
 * <p>{@code argsort} は、{@code a[res[0]] <= a[res[1]] <= …} となる添字の配列 res を返します。同じ値は添字の昇順で、a は変更しません。
 * {@code int[]} は値と添字を1つの long にまとめて整列します。{@code long[]} は、値の幅が小さければ同じようにまとめ、大きければ添字を {@link MergeSort} で整列します。
 * {@code permute(a, order)} は、{@code res[i] = a[order[i]]} となる配列を返します。
 * <p>{@code inversionCount} は転倒数（{@code i < j && a[i] > a[j]} を満たす組の個数）を返し、a は変更しません。
 * {@code isSorted} は、広義昇順なら true を返します。
 */
public final class Sorter {
	private static final int CHAR_INSERTION_THRESHOLD = 32;

	private Sorter() {}

	// region < sort >

	public static void sort(final char[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final char[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		if (r - l <= CHAR_INSERTION_THRESHOLD) InsertionSort.sort(a, l, r);
		else CountingSort.sort(a, l, r);
	}

	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		final int n = r - l;
		if (n <= RadixSort.INT_THRESHOLD) {
			Arrays.sort(a, l, r);
			return;
		}
		int mn = a[l], mx = mn;
		for (int i = l + 1; i < r; i++) {
			final int v = a[i];
			if (v < mn) mn = v;
			else if (v > mx) mx = v;
		}
		if ((long) mx - mn < n >> 1) CountingSort.sort(a, l, r, mn, mx);
		else RadixSort.sort(a, l, r);
	}

	public static void sort(final int[] a, final IntComparator c) {
		MergeSort.sort(a, c);
	}

	public static void sort(final int[] a, final int l, final int r, final IntComparator c) {
		MergeSort.sort(a, l, r, c);
	}

	public static void sort(final long[] a) {
		RadixSort.sort(a);
	}

	public static void sort(final long[] a, final int l, final int r) {
		RadixSort.sort(a, l, r);
	}

	public static void sort(final long[] a, final LongComparator c) {
		MergeSort.sort(a, c);
	}

	public static void sort(final long[] a, final int l, final int r, final LongComparator c) {
		MergeSort.sort(a, l, r, c);
	}
	// endregion

	// region < linked sort >

	/** 組 {@code (x[i], y[i])} を辞書順に並べ替えます。上位32ビットに x、下位32ビットに符号ビットを反転した y を詰めた long を整列して、元に戻します。 */
	public static void sortLinked(final int[] x, final int[] y) {
		final int n = x.length;
		final long[] a = new long[n];
		for (int i = 0; i < n; i++) a[i] = (long) x[i] << 32 | (y[i] ^ Integer.MIN_VALUE) & 0xFFFFFFFFL;
		sort(a);
		for (int i = 0; i < n; i++) {
			x[i] = (int) (a[i] >> 32);
			y[i] = (int) a[i] ^ Integer.MIN_VALUE;
		}
	}

	public static void sortLinked(final int[] x, final int[] y, final IntComparator c) {
		sortLinked(new int[][]{x, y}, c);
	}

	public static void sortLinked(final long[] x, final long[] y) {
		MergeSort.sortLinked(new long[][]{x, y});
	}

	public static void sortLinked(final long[] x, final long[] y, final IntComparator c) {
		sortLinked(new long[][]{x, y}, c);
	}

	public static void sortLinked(final int[][] a) {
		if (a.length == 1) sort(a[0]);
		else if (a.length == 2) sortLinked(a[0], a[1]);
		else if (a.length > 2) MergeSort.sortLinked(a);
	}

	public static void sortLinked(final int[][] a, final IntComparator c) {
		if (a.length == 0) return;
		final int[] order = positions(a[0].length, c);
		final int[] tmp = new int[order.length];
		for (final int[] row : a) {
			for (int i = 0; i < order.length; i++) tmp[i] = row[order[i]];
			System.arraycopy(tmp, 0, row, 0, tmp.length);
		}
	}

	public static void sortLinked(final long[][] a) {
		if (a.length == 1) sort(a[0]);
		else if (a.length > 1) MergeSort.sortLinked(a);
	}

	public static void sortLinked(final long[][] a, final IntComparator c) {
		if (a.length == 0) return;
		final int[] order = positions(a[0].length, c);
		final long[] tmp = new long[order.length];
		for (final long[] row : a) {
			for (int i = 0; i < order.length; i++) tmp[i] = row[order[i]];
			System.arraycopy(tmp, 0, row, 0, tmp.length);
		}
	}
	// endregion

	// region < descending sort >

	public static void descendingSort(final char[] a) {
		sort(a);
		ArrayUtils.reverse(a);
	}

	public static void descendingSort(final int[] a) {
		sort(a);
		ArrayUtils.reverse(a);
	}

	public static void descendingSort(final long[] a) {
		sort(a);
		ArrayUtils.reverse(a);
	}
	// endregion

	// region < order >

	public static int[] argsort(final int[] a) {
		final int n = a.length;
		final long[] tmp = new long[n];
		for (int i = 0; i < n; i++) tmp[i] = (long) a[i] << 32 | i;
		sort(tmp);
		final int[] res = new int[n];
		for (int i = 0; i < n; i++) res[i] = (int) tmp[i];
		return res;
	}

	public static int[] argsort(final long[] a) {
		final int n = a.length;
		final int[] res = new int[n];
		if (n == 0) return res;
		long mn = a[0], mx = mn;
		for (int i = 1; i < n; i++) {
			final long v = a[i];
			if (v < mn) mn = v;
			else if (v > mx) mx = v;
		}
		final int bits = 32 - Integer.numberOfLeadingZeros(n);
		final long range = mx - mn;
		if (range >= 0 && (range >> (63 - bits)) == 0) {
			final long[] tmp = new long[n];
			for (int i = 0; i < n; i++) tmp[i] = (a[i] - mn) << bits | i;
			sort(tmp);
			final long mask = (1L << bits) - 1;
			for (int i = 0; i < n; i++) res[i] = (int) (tmp[i] & mask);
		} else {
			for (int i = 0; i < n; i++) res[i] = i;
			MergeSort.sort(res, (i, j) -> Long.compare(a[i], a[j]));
		}
		return res;
	}

	public static int[] permute(final int[] a, final int[] order) {
		final int n = a.length;
		if (n != order.length) throw new RuntimeException();
		final int[] res = new int[a.length];
		for (int i = 0; i < n; i++) {
			res[i] = a[order[i]];
		}
		return res;
	}

	public static long[] permute(final long[] a, final int[] order) {
		final int n = a.length;
		if (n != order.length) throw new RuntimeException();
		final long[] res = new long[a.length];
		for (int i = 0; i < n; i++) {
			res[i] = a[order[i]];
		}
		return res;
	}
	// endregion

	// region < distinct >

	public static int[] sortedDistinct(final int[] a) {
		final int n = a.length;
		final int[] res = a.clone();
		if (n <= 1) return res;
		sort(res);
		int len = 1;
		for (int i = 1; i < n; i++) {
			if (res[i] == res[i - 1]) continue;
			res[len++] = res[i];
		}
		return Arrays.copyOf(res, len);
	}

	public static long[] sortedDistinct(final long[] a) {
		final int n = a.length;
		final long[] res = a.clone();
		if (n <= 1) return res;
		sort(res);
		int len = 1;
		for (int i = 1; i < n; i++) {
			if (res[i] == res[i - 1]) continue;
			res[len++] = res[i];
		}
		return Arrays.copyOf(res, len);
	}
	// endregion

	// region < count >

	public static long inversionCount(final int[] a) {
		return MergeSort.inversionCount(a);
	}

	public static long inversionCount(final long[] a) {
		return MergeSort.inversionCount(a);
	}

	public static int minSwapCount(final int[] a) {
		// TODO: 最小交換回数を求める
		throw new UnsupportedOperationException("TODO");
	}

	public static int minSwapCount(final long[] a) {
		// TODO: 最小交換回数を求める
		throw new UnsupportedOperationException("TODO");
	}
	// endregion

	// region < predicates >

	public static boolean isSorted(final char[] a) {
		for (int i = 1; i < a.length; i++) if (a[i - 1] > a[i]) return false;
		return true;
	}

	public static boolean isSorted(final int[] a) {
		for (int i = 1; i < a.length; i++) if (a[i - 1] > a[i]) return false;
		return true;
	}

	public static boolean isSorted(final long[] a) {
		for (int i = 1; i < a.length; i++) if (a[i - 1] > a[i]) return false;
		return true;
	}

	public static boolean isSorted(final IntArray a) {
		for (int i = 1; i < a.size(); i++) if (a.get(i - 1) > a.get(i)) return false;
		return true;
	}

	public static boolean isSorted(final LongArray a) {
		for (int i = 1; i < a.size(); i++) if (a.get(i - 1) > a.get(i)) return false;
		return true;
	}
	// endregion

	// region < helpers >

	/** 位置 0 〜 n-1 を、比較関数 c の順に並べて返します。 */
	private static int[] positions(final int n, final IntComparator c) {
		final int[] order = new int[n];
		for (int i = 1; i < n; i++) order[i] = i;
		MergeSort.sort(order, c);
		return order;
	}
	// endregion
}
