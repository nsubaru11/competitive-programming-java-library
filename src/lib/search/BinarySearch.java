package lib.search;

/**
 * 整数区間の二分探索。compare(i) の符号は目標との大小に応じて負・0・正の順に並ぶものとします。
 * lowerBound は最初、upperBound は最後の一致位置を返します。不一致なら ~(挿入位置) を返し、l が負の場合は一致位置と区別できないことがあります。
 */
public final class BinarySearch {

	private BinarySearch() {}

	// region contains
	public static boolean contains(final long l, final long r, final CompareFunction comparator) {
		return binarySearchNormal(l, r - 1, comparator);
	}
	// endregion

	// region lowerBound
	public static int lowerBound(final int l, final int r, final CompareFunction comparator) {
		return (int) binarySearchLowerBound(l, r - 1, comparator);
	}

	public static long lowerBound(final long l, final long r, final CompareFunction comparator) {
		return binarySearchLowerBound(l, r - 1, comparator);
	}
	// endregion

	// region upperBound
	public static int upperBound(final int l, final int r, final CompareFunction comparator) {
		return (int) binarySearchUpperBound(l, r - 1, comparator);
	}

	public static long upperBound(final long l, final long r, final CompareFunction comparator) {
		return binarySearchUpperBound(l, r - 1, comparator);
	}
	// endregion

	// region count
	public static int count(final int l, final int r, final CompareFunction comparator) {
		final int up = upperBound(l, r, comparator);
		return up < l || up >= r || comparator.compare(up) != 0 ? 0 : up - lowerBound(l, r, comparator) + 1;
	}

	public static long count(final long l, final long r, final CompareFunction comparator) {
		final long up = upperBound(l, r, comparator);
		return up < l || up >= r || comparator.compare(up) != 0 ? 0 : up - lowerBound(l, r, comparator) + 1;
	}
	// endregion

	// region binarySearch
	private static boolean binarySearchNormal(long i, long j, final CompareFunction comparator) {
		while (i <= j) {
			final long m = (i & j) + ((i ^ j) >> 1);
			final int c = comparator.compare(m);
			if (c > 0) j = m - 1;
			else if (c < 0) i = m + 1;
			else return true;
		}
		return false;
	}

	private static long binarySearchLowerBound(long i, long j, final CompareFunction comparator) {
		boolean found = false;
		long ans = i - 1;
		while (i <= j) {
			final long m = (i & j) + ((i ^ j) >> 1);
			final int c = comparator.compare(m);
			if (c < 0) {
				i = m + 1;
			} else {
				if (c == 0) {
					ans = m;
					found = true;
				}
				j = m - 1;
			}
		}
		return found ? ans : ~i;
	}

	private static long binarySearchUpperBound(long i, long j, final CompareFunction comparator) {
		boolean found = false;
		long ans = i - 1;
		while (i <= j) {
			final long m = (i & j) + ((i ^ j) >> 1);
			final int c = comparator.compare(m);
			if (c > 0) {
				j = m - 1;
			} else {
				if (c == 0) {
					ans = m;
					found = true;
				}
				i = m + 1;
			}
		}
		return found ? ans : ~i;
	}
	// endregion

	@FunctionalInterface
	public interface CompareFunction {
		int compare(long i);
	}
}
