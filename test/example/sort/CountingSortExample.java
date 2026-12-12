package example.sort;

import java.util.*;

import lib.sort.*;

public final class CountingSortExample {

	public static void main(final String[] args) {
		// 配列
		int[] a = {5, -2, 9, 1, -5, 6, 3};
		System.out.println(Arrays.toString(a));
		System.out.println();

		// 整列
		int[] b = a.clone();
		CountingSort.sort(b);
		System.out.println(Arrays.toString(b));
		System.out.println();

		// 半開区間 [1, 5) の整列
		int[] c = a.clone();
		CountingSort.sort(c, 1, 5);
		System.out.println(Arrays.toString(c));
		System.out.println();

		// char 配列の整列
		char[] s = "counting".toCharArray();
		CountingSort.sort(s);
		System.out.println(s);
	}
}
