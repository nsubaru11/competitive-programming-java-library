package lib.sort;

import java.util.*;

import lib.ds.arrays.*;
import lib.util.*;

/**
 * 整列と、整列に関する操作をまとめて提供します。
 *
 * <p>argsort・permute・sortedDistinct・minSwapCount は未実装で、呼び出すと UnsupportedOperationException を投げます。
 */
@SuppressWarnings("unused")
public final class Sorter {
	private static final int CHAR_INSERTION_THRESHOLD = 32;

	private Sorter() {}

	// region < sort >

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final char[] a) {
		sort(a, 0, a.length);
	}

	/**
	 * 半開区間 {@code [l, r)} を昇順に並べ替えます。要素数が32以下のときは {@link InsertionSort}、
	 * それ以外は {@link CountingSort} を使います。
	 */
	public static void sort(final char[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		if (r - l <= CHAR_INSERTION_THRESHOLD) {
			InsertionSort.sort(a, l, r);
			return;
		}
		int i = l + 1;
		while (i < r && a[i - 1] <= a[i]) i++;
		if (i == r) return;
		char min = a[l], max = a[i - 1];
		for (; i < r; i++) {
			final char v = a[i];
			if (v < min) min = v;
			else if (v > max) max = v;
		}
		CountingSort.sort(a, l, r, min, max);
	}

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	/**
	 * 半開区間 {@code [l, r)} を昇順に並べ替えます。値の幅が要素数の半分より小さいときは {@link CountingSort}、
	 * それ以外は {@link RadixSort} を使います。
	 */
	public static void sort(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		final int n = r - l;
		if (n <= RadixSort.INT_THRESHOLD) {
			Arrays.sort(a, l, r);
			return;
		}
		int i = l + 1;
		while (i < r && a[i - 1] <= a[i]) i++;
		if (i == r) return;
		int min = a[l], max = a[i - 1];
		for (; i < r; i++) {
			final int v = a[i];
			if (v < min) min = v;
			else if (v > max) max = v;
		}
		if ((long) max - min < n >> 1) CountingSort.sort(a, l, r, min, max);
		else RadixSort.sort(a, l, r);
	}

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final long[] a) {
		RadixSort.sort(a);
	}

	/**
	 * 半開区間 {@code [l, r)} を昇順に並べ替えます。
	 */
	public static void sort(final long[] a, final int l, final int r) {
		RadixSort.sort(a, l, r);
	}
	// endregion

	// region < linked sort >

	/**
	 * 列 {@code (x[i], y[i])} を辞書順の昇順に並べ替えます。x と y の長さは等しいものとします。
	 * 上位32ビットに x、下位32ビットに符号ビットを反転した y を詰めた long を整列して、元に戻します。
	 */
	public static void sort(final int[] x, final int[] y) {
		final int n = x.length;
		final long[] a = new long[n];
		for (int i = 0; i < n; i++) a[i] = (long) x[i] << 32 | (y[i] ^ Integer.MIN_VALUE) & 0xFFFFFFFFL;
		sort(a);
		for (int i = 0; i < n; i++) {
			x[i] = (int) (a[i] >> 32);
			y[i] = (int) a[i] ^ Integer.MIN_VALUE;
		}
	}

	/**
	 * 列 {@code (x[i], y[i])} を辞書順の昇順に並べ替えます。x と y の長さは等しいものとします。
	 * 1つの long にまとめられないので、{@link MergeSort} で整列します。
	 */
	public static void sort(final long[] x, final long[] y) {
		MergeSort.sort(new long[][]{x, y});
	}

	/**
	 * {@code a[k][i]} の列 i を、0行目、1行目の順に比べる辞書順の昇順に並べ替えます。各行の長さは等しいものとします。
	 * 1行なら通常の整列、2行なら {@link #sort(int[], int[])}、3行以上は {@link MergeSort} で整列します。
	 */
	public static void sort(final int[][] a) {
		if (a.length == 2) sort(a[0], a[1]);
		else if (a.length > 2) MergeSort.sort(a);
		else if (a.length == 1) sort(a[0]);
	}

	/**
	 * {@code a[k][i]} の列 i を、0行目、1行目の順に比べる辞書順の昇順に並べ替えます。各行の長さは等しいものとします。
	 * 1行なら通常の整列、2行以上は {@link MergeSort} で整列します。
	 */
	public static void sort(final long[][] a) {
		if (a.length == 1) sort(a[0]);
		else if (a.length > 1) MergeSort.sort(a);
	}
	// endregion

	// region < descending sort >

	/**
	 * char[] を降順に並べ替えます。
	 */
	public static void descendingSort(final char[] a) {
		sort(a);
		ArrayUtils.reverse(a);
	}

	/**
	 * int[] を降順に並べ替えます。
	 */
	public static void descendingSort(final int[] a) {
		sort(a);
		ArrayUtils.reverse(a);
	}

	/**
	 * long[] を降順に並べ替えます。
	 */
	public static void descendingSort(final long[] a) {
		sort(a);
		ArrayUtils.reverse(a);
	}
	// endregion

	// region < order >

	/**
	 * 値が昇順になるように並べた添字を返します。同じ値は添字の昇順にします。a は変更しません。
	 */
	public static int[] argsort(final int[] a) {
		// TODO: 上位32bitに値、下位32bitに添字を詰めた long を基数ソートする
		throw new UnsupportedOperationException("TODO");
	}

	/**
	 * 値が昇順になるように並べた添字を返します。同じ値は添字の昇順にします。a は変更しません。
	 */
	public static int[] argsort(final long[] a) {
		// TODO: 値と添字を一緒に運ぶ安定な基数ソートを実装する
		throw new UnsupportedOperationException("TODO");
	}

	/**
	 * {@code result[i] = a[order[i]]} となる配列を返します。a は変更しません。
	 */
	public static int[] permute(final int[] a, final int[] order) {
		// TODO: order の順に a の要素を集める
		throw new UnsupportedOperationException("TODO");
	}

	/**
	 * {@code result[i] = a[order[i]]} となる配列を返します。a は変更しません。
	 */
	public static long[] permute(final long[] a, final int[] order) {
		// TODO: order の順に a の要素を集める
		throw new UnsupportedOperationException("TODO");
	}
	// endregion

	// region < distinct >

	/**
	 * 異なる値を昇順に並べた配列を返します。a は変更しません。
	 */
	public static int[] sortedDistinct(final int[] a) {
		// TODO: コピーを整列し、直前と異なる値だけを詰める
		throw new UnsupportedOperationException("TODO");
	}

	/**
	 * 異なる値を昇順に並べた配列を返します。a は変更しません。
	 */
	public static long[] sortedDistinct(final long[] a) {
		// TODO: コピーを整列し、直前と異なる値だけを詰める
		throw new UnsupportedOperationException("TODO");
	}
	// endregion

	// region < count >

	/**
	 * {@code i < j && a[i] > a[j]} を満たす組の個数（転倒数、隣接要素の交換で昇順にする最小回数）を返します。a は変更しません。
	 */
	public static long inversionCount(final int[] a) {
		return MergeSort.inversionCount(a);
	}

	/**
	 * {@code i < j && a[i] > a[j]} を満たす組の個数（転倒数、隣接要素の交換で昇順にする最小回数）を返します。a は変更しません。
	 */
	public static long inversionCount(final long[] a) {
		return MergeSort.inversionCount(a);
	}

	/**
	 * 任意の2要素の交換で昇順にする最小回数を返します。値はすべて異なるものとします。a は変更しません。
	 */
	public static int minSwapCount(final int[] a) {
		// TODO: argsort で得た置換を巡回に分解し、要素数から巡回の個数を引く
		throw new UnsupportedOperationException("TODO");
	}

	/**
	 * 任意の2要素の交換で昇順にする最小回数を返します。値はすべて異なるものとします。a は変更しません。
	 */
	public static int minSwapCount(final long[] a) {
		// TODO: argsort で得た置換を巡回に分解し、要素数から巡回の個数を引く
		throw new UnsupportedOperationException("TODO");
	}
	// endregion

	// region < predicates >

	/**
	 * 配列が広義昇順ならtrueを返します。
	 */
	public static boolean isSorted(final char[] a) {
		for (int i = 1; i < a.length; i++) if (a[i - 1] > a[i]) return false;
		return true;
	}

	/**
	 * 配列が広義昇順ならtrueを返します。
	 */
	public static boolean isSorted(final int[] a) {
		for (int i = 1; i < a.length; i++) if (a[i - 1] > a[i]) return false;
		return true;
	}

	/**
	 * 配列が広義昇順ならtrueを返します。
	 */
	public static boolean isSorted(final long[] a) {
		for (int i = 1; i < a.length; i++) if (a[i - 1] > a[i]) return false;
		return true;
	}

	/**
	 * 配列が広義昇順ならtrueを返します。
	 */
	public static boolean isSorted(final IntArray a) {
		for (int i = 1; i < a.size(); i++) if (a.get(i - 1) > a.get(i)) return false;
		return true;
	}

	/**
	 * 配列が広義昇順ならtrueを返します。
	 */
	public static boolean isSorted(final LongArray a) {
		for (int i = 1; i < a.size(); i++) if (a.get(i - 1) > a.get(i)) return false;
		return true;
	}
	// endregion
}
