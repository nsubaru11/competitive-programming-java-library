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

		// char 配列の昇順ソート
		char[] t = "sorter".toCharArray();
		Sorter.sort(t);
		System.out.println(t);
		System.out.println();

		// 連動ソート（x の昇順、同じなら y の昇順に、2つの配列を一緒に並べ替える）
		int[] x = {3, 1, 3, 1}, y = {9, 8, 7, 6};
		Sorter.sort(x, y);
		System.out.println(Arrays.toString(x));
		System.out.println(Arrays.toString(y));
		System.out.println();

		// 連動ソート（行を連動させる。a[k][i] の列 i を、0行目、1行目の順に比べる）
		long[][] rows = {{2, 1, 2, 1}, {9, 8, 7, 6}, {0, 1, 2, 3}};
		Sorter.sort(rows);
		System.out.println(Arrays.deepToString(rows));
		System.out.println();

		// 判定
		System.out.println(Sorter.isSorted(a));
		System.out.println();

		// 転倒数
		System.out.println(Sorter.inversionCount(a));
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
