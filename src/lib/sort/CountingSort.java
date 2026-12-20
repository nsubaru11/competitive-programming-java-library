package lib.sort;

import java.util.*;

import static java.util.Arrays.*;

/** 計数ソート。値域が小さい整数配列を O(N + K) で並べ替えます。値の幅（最大値 - 最小値）に比例するメモリを使います。 */
public final class CountingSort {
	private CountingSort() {}

	public static void sort(final char[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final char[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		if (l == r) return;
		char mn = a[l], mx = a[l];
		for (int i = l + 1; i < r; i++) {
			final char v = a[i];
			if (v < mn) mn = v;
			else if (v > mx) mx = v;
		}
		sort(a, l, r, mn, mx);
	}

	public static void sort(final int[] a) {
		sort(a, 0, a.length);
	}

	public static void sort(final int[] a, final int l, final int r) {
		Objects.checkFromToIndex(l, r, a.length);
		if (l == r) return;
		int mn = a[l], mx = a[l];
		for (int i = l + 1; i < r; i++) {
			final int v = a[i];
			if (v < mn) mn = v;
			else if (v > mx) mx = v;
		}
		sort(a, l, r, mn, mx);
	}

	/** 区間の値がすべて {@code [mn, mx]} にあると分かっている場合の本体です。 */
	static void sort(final char[] a, final int l, final int r, final char mn, final char mx) {
		final int[] cnts = new int[mx - mn + 1];
		for (int i = l; i < r; i++) cnts[a[i] - mn]++;
		for (int i = l, v = 0; i < r; v++) {
			final int c = cnts[v];
			if (c != 0) fill(a, i, i += c, (char) (v + mn));
		}
	}

	/** 区間の値がすべて {@code [mn, mx]} にあると分かっている場合の本体です。 */
	static void sort(final int[] a, final int l, final int r, final int mn, final int mx) {
		final int[] cnts = new int[mx - mn + 1];
		for (int i = l; i < r; i++) cnts[a[i] - mn]++;
		for (int i = l, v = 0; i < r; v++) {
			final int c = cnts[v];
			if (c != 0) fill(a, i, i += c, v + mn);
		}
	}
}
