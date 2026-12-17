package unit.sort;

import java.util.*;

/**
 * 連動ソートのテスト用に、素朴な参照実装と入力の生成を提供する。
 *
 * @param n        列の数
 * @param l        整列する区間の左端（含む）
 * @param r        整列する区間の右端（含まない）
 * @param input    整列前の行列（a[k][i] の列 i）
 * @param expected 参照実装で {@code [l, r)} を整列した行列
 */
record LinkedSortSupport(int n, int l, int r, long[][] input, long[][] expected) {
	private static final long[] INT_EXTREMES = {Integer.MIN_VALUE, -1, 0, 1, Integer.MAX_VALUE};
	private static final long[] LONG_EXTREMES = {Long.MIN_VALUE, -1, 0, 1, Long.MAX_VALUE};

	/**
	 * 乱数から入力を作る。値は、同じ列が多く出る小さな範囲、int の端の値、int 全体、long の端の値のいずれか。
	 *
	 * @param rows    行数
	 * @param maxN    列の数の上限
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
		return new LinkedSortSupport(n, l, r, input, reference(input, l, r));
	}

	private static long[][] reference(final long[][] a, final int l, final int r) {
		final Integer[] order = new Integer[r - l];
		for (int k = 0; k < order.length; k++) order[k] = l + k;
		Arrays.sort(order, (i, j) -> {
			for (final long[] row : a) {
				final int c = Long.compare(row[i], row[j]);
				if (c != 0) return c;
			}
			return 0;
		});
		final long[][] result = new long[a.length][];
		for (int p = 0; p < a.length; p++) {
			result[p] = a[p].clone();
			for (int k = 0; k < order.length; k++) result[p][l + k] = a[p][order[k]];
		}
		return result;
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

	private static int[] toInts(final long[] a) {
		return Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
	}
}
