package example.sort;

import java.util.*;

import lib.sort.*;

public final class SorterExample {

	public static void main(final String[] args) {
		// 配列
		int[] a = {3, 1, 4, 1, 5, 9, 2, 6};

		// 昇順ソート
		int[] c = a.clone();
		Sorter.sort(c);
		System.out.println(Arrays.toString(c));
		System.out.println();

		// 半開区間 [1, 5) の昇順ソート
		int[] d = a.clone();
		Sorter.sort(d, 1, 5);
		System.out.println(Arrays.toString(d));
		System.out.println();

		// 比較関数を渡した並べ替え（絶対値の昇順。同じ絶対値は元の順序のまま）
		int[] e = {3, -1, -3, 2, 1};
		Sorter.sort(e, (u, v) -> Integer.compare(Math.abs(u), Math.abs(v)));
		System.out.println(Arrays.toString(e));
		System.out.println();

		// char 配列の昇順ソート
		char[] t = "sorter".toCharArray();
		Sorter.sort(t);
		System.out.println(t);
		System.out.println();

		// 連動ソート（x の昇順、同じなら y の昇順に、2つの配列を一緒に並べ替える）
		int[] x = {3, 1, 3, 1}, y = {9, 8, 7, 6};
		Sorter.sortLinked(x, y);
		System.out.println(Arrays.toString(x));
		System.out.println(Arrays.toString(y));
		System.out.println();

		// 連動ソート（3本以上。a[k][i] の位置 i を、a[0]、a[1]、… の順に比べ、全配列を一緒に動かす）
		long[][] arrays = {{2, 1, 2, 1}, {9, 8, 7, 6}, {0, 1, 2, 3}};
		Sorter.sortLinked(arrays);
		System.out.println(Arrays.deepToString(arrays));
		System.out.println();

		// 連動ソート（比較関数に並べ替え前の位置 i と j を渡す。p の降順、同じなら q の昇順）
		int[] p = {3, 1, 3, 1}, q = {9, 8, 7, 6};
		Sorter.sortLinked(p, q, (i, j) -> p[i] != p[j] ? Integer.compare(p[j], p[i]) : Integer.compare(q[i], q[j]));
		System.out.println(Arrays.toString(p));
		System.out.println(Arrays.toString(q));
		System.out.println();

		// 昇順になる添字（同じ値は添字の昇順）と、その順に並べた配列
		int[] order = Sorter.argsort(a);
		System.out.println(Arrays.toString(order));
		System.out.println(Arrays.toString(Sorter.permute(a, order)));
		System.out.println();

		// 判定
		System.out.println(Sorter.isSorted(a));
		System.out.println();

		// 転倒数
		System.out.println(Sorter.inversionCount(a));
		System.out.println();
		// 任意の2要素の交換で昇順にする最小回数（要素はすべて異なるものとする）
		int[] distinct = {4, 3, 1, 2};
		System.out.println(Sorter.minSwapCount(distinct));
		System.out.println();

		// 降順ソート
		int[] b = a.clone();
		Sorter.descendingSort(b);
		System.out.println(Arrays.toString(b));

		char[] s = "sorter".toCharArray();
		Sorter.descendingSort(s);
		System.out.println(s);
	}
}
