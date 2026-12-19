package lib.util;

import lib.math.*;

/**
 * 重複を除いた辞書順の順列を扱います。
 * 2次元配列では列 {@code idx} の値だけを比べ、行ごと移動します。
 *
 * <p>{@code index} は配列を変えずに0始まりの順位を返します。途中の計算も含めて {@code long} に収まることが前提です。
 * <p>{@code next}・{@code prev} はそれぞれ次・前の順列に並べ替えて {@code true} を返します。
 * 該当する順列がなければ配列を変えずに {@code false} を返します。
 */
public final class Permutation {
	private Permutation() {}

	public static long index(final int[] a) {
		return index(a, 0, a.length);
	}

	public static long index(final int[] a, final int l, final int r) {
		long permutations = 1;
		for (int i = l; i < r; i++) {
			int cnt = 1;
			for (int j = l; j < i; j++) if (a[j] == a[i]) cnt++;
			permutations = mulDiv(permutations, i - l + 1, cnt);
		}
		long index = 0;
		for (int i = l; i < r; i++) {
			int smaller = 0, same = 0;
			for (int j = i; j < r; j++) {
				if (a[j] < a[i]) smaller++;
				else if (a[j] == a[i]) same++;
			}
			final int rem = r - i;
			index += mulDiv(permutations, smaller, rem);
			permutations = mulDiv(permutations, same, rem);
		}
		return index;
	}

	public static long index(final long[] a) {
		return index(a, 0, a.length);
	}

	public static long index(final long[] a, final int l, final int r) {
		long permutations = 1;
		for (int i = l; i < r; i++) {
			int cnt = 1;
			for (int j = l; j < i; j++) if (a[j] == a[i]) cnt++;
			permutations = mulDiv(permutations, i - l + 1, cnt);
		}
		long index = 0;
		for (int i = l; i < r; i++) {
			int smaller = 0, same = 0;
			for (int j = i; j < r; j++) {
				if (a[j] < a[i]) smaller++;
				else if (a[j] == a[i]) same++;
			}
			final int rem = r - i;
			index += mulDiv(permutations, smaller, rem);
			permutations = mulDiv(permutations, same, rem);
		}
		return index;
	}

	public static long index(final char[] a) {
		return index(a, 0, a.length);
	}

	public static long index(final char[] a, final int l, final int r) {
		long permutations = 1;
		for (int i = l; i < r; i++) {
			int cnt = 1;
			for (int j = l; j < i; j++) if (a[j] == a[i]) cnt++;
			permutations = mulDiv(permutations, i - l + 1, cnt);
		}
		long index = 0;
		for (int i = l; i < r; i++) {
			int smaller = 0, same = 0;
			for (int j = i; j < r; j++) {
				if (a[j] < a[i]) smaller++;
				else if (a[j] == a[i]) same++;
			}
			final int rem = r - i;
			index += mulDiv(permutations, smaller, rem);
			permutations = mulDiv(permutations, same, rem);
		}
		return index;
	}

	public static boolean next(final int[] a) {
		final int len = a.length;
		for (int i = len - 2; i >= 0; --i) {
			if (a[i] < a[i + 1]) {
				for (int j = len - 1; i < j; --j) {
					if (a[i] < a[j]) {
						ArrayUtils.swap(a, i, j);
						ArrayUtils.reverse(a, i + 1, len);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean next(final int[] a, final int l, final int r) {
		for (int i = r - 2; i >= l; --i) {
			if (a[i] < a[i + 1]) {
				for (int j = r - 1; i < j; --j) {
					if (a[i] < a[j]) {
						ArrayUtils.swap(a, i, j);
						ArrayUtils.reverse(a, i + 1, r);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean prev(final int[] a) {
		final int len = a.length;
		for (int i = len - 2; i >= 0; --i) {
			if (a[i] > a[i + 1]) {
				for (int j = len - 1; i < j; --j) {
					if (a[i] > a[j]) {
						ArrayUtils.swap(a, i, j);
						ArrayUtils.reverse(a, i + 1, len);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean prev(final int[] a, final int l, final int r) {
		for (int i = r - 2; i >= l; --i) {
			if (a[i] > a[i + 1]) {
				for (int j = r - 1; i < j; --j) {
					if (a[i] > a[j]) {
						ArrayUtils.swap(a, i, j);
						ArrayUtils.reverse(a, i + 1, r);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean next(final long[] a) {
		final int len = a.length;
		for (int i = len - 2; i >= 0; --i) {
			if (a[i] < a[i + 1]) {
				for (int j = len - 1; i < j; --j) {
					if (a[i] < a[j]) {
						ArrayUtils.swap(a, i, j);
						ArrayUtils.reverse(a, i + 1, len);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean next(final long[] a, final int l, final int r) {
		for (int i = r - 2; i >= l; --i) {
			if (a[i] < a[i + 1]) {
				for (int j = r - 1; i < j; --j) {
					if (a[i] < a[j]) {
						ArrayUtils.swap(a, i, j);
						ArrayUtils.reverse(a, i + 1, r);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean prev(final long[] a) {
		final int len = a.length;
		for (int i = len - 2; i >= 0; --i) {
			if (a[i] > a[i + 1]) {
				for (int j = len - 1; i < j; --j) {
					if (a[i] > a[j]) {
						ArrayUtils.swap(a, i, j);
						ArrayUtils.reverse(a, i + 1, len);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean prev(final long[] a, final int l, final int r) {
		for (int i = r - 2; i >= l; --i) {
			if (a[i] > a[i + 1]) {
				for (int j = r - 1; i < j; --j) {
					if (a[i] > a[j]) {
						ArrayUtils.swap(a, i, j);
						ArrayUtils.reverse(a, i + 1, r);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean next(final char[] a) {
		final int len = a.length;
		for (int i = len - 2; i >= 0; --i) {
			if (a[i] < a[i + 1]) {
				for (int j = len - 1; i < j; --j) {
					if (a[i] < a[j]) {
						ArrayUtils.swap(a, i, j);
						ArrayUtils.reverse(a, i + 1, len);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean next(final char[] a, final int l, final int r) {
		for (int i = r - 2; i >= l; --i) {
			if (a[i] < a[i + 1]) {
				for (int j = r - 1; i < j; --j) {
					if (a[i] < a[j]) {
						ArrayUtils.swap(a, i, j);
						ArrayUtils.reverse(a, i + 1, r);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean prev(final char[] a) {
		final int len = a.length;
		for (int i = len - 2; i >= 0; --i) {
			if (a[i] > a[i + 1]) {
				for (int j = len - 1; i < j; --j) {
					if (a[i] > a[j]) {
						ArrayUtils.swap(a, i, j);
						ArrayUtils.reverse(a, i + 1, len);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean prev(final char[] a, final int l, final int r) {
		for (int i = r - 2; i >= l; --i) {
			if (a[i] > a[i + 1]) {
				for (int j = r - 1; i < j; --j) {
					if (a[i] > a[j]) {
						ArrayUtils.swap(a, i, j);
						ArrayUtils.reverse(a, i + 1, r);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static long index(final int[][] a, final int idx) {
		return index(a, idx, 0, a.length);
	}

	public static long index(final int[][] a, final int idx, final int l, final int r) {
		final int[] key = new int[r - l];
		for (int i = l; i < r; i++) key[i - l] = a[i][idx];
		return index(key);
	}

	public static long index(final long[][] a, final int idx) {
		return index(a, idx, 0, a.length);
	}

	public static long index(final long[][] a, final int idx, final int l, final int r) {
		final long[] key = new long[r - l];
		for (int i = l; i < r; i++) key[i - l] = a[i][idx];
		return index(key);
	}

	public static long index(final char[][] a, final int idx) {
		return index(a, idx, 0, a.length);
	}

	public static long index(final char[][] a, final int idx, final int l, final int r) {
		final char[] key = new char[r - l];
		for (int i = l; i < r; i++) key[i - l] = a[i][idx];
		return index(key);
	}

	public static boolean next(final int[][] a, final int idx) {
		final int len = a.length;
		for (int i = len - 2; i >= 0; --i) {
			if (a[i][idx] < a[i + 1][idx]) {
				for (int j = len - 1; i < j; --j) {
					if (a[i][idx] < a[j][idx]) {
						ArrayUtils.swapRow(a, i, j);
						ArrayUtils.reverse(a, i + 1, len);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean next(final int[][] a, final int idx, final int l, final int r) {
		for (int i = r - 2; i >= l; --i) {
			if (a[i][idx] < a[i + 1][idx]) {
				for (int j = r - 1; i < j; --j) {
					if (a[i][idx] < a[j][idx]) {
						ArrayUtils.swapRow(a, i, j);
						ArrayUtils.reverse(a, i + 1, r);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean prev(final int[][] a, final int idx) {
		final int len = a.length;
		for (int i = len - 2; i >= 0; --i) {
			if (a[i][idx] > a[i + 1][idx]) {
				for (int j = len - 1; i < j; --j) {
					if (a[i][idx] > a[j][idx]) {
						ArrayUtils.swapRow(a, i, j);
						ArrayUtils.reverse(a, i + 1, len);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean prev(final int[][] a, final int idx, final int l, final int r) {
		for (int i = r - 2; i >= l; --i) {
			if (a[i][idx] > a[i + 1][idx]) {
				for (int j = r - 1; i < j; --j) {
					if (a[i][idx] > a[j][idx]) {
						ArrayUtils.swapRow(a, i, j);
						ArrayUtils.reverse(a, i + 1, r);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean next(final long[][] a, final int idx) {
		final int len = a.length;
		for (int i = len - 2; i >= 0; --i) {
			if (a[i][idx] < a[i + 1][idx]) {
				for (int j = len - 1; i < j; --j) {
					if (a[i][idx] < a[j][idx]) {
						ArrayUtils.swapRow(a, i, j);
						ArrayUtils.reverse(a, i + 1, len);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean next(final long[][] a, final int idx, final int l, final int r) {
		for (int i = r - 2; i >= l; --i) {
			if (a[i][idx] < a[i + 1][idx]) {
				for (int j = r - 1; i < j; --j) {
					if (a[i][idx] < a[j][idx]) {
						ArrayUtils.swapRow(a, i, j);
						ArrayUtils.reverse(a, i + 1, r);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean prev(final long[][] a, final int idx) {
		final int len = a.length;
		for (int i = len - 2; i >= 0; --i) {
			if (a[i][idx] > a[i + 1][idx]) {
				for (int j = len - 1; i < j; --j) {
					if (a[i][idx] > a[j][idx]) {
						ArrayUtils.swapRow(a, i, j);
						ArrayUtils.reverse(a, i + 1, len);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean prev(final long[][] a, final int idx, final int l, final int r) {
		for (int i = r - 2; i >= l; --i) {
			if (a[i][idx] > a[i + 1][idx]) {
				for (int j = r - 1; i < j; --j) {
					if (a[i][idx] > a[j][idx]) {
						ArrayUtils.swapRow(a, i, j);
						ArrayUtils.reverse(a, i + 1, r);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean next(final char[][] a, final int idx) {
		final int len = a.length;
		for (int i = len - 2; i >= 0; --i) {
			if (a[i][idx] < a[i + 1][idx]) {
				for (int j = len - 1; i < j; --j) {
					if (a[i][idx] < a[j][idx]) {
						ArrayUtils.swapRow(a, i, j);
						ArrayUtils.reverse(a, i + 1, len);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean next(final char[][] a, final int idx, final int l, final int r) {
		for (int i = r - 2; i >= l; --i) {
			if (a[i][idx] < a[i + 1][idx]) {
				for (int j = r - 1; i < j; --j) {
					if (a[i][idx] < a[j][idx]) {
						ArrayUtils.swapRow(a, i, j);
						ArrayUtils.reverse(a, i + 1, r);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean prev(final char[][] a, final int idx) {
		final int len = a.length;
		for (int i = len - 2; i >= 0; --i) {
			if (a[i][idx] > a[i + 1][idx]) {
				for (int j = len - 1; i < j; --j) {
					if (a[i][idx] > a[j][idx]) {
						ArrayUtils.swapRow(a, i, j);
						ArrayUtils.reverse(a, i + 1, len);
						return true;
					}
				}
			}
		}
		return false;
	}

	public static boolean prev(final char[][] a, final int idx, final int l, final int r) {
		for (int i = r - 2; i >= l; --i) {
			if (a[i][idx] > a[i + 1][idx]) {
				for (int j = r - 1; i < j; --j) {
					if (a[i][idx] > a[j][idx]) {
						ArrayUtils.swapRow(a, i, j);
						ArrayUtils.reverse(a, i + 1, r);
						return true;
					}
				}
			}
		}
		return false;
	}

	private static long mulDiv(long a, long b, long d) {
		final long g = MathUtils.gcd(b, d);
		b /= g;
		d /= g;
		return a / d * b;
	}
}
