package unit.sort;

import java.util.*;

import lib.util.function.*;

/**
 * 連動ソートのテスト用に、素朴な参照実装と入力の生成を提供する。
 *
 * @param n        各配列の長さ
 * @param l        整列する区間の左端（含む）
 * @param r        整列する区間の右端（含まない）
 * @param input    整列前の配列（a[k][i] の位置 i）
 * @param expected 参照実装で {@code [l, r)} を辞書順に整列した配列
 */
record LinkedSortSupport(int n, int l, int r, long[][] input, long[][] expected) {
	private static final long[] INT_EXTREMES = {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE};
	private static final long[] LONG_EXTREMES = {Long.MIN_VALUE, -1, 0, 1, Long.MAX_VALUE};

	/**
	 * 乱数から入力を作る。値は、同じ組が多く出る小さな範囲、int の端の値、int 全体、long の端の値のいずれか。
	 *
	 * @param rows    配列の本数
	 * @param maxN    配列の長さの上限
	 * @param intOnly true なら値を int の範囲に収める
	 * @param whole   true なら区間を配列全体にする
	 */
	static LinkedSortSupport of(final Random random, final int rows, final int maxN, final boolean intOnly, final boolean whole) {
		final int n = 1 + random.nextInt(maxN);
		final int l = whole ? 0 : random.nextInt(n + 1);
		final int r = whole ? n : l + random.nextInt(n - l + 1);
		final int kind = random.nextInt(intOnly ? 3 : 4);
		final long[][] input = new long[rows][n];
		for (final long[] row : input) {
			for (int i = 0; i < n; i++) {
				row[i] = switch (kind) {
					case 0 -> random.nextInt(7) - 3;
					case 1 -> INT_EXTREMES[random.nextInt(INT_EXTREMES.length)];
					case 2 -> random.nextInt();
					default -> LONG_EXTREMES[random.nextInt(LONG_EXTREMES.length)];
				};
			}
		}
		return new LinkedSortSupport(n, l, r, input, reference(input, l, r, lexicographic(input)));
	}

	/** 位置 i と j の組を、a[0]、a[1]、… の順に比べる比較関数。 */
	static IntComparator lexicographic(final long[][] a) {
		return (i, j) -> {
			for (final long[] row : a) {
				final int c = Long.compare(row[i], row[j]);
				if (c != 0) return c;
			}
			return 0;
		};
	}

	private static long[][] reference(final long[][] a, final int l, final int r, final IntComparator cmp) {
		final Integer[] order = new Integer[r - l];
		for (int k = 0; k < order.length; k++) order[k] = l + k;
		Arrays.sort(order, cmp::compare);
		final long[][] result = new long[a.length][];
		for (int p = 0; p < a.length; p++) {
			result[p] = a[p].clone();
			for (int k = 0; k < order.length; k++) result[p][l + k] = a[p][order[k]];
		}
		return result;
	}

	private static int[] toInts(final long[] a) {
		return Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
	}

	/** 比較関数 cmp（input と同じ値を持つ配列の位置を比べる）で、全体を安定に整列した配列を返す。 */
	long[][] expectedBy(final IntComparator cmp) {
		return reference(input, 0, n, cmp);
	}

	int[][] expectedIntsBy(final IntComparator cmp) {
		return Arrays.stream(expectedBy(cmp)).map(LinkedSortSupport::toInts).toArray(int[][]::new);
	}

	int rows() {
		return input.length;
	}

	long[][] longs() {
		return Arrays.stream(input).map(long[]::clone).toArray(long[][]::new);
	}

	int[][] ints() {
		return Arrays.stream(input).map(LinkedSortSupport::toInts).toArray(int[][]::new);
	}

	int[][] expectedInts() {
		return Arrays.stream(expected).map(LinkedSortSupport::toInts).toArray(int[][]::new);
	}

	String message() {
		return "rows=" + rows() + " n=" + n + " [" + l + ", " + r + ")";
	}
}
