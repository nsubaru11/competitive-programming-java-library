package example.sort;

import java.util.*;

import lib.sort.*;

public final class RadixSortExample {

	public static void main(final String[] args) {
		// 配列
		int[] a = {5, -2, 9, 1, -5, 6, 3};
		System.out.println(Arrays.toString(a));
		System.out.println();

		// 整列
		int[] b = a.clone();
		RadixSort.sort(b);
		System.out.println(Arrays.toString(b));
		System.out.println();

		// 半開区間 [1, 5) の整列
		int[] c = a.clone();
		RadixSort.sort(c, 1, 5);
		System.out.println(Arrays.toString(c));
		System.out.println();

		// long[] の整列
		long[] d = {5L, -2L, 1_000_000_000_000L, 0L};
		RadixSort.sort(d);
		System.out.println(Arrays.toString(d));
	}
}
