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
