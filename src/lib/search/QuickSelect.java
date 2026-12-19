package lib.search;

import java.util.*;
import java.util.random.*;

public final class QuickSelect {

	private static final RandomGenerator rng = RandomGenerator.getDefault();

	public static int select(int[] a, int k) {
		int len = a.length;
		int[] copy = Arrays.copyOf(a, len);
		int i = 0, j = len - 1;
		while (i < j) {
			int pivotIdx = i + rng.nextInt(j - i + 1);
			int v = copy[pivotIdx];
			int lt = i, gt = j;
			int p = i;
			while (p <= gt) {
				if (copy[p] < v) swap(copy, lt++, p++);
				else if (copy[p] > v) swap(copy, p, gt--);
				else p++;
			}
			if (k < lt) j = lt - 1;
			else if (k > gt) i = gt + 1;
			else return v;
		}
		return copy[k];
	}

	private static void swap(int[] a, int i, int j) {
		int tmp = a[i];
		a[i] = a[j];
		a[j] = tmp;
	}
}
