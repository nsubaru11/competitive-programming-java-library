package example.sort;

import java.util.*;

import lib.sort.*;

public final class InsertionSortExample {

	public static void main(final String[] args) {
		// 配列
		int[] a = {5, 2, 9, 1, 5, 6, 3};
		System.out.println(Arrays.toString(a));
		System.out.println();

		// 整列
		int[] b = a.clone();
		InsertionSort.sort(b);
		System.out.println(Arrays.toString(b));
		System.out.println();

		// 半開区間 [2, 6) だけ整列
		b = a.clone();
		InsertionSort.sort(b, 2, 6);
		System.out.println(Arrays.toString(b));
		System.out.println();

		// 転倒数（配列は変更しない）
		System.out.println(InsertionSort.inversionCount(a));
		System.out.println();

		// 整列しながら転倒数を数える
		b = a.clone();
		System.out.println(InsertionSort.sortAndCount(b));
		System.out.println(Arrays.toString(b));
		System.out.println();

		// char 配列の整列
		char[] s = "insertion".toCharArray();
		InsertionSort.sort(s);
		System.out.println(s);
	}
}
