package example.sort;

import java.util.*;

import lib.sort.*;

public final class SelectionSortExample {

	public static void main(final String[] args) {
		// 配列
		int[] a = {5, 2, 9, 1, 5, 6, 3};
		System.out.println(Arrays.toString(a));
		System.out.println();

		// 最小値を選ぶ
		int[] b = a.clone();
		SelectionSort.sort(b);
		System.out.println(Arrays.toString(b));
		System.out.println();

		// 最小値と最大値を選ぶ
		b = a.clone();
		SelectionSort.doubleEndedSort(b);
		System.out.println(Arrays.toString(b));
	}
}
