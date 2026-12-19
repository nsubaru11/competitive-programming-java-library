package lib.search;

import java.util.*;

import lib.ds.arrays.*;

import static java.util.Arrays.*;

/**
 * 昇順配列の二分探索。添字は 0 始まりです。範囲外では IndexOutOfBoundsException を投げます。
 * lowerBound は最初、upperBound は最後の一致位置を返し、不一致ならともに ~(挿入位置) を返します。
 * count(a, l, r) の l と r は値域の端点です（{@code l <= r}）。
 */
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
		return up < 0 ? 0 : up - lowerBound(a, v) + 1;
	}

	public static int count(final int[] a, final int l, final int r) {
		final int i = lowerBound(a, l), j = lowerBound(a, r);
		return (j < 0 ? ~j : j) - (i < 0 ? ~i : i);
	}

	public static int count(final int[] a, final int l, final int r, final int v) {
		final int up = upperBound(a, l, r, v);
		return up < 0 ? 0 : up - lowerBound(a, l, r, v) + 1;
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
		return up < 0 ? 0 : up - lowerBound(a, v) + 1;
	}

	public static int count(final long[] a, final long l, final long r) {
		final int i = lowerBound(a, l), j = lowerBound(a, r);
		return (j < 0 ? ~j : j) - (i < 0 ? ~i : i);
	}

	public static int count(final long[] a, final int l, final int r, final long v) {
		final int up = upperBound(a, l, r, v);
		return up < 0 ? 0 : up - lowerBound(a, l, r, v) + 1;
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
		return up < 0 ? 0 : up - lowerBound(a, v) + 1;
	}

	public static int count(final double[] a, final double l, final double r) {
		final int i = lowerBound(a, l), j = lowerBound(a, r);
		return (j < 0 ? ~j : j) - (i < 0 ? ~i : i);
	}

	public static int count(final double[] a, final int l, final int r, final double v) {
		final int up = upperBound(a, l, r, v);
		return up < 0 ? 0 : up - lowerBound(a, l, r, v) + 1;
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
		return up < 0 ? 0 : up - lowerBound(a, v) + 1;
	}

	public static <T extends Comparable<? super T>> int count(final T[] a, final T l, final T r) {
		final int i = lowerBound(a, l), j = lowerBound(a, r);
		return (j < 0 ? ~j : j) - (i < 0 ? ~i : i);
	}

	public static <T extends Comparable<? super T>> int count(final T[] a, final int l, final int r, final T v) {
		final int up = upperBound(a, l, r, v);
		return up < 0 ? 0 : up - lowerBound(a, l, r, v) + 1;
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
		return up < 0 ? 0 : up - lowerBound(a, v) + 1;
	}

	public static int count(final IntArray a, final int l, final int r) {
		final int i = lowerBound(a, l), j = lowerBound(a, r);
		return (j < 0 ? ~j : j) - (i < 0 ? ~i : i);
	}

	public static int count(final IntArray a, final int l, final int r, final int v) {
		final int up = upperBound(a, l, r, v);
		return up < 0 ? 0 : up - lowerBound(a, l, r, v) + 1;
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
		return up < 0 ? 0 : up - lowerBound(a, v) + 1;
	}

	public static int count(final LongArray a, final long l, final long r) {
		final int i = lowerBound(a, l), j = lowerBound(a, r);
		return (j < 0 ? ~j : j) - (i < 0 ? ~i : i);
	}

	public static int count(final LongArray a, final int l, final int r, final long v) {
		final int up = upperBound(a, l, r, v);
		return up < 0 ? 0 : up - lowerBound(a, l, r, v) + 1;
	}
	// endregion

	// region private binary search methods
	private static int binarySearchLowerBound(final int[] a, int i, int j, final int v) {
		int ans = -1;
		while (i <= j) {
			final int m = (i + j) >>> 1;
			if (a[m] < v) {
				i = m + 1;
			} else {
				if (a[m] == v) ans = m;
				j = m - 1;
			}
		}
		return ans == -1 ? ~i : ans;
	}

	private static int binarySearchUpperBound(final int[] a, int i, int j, final int v) {
		int ans = -1;
		while (i <= j) {
			final int m = (i + j) >>> 1;
			if (a[m] > v) {
				j = m - 1;
			} else {
				if (a[m] == v) ans = m;
				i = m + 1;
			}
		}
		return ans == -1 ? ~i : ans;
	}

	private static int binarySearchLowerBound(final long[] a, int i, int j, final long v) {
		int ans = -1;
		while (i <= j) {
			final int m = (i + j) >>> 1;
			if (a[m] < v) {
				i = m + 1;
			} else {
				if (a[m] == v) ans = m;
				j = m - 1;
			}
		}
		return ans == -1 ? ~i : ans;
	}

	private static int binarySearchUpperBound(final long[] a, int i, int j, final long v) {
		int ans = -1;
		while (i <= j) {
			final int m = (i + j) >>> 1;
			if (a[m] > v) {
				j = m - 1;
			} else {
				if (a[m] == v) ans = m;
				i = m + 1;
			}
		}
		return ans == -1 ? ~i : ans;
	}

	private static int binarySearchLowerBound(final double[] a, int i, int j, final double v) {
		int ans = -1;
		while (i <= j) {
			final int m = (i + j) >>> 1;
			if (a[m] < v) {
				i = m + 1;
			} else {
				if (a[m] == v) ans = m;
				j = m - 1;
			}
		}
		return ans == -1 ? ~i : ans;
	}

	private static int binarySearchUpperBound(final double[] a, int i, int j, final double v) {
		int ans = -1;
		while (i <= j) {
			final int m = (i + j) >>> 1;
			if (a[m] > v) {
				j = m - 1;
			} else {
				if (a[m] == v) ans = m;
				i = m + 1;
			}
		}
		return ans == -1 ? ~i : ans;
	}

	private static <T extends Comparable<? super T>> int binarySearchLowerBound(final T[] a, int i, int j, final T v) {
		int ans = -1;
		while (i <= j) {
			final int m = (i + j) >>> 1;
			final int c = a[m].compareTo(v);
			if (c < 0) {
				i = m + 1;
			} else {
				if (c == 0) ans = m;
				j = m - 1;
			}
		}
		return ans == -1 ? ~i : ans;
	}

	private static <T extends Comparable<? super T>> int binarySearchUpperBound(final T[] a, int i, int j, final T v) {
		int ans = -1;
		while (i <= j) {
			final int m = (i + j) >>> 1;
			final int c = a[m].compareTo(v);
			if (c > 0) {
				j = m - 1;
			} else {
				if (c == 0) ans = m;
				i = m + 1;
			}
		}
		return ans == -1 ? ~i : ans;
	}

	private static boolean binarySearchNormal(final IntArray a, int i, int j, final int v) {
		while (i <= j) {
			final int m = (i + j) >>> 1;
			final int x = a.get(m);
			if (x > v) j = m - 1;
			else if (x < v) i = m + 1;
			else return true;
		}
		return false;
	}

	private static int binarySearchLowerBound(final IntArray a, int i, int j, final int v) {
		int ans = -1;
		while (i <= j) {
			final int m = (i + j) >>> 1;
			final int x = a.get(m);
			if (x < v) {
				i = m + 1;
			} else {
				if (x == v) ans = m;
				j = m - 1;
			}
		}
		return ans == -1 ? ~i : ans;
	}

	private static int binarySearchUpperBound(final IntArray a, int i, int j, final int v) {
		int ans = -1;
		while (i <= j) {
			final int m = (i + j) >>> 1;
			final int x = a.get(m);
			if (x > v) {
				j = m - 1;
			} else {
				if (x == v) ans = m;
				i = m + 1;
			}
		}
		return ans == -1 ? ~i : ans;
	}

	private static boolean binarySearchNormal(final LongArray a, int i, int j, final long v) {
		while (i <= j) {
			final int m = (i + j) >>> 1;
			final long x = a.get(m);
			if (x > v) j = m - 1;
			else if (x < v) i = m + 1;
			else return true;
		}
		return false;
	}

	private static int binarySearchLowerBound(final LongArray a, int i, int j, final long v) {
		int ans = -1;
		while (i <= j) {
			final int m = (i + j) >>> 1;
			final long x = a.get(m);
			if (x < v) {
				i = m + 1;
			} else {
				if (x == v) ans = m;
				j = m - 1;
			}
		}
		return ans == -1 ? ~i : ans;
	}

	private static int binarySearchUpperBound(final LongArray a, int i, int j, final long v) {
		int ans = -1;
		while (i <= j) {
			final int m = (i + j) >>> 1;
			final long x = a.get(m);
			if (x > v) {
				j = m - 1;
			} else {
				if (x == v) ans = m;
				i = m + 1;
			}
		}
		return ans == -1 ? ~i : ans;
	}
	// endregion
}
