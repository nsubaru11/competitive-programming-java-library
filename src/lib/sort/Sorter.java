package lib.sort;

import java.util.*;

import lib.ds.arrays.*;
import lib.util.*;

/**
 * 整列と、整列に関する操作をまとめて提供します。
 *
 * <p>sort・argsort・permute・sortedDistinct・inversionCount・minSwapCount は未実装で、呼び出すと
 * UnsupportedOperationException を投げます。
 */
@SuppressWarnings("unused")
public final class Sorter {
	private Sorter() {}

	// region < sort >

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final int[] a) {
		// TODO: 整列済みなら終了し、小さい配列は Arrays.sort、大きい配列は RadixSort で並べる
		throw new UnsupportedOperationException("TODO");
	}

	/**
	 * 半開区間 {@code [fromIndex, toIndex)} を昇順に並べ替えます。
	 */
	public static void sort(final int[] a, final int fromIndex, final int toIndex) {
		// TODO: sort(int[]) の範囲指定版を実装する
		throw new UnsupportedOperationException("TODO");
	}

	/**
	 * 配列全体を昇順に並べ替えます。
	 */
	public static void sort(final long[] a) {
		// TODO: 整列済みなら終了し、小さい配列は Arrays.sort、大きい配列は RadixSort で並べる
		throw new UnsupportedOperationException("TODO");
	}

	/**
	 * 半開区間 {@code [fromIndex, toIndex)} を昇順に並べ替えます。
	 */
	public static void sort(final long[] a, final int fromIndex, final int toIndex) {
		// TODO: sort(long[]) の範囲指定版を実装する
		throw new UnsupportedOperationException("TODO");
	}
	// endregion

	// region < linked sort >

	/**
	 * 列 {@code (x[i], y[i])} を辞書順の昇順に並べ替えます。x と y の長さは等しいものとします。
	 */
	public static void sort(final int[] x, final int[] y) {
		// TODO: 上位32bitに x、下位32bitに符号ビットを反転した y を詰めた long を基数ソートして戻す
		throw new UnsupportedOperationException("TODO");
	}

	/**
	 * 列 {@code (x[i], y[i])} を辞書順の昇順に並べ替えます。x と y の長さは等しいものとします。
	 */
	public static void sort(final long[] x, final long[] y) {
		// TODO: y、x の順に安定な添字ソートを重ね、両方の配列を並べ替える
		throw new UnsupportedOperationException("TODO");
	}

	/**
	 * {@code a[k][i]} の列 i を、0行目、1行目の順に比べる辞書順の昇順に並べ替えます。各行の長さは等しいものとします。
	 */
	public static void sort(final int[][] a) {
		// TODO: 2行なら sort(x, y) を使い、3行以上は下の行から安定な添字ソートを重ねる
		throw new UnsupportedOperationException("TODO");
	}

	/**
	 * {@code a[k][i]} の列 i を、0行目、1行目の順に比べる辞書順の昇順に並べ替えます。各行の長さは等しいものとします。
	 */
	public static void sort(final long[][] a) {
		// TODO: 下の行から安定な添字ソートを重ねる
		throw new UnsupportedOperationException("TODO");
	}
	// endregion

	// region < descending sort >

	/**
	 * char[] を降順に並べ替えます。
	 */
	public static void descendingSort(final char[] a) {
		Arrays.sort(a);
		ArrayUtils.reverse(a);
	}

	/**
	 * int[] を降順に並べ替えます。
	 */
	public static void descendingSort(final int[] a) {
		Arrays.sort(a);
		ArrayUtils.reverse(a);
	}

	/**
	 * long[] を降順に並べ替えます。
	 */
	public static void descendingSort(final long[] a) {
		Arrays.sort(a);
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
		// TODO: マージソート、または座標圧縮と Fenwick Tree で O(n log n) で数える
		throw new UnsupportedOperationException("TODO");
	}

	/**
	 * {@code i < j && a[i] > a[j]} を満たす組の個数（転倒数、隣接要素の交換で昇順にする最小回数）を返します。a は変更しません。
	 */
	public static long inversionCount(final long[] a) {
		// TODO: マージソート、または座標圧縮と Fenwick Tree で O(n log n) で数える
		throw new UnsupportedOperationException("TODO");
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
