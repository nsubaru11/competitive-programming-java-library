package lib.search;

import java.util.*;

import lib.ds.arrays.*;

import static java.util.Arrays.*;

/**
 * 昇順にソートされた配列に対する二分探索。添字は0始まりとし、区間指定版は半開区間 {@code [l, r)} を探索する。
 * lowerBound は最初の一致位置、upperBound は最後の一致位置を返し、一致する要素がなければ {@code ~(挿入位置)} を返す。
 * 区間が {@code [0, 長さ)} に収まらなければ IndexOutOfBoundsException を投げる。
 * contains は値の有無、count は値の出現数を返す。count(a, l, r) の l, r は添字ではなく値であり、l <= r のとき、値が {@code [l, r)} に入る要素数を返す。
 */
@SuppressWarnings("unused")
public final class ArrayBinarySearch {

	private ArrayBinarySearch() {}

	// region int[]
	public static boolean contains(final int[] a, final int v) {
		return binarySearch(a, 0, a.length, v) >= 0;
	}

	public static boolean contains(final int[] a, final int l, final int r, final int v) {
		Objects.checkFromToIndex(l, r, a.length);
		return binarySearch(a, l, r, v) >= 0;
	}

	public static int lowerBound(final int[] a, final int v) {
		return binarySearchLowerBound(a, 0, a.length - 1, v);
	}

	public static int lowerBound(final int[] a, final int l, final int r, final int v) {
		Objects.checkFromToIndex(l, r, a.length);
		return binarySearchLowerBound(a, l, r - 1, v);
	}

	public static int upperBound(final int[] a, final int v) {
		return binarySearchUpperBound(a, 0, a.length - 1, v);
	}

	public static int upperBound(final int[] a, final int l, final int r, final int v) {
		Objects.checkFromToIndex(l, r, a.length);
		return binarySearchUpperBound(a, l, r - 1, v);
	}

	public static int count(final int[] a, final int v) {
		final int up = upperBound(a, v);
		if (up < 0) return 0;
		return up - lowerBound(a, v) + 1;
	}

	public static int count(final int[] a, final int l, final int r) {
		final int i = lowerBound(a, l), j = lowerBound(a, r);
		return (j < 0 ? ~j : j) - (i < 0 ? ~i : i);
	}

	public static int count(final int[] a, final int l, final int r, final int v) {
		final int up = upperBound(a, l, r, v);
		if (up < 0) return 0;
		return up - lowerBound(a, l, r, v) + 1;
	}
	// endregion

	// region long[]
	public static boolean contains(final long[] a, final long v) {
		return binarySearch(a, 0, a.length, v) >= 0;
	}

	public static boolean contains(final long[] a, final int l, final int r, final long v) {
		Objects.checkFromToIndex(l, r, a.length);
		return binarySearch(a, l, r, v) >= 0;
	}

	public static int lowerBound(final long[] a, final long v) {
		return binarySearchLowerBound(a, 0, a.length - 1, v);
	}

	public static int lowerBound(final long[] a, final int l, final int r, final long v) {
		Objects.checkFromToIndex(l, r, a.length);
		return binarySearchLowerBound(a, l, r - 1, v);
	}

	public static int upperBound(final long[] a, final long v) {
		return binarySearchUpperBound(a, 0, a.length - 1, v);
	}

	public static int upperBound(final long[] a, final int l, final int r, final long v) {
		Objects.checkFromToIndex(l, r, a.length);
		return binarySearchUpperBound(a, l, r - 1, v);
	}

	public static int count(final long[] a, final long v) {
		final int up = upperBound(a, v);
		if (up < 0) return 0;
		return up - lowerBound(a, v) + 1;
	}

	public static int count(final long[] a, final long l, final long r) {
		final int i = lowerBound(a, l), j = lowerBound(a, r);
		return (j < 0 ? ~j : j) - (i < 0 ? ~i : i);
	}

	public static int count(final long[] a, final int l, final int r, final long v) {
		final int up = upperBound(a, l, r, v);
		if (up < 0) return 0;
		return up - lowerBound(a, l, r, v) + 1;
	}
	// endregion

	// region double[]
	public static boolean contains(final double[] a, final double v) {
		return binarySearch(a, 0, a.length, v) >= 0;
	}

	public static boolean contains(final double[] a, final int l, final int r, final double v) {
		Objects.checkFromToIndex(l, r, a.length);
		return binarySearch(a, l, r, v) >= 0;
	}

	public static int lowerBound(final double[] a, final double v) {
		return binarySearchLowerBound(a, 0, a.length - 1, v);
	}

	public static int lowerBound(final double[] a, final int l, final int r, final double v) {
		Objects.checkFromToIndex(l, r, a.length);
		return binarySearchLowerBound(a, l, r - 1, v);
	}

	public static int upperBound(final double[] a, final double v) {
		return binarySearchUpperBound(a, 0, a.length - 1, v);
	}

	public static int upperBound(final double[] a, final int l, final int r, final double v) {
		Objects.checkFromToIndex(l, r, a.length);
		return binarySearchUpperBound(a, l, r - 1, v);
	}

	public static int count(final double[] a, final double v) {
		final int up = upperBound(a, v);
		if (up < 0) return 0;
		return up - lowerBound(a, v) + 1;
	}

	public static int count(final double[] a, final double l, final double r) {
		final int i = lowerBound(a, l), j = lowerBound(a, r);
		return (j < 0 ? ~j : j) - (i < 0 ? ~i : i);
	}

	public static int count(final double[] a, final int l, final int r, final double v) {
		final int up = upperBound(a, l, r, v);
		if (up < 0) return 0;
		return up - lowerBound(a, l, r, v) + 1;
	}
	// endregion

	// region T[]
	public static <T extends Comparable<? super T>> boolean contains(final T[] a, final T v) {
		return binarySearch(a, 0, a.length, v) >= 0;
	}

	public static <T extends Comparable<? super T>> boolean contains(final T[] a, final int l, final int r, final T v) {
		Objects.checkFromToIndex(l, r, a.length);
		return binarySearch(a, l, r, v) >= 0;
	}

	public static <T extends Comparable<? super T>> int lowerBound(final T[] a, final T v) {
		return binarySearchLowerBound(a, 0, a.length - 1, v);
	}

	public static <T extends Comparable<? super T>> int lowerBound(final T[] a, final int l, final int r, final T v) {
		Objects.checkFromToIndex(l, r, a.length);
		return binarySearchLowerBound(a, l, r - 1, v);
	}

	public static <T extends Comparable<? super T>> int upperBound(final T[] a, final T v) {
		return binarySearchUpperBound(a, 0, a.length - 1, v);
	}

	public static <T extends Comparable<? super T>> int upperBound(final T[] a, final int l, final int r, final T v) {
		Objects.checkFromToIndex(l, r, a.length);
		return binarySearchUpperBound(a, l, r - 1, v);
	}

	public static <T extends Comparable<? super T>> int count(final T[] a, final T v) {
		final int up = upperBound(a, v);
		if (up < 0) return 0;
		return up - lowerBound(a, v) + 1;
	}

	public static <T extends Comparable<? super T>> int count(final T[] a, final T l, final T r) {
		final int i = lowerBound(a, l), j = lowerBound(a, r);
		return (j < 0 ? ~j : j) - (i < 0 ? ~i : i);
	}

	public static <T extends Comparable<? super T>> int count(final T[] a, final int l, final int r, final T v) {
		final int up = upperBound(a, l, r, v);
		if (up < 0) return 0;
		return up - lowerBound(a, l, r, v) + 1;
	}
	// endregion

	// region IntArray
	public static boolean contains(final IntArray a, final int v) {
		return binarySearchNormal(a, 0, a.size() - 1, v);
	}

	public static boolean contains(final IntArray a, final int l, final int r, final int v) {
		Objects.checkFromToIndex(l, r, a.size());
		return binarySearchNormal(a, l, r - 1, v);
	}

	public static int lowerBound(final IntArray a, final int v) {
		return binarySearchLowerBound(a, 0, a.size() - 1, v);
	}

	public static int lowerBound(final IntArray a, final int l, final int r, final int v) {
		Objects.checkFromToIndex(l, r, a.size());
		return binarySearchLowerBound(a, l, r - 1, v);
	}

	public static int upperBound(final IntArray a, final int v) {
		return binarySearchUpperBound(a, 0, a.size() - 1, v);
	}

	public static int upperBound(final IntArray a, final int l, final int r, final int v) {
		Objects.checkFromToIndex(l, r, a.size());
		return binarySearchUpperBound(a, l, r - 1, v);
	}

	public static int count(final IntArray a, final int v) {
		final int up = upperBound(a, v);
		if (up < 0) return 0;
		return up - lowerBound(a, v) + 1;
	}

	public static int count(final IntArray a, final int l, final int r) {
		final int i = lowerBound(a, l), j = lowerBound(a, r);
		return (j < 0 ? ~j : j) - (i < 0 ? ~i : i);
	}

	public static int count(final IntArray a, final int l, final int r, final int v) {
		final int up = upperBound(a, l, r, v);
		if (up < 0) return 0;
		return up - lowerBound(a, l, r, v) + 1;
	}
	// endregion

	// region LongArray
	public static boolean contains(final LongArray a, final long v) {
		return binarySearchNormal(a, 0, a.size() - 1, v);
	}

	public static boolean contains(final LongArray a, final int l, final int r, final long v) {
		Objects.checkFromToIndex(l, r, a.size());
		return binarySearchNormal(a, l, r - 1, v);
	}

	public static int lowerBound(final LongArray a, final long v) {
		return binarySearchLowerBound(a, 0, a.size() - 1, v);
	}

	public static int lowerBound(final LongArray a, final int l, final int r, final long v) {
		Objects.checkFromToIndex(l, r, a.size());
		return binarySearchLowerBound(a, l, r - 1, v);
	}

	public static int upperBound(final LongArray a, final long v) {
		return binarySearchUpperBound(a, 0, a.size() - 1, v);
	}

	public static int upperBound(final LongArray a, final int l, final int r, final long v) {
		Objects.checkFromToIndex(l, r, a.size());
		return binarySearchUpperBound(a, l, r - 1, v);
	}

	public static int count(final LongArray a, final long v) {
		final int up = upperBound(a, v);
		if (up < 0) return 0;
		return up - lowerBound(a, v) + 1;
	}

	public static int count(final LongArray a, final long l, final long r) {
		final int i = lowerBound(a, l), j = lowerBound(a, r);
		return (j < 0 ? ~j : j) - (i < 0 ? ~i : i);
	}

	public static int count(final LongArray a, final int l, final int r, final long v) {
		final int up = upperBound(a, l, r, v);
		if (up < 0) return 0;
		return up - lowerBound(a, l, r, v) + 1;
	}
	// endregion

	// region private binary search methods
	private static int binarySearchLowerBound(final int[] a, int l, int r, final int v) {
		int ans = -1;
		while (l <= r) {
			final int m = (l + r) >>> 1;
			if (a[m] < v) {
				l = m + 1;
			} else {
				if (a[m] == v) ans = m;
				r = m - 1;
			}
		}
		return ans == -1 ? ~l : ans;
	}

	private static int binarySearchUpperBound(final int[] a, int l, int r, final int v) {
		int ans = -1;
		while (l <= r) {
			final int m = (l + r) >>> 1;
			if (a[m] > v) {
				r = m - 1;
			} else {
				if (a[m] == v) ans = m;
				l = m + 1;
			}
		}
		return ans == -1 ? ~l : ans;
	}

	private static int binarySearchLowerBound(final long[] a, int l, int r, final long v) {
		int ans = -1;
		while (l <= r) {
			final int m = (l + r) >>> 1;
			if (a[m] < v) {
				l = m + 1;
			} else {
				if (a[m] == v) ans = m;
				r = m - 1;
			}
		}
		return ans == -1 ? ~l : ans;
	}

	private static int binarySearchUpperBound(final long[] a, int l, int r, final long v) {
		int ans = -1;
		while (l <= r) {
			final int m = (l + r) >>> 1;
			if (a[m] > v) {
				r = m - 1;
			} else {
				if (a[m] == v) ans = m;
				l = m + 1;
			}
		}
		return ans == -1 ? ~l : ans;
	}

	private static int binarySearchLowerBound(final double[] a, int l, int r, final double v) {
		int ans = -1;
		while (l <= r) {
			final int m = (l + r) >>> 1;
			if (a[m] < v) {
				l = m + 1;
			} else {
				if (a[m] == v) ans = m;
				r = m - 1;
			}
		}
		return ans == -1 ? ~l : ans;
	}

	private static int binarySearchUpperBound(final double[] a, int l, int r, final double v) {
		int ans = -1;
		while (l <= r) {
			final int m = (l + r) >>> 1;
			if (a[m] > v) {
				r = m - 1;
			} else {
				if (a[m] == v) ans = m;
				l = m + 1;
			}
		}
		return ans == -1 ? ~l : ans;
	}

	private static <T extends Comparable<? super T>> int binarySearchLowerBound(final T[] a, int l, int r, final T v) {
		int ans = -1;
		while (l <= r) {
			final int m = (l + r) >>> 1;
			final int c = a[m].compareTo(v);
			if (c < 0) {
				l = m + 1;
			} else {
				if (c == 0) ans = m;
				r = m - 1;
			}
		}
		return ans == -1 ? ~l : ans;
	}

	private static <T extends Comparable<? super T>> int binarySearchUpperBound(final T[] a, int l, int r, final T v) {
		int ans = -1;
		while (l <= r) {
			final int m = (l + r) >>> 1;
			final int c = a[m].compareTo(v);
			if (c > 0) {
				r = m - 1;
			} else {
				if (c == 0) ans = m;
				l = m + 1;
			}
		}
		return ans == -1 ? ~l : ans;
	}

	private static boolean binarySearchNormal(final IntArray a, int l, int r, final int v) {
		while (l <= r) {
			final int m = (l + r) >>> 1;
			final int x = a.get(m);
			if (x > v) r = m - 1;
			else if (x < v) l = m + 1;
			else return true;
		}
		return false;
	}

	private static int binarySearchLowerBound(final IntArray a, int l, int r, final int v) {
		int ans = -1;
		while (l <= r) {
			final int m = (l + r) >>> 1;
			final int x = a.get(m);
			if (x < v) {
				l = m + 1;
			} else {
				if (x == v) ans = m;
				r = m - 1;
			}
		}
		return ans == -1 ? ~l : ans;
	}

	private static int binarySearchUpperBound(final IntArray a, int l, int r, final int v) {
		int ans = -1;
		while (l <= r) {
			final int m = (l + r) >>> 1;
			final int x = a.get(m);
			if (x > v) {
				r = m - 1;
			} else {
				if (x == v) ans = m;
				l = m + 1;
			}
		}
		return ans == -1 ? ~l : ans;
	}

	private static boolean binarySearchNormal(final LongArray a, int l, int r, final long v) {
		while (l <= r) {
			final int m = (l + r) >>> 1;
			final long x = a.get(m);
			if (x > v) r = m - 1;
			else if (x < v) l = m + 1;
			else return true;
		}
		return false;
	}

	private static int binarySearchLowerBound(final LongArray a, int l, int r, final long v) {
		int ans = -1;
		while (l <= r) {
			final int m = (l + r) >>> 1;
			final long x = a.get(m);
			if (x < v) {
				l = m + 1;
			} else {
				if (x == v) ans = m;
				r = m - 1;
			}
		}
		return ans == -1 ? ~l : ans;
	}

	private static int binarySearchUpperBound(final LongArray a, int l, int r, final long v) {
		int ans = -1;
		while (l <= r) {
			final int m = (l + r) >>> 1;
			final long x = a.get(m);
			if (x > v) {
				r = m - 1;
			} else {
				if (x == v) ans = m;
				l = m + 1;
			}
		}
		return ans == -1 ? ~l : ans;
	}
	// endregion
}
