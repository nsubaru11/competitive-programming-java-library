package example.sort;

import java.util.*;

import lib.sort.*;

public final class QuickSortExample {

	public static void main(final String[] args) {
		// 配列
		int[] a = {5, 2, 9, 1, 5, 6, 3};
		System.out.println(Arrays.toString(a));
		System.out.println();

		// 整列
		int[] b = a.clone();
		QuickSort.sort(b);
		System.out.println(Arrays.toString(b));
		System.out.println();

		// 半開区間 [2, 6) だけ整列
		b = a.clone();
		QuickSort.sort(b, 2, 6);
		System.out.println(Arrays.toString(b));
	}
}
