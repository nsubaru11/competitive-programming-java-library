package lib.ds.sparsetable;

import java.util.function.*;

import lib.math.*;

/** 結合則と冪等性を満たす演算の Sparse Table。入力をコピーして O(n log n) で構築し、空でない区間を O(1) で集計します。 */
public final class IntSparseTable {
	private final int[][] table;
	private final int[] logTable;
	private final IntBinaryOperator operator;

	public IntSparseTable(final int[] data, final IntBinaryOperator operator) {
		final int n = data.length, k = MathUtils.floorLog2(n);
		table = new int[k + 1][];
		logTable = new int[n + 1];
		table[0] = data.clone();
		this.operator = operator;
		for (int i = 2; i <= n; i++) logTable[i] = logTable[i >> 1] + 1;
		for (int ki = 1; ki <= k; ki++) {
			final int width = 1 << ki, half = width >> 1;
			table[ki] = new int[n - width + 1];
			for (int i = 0; i + width <= n; i++) {
				table[ki][i] = operator.applyAsInt(table[ki - 1][i], table[ki - 1][i + half]);
			}
		}
	}

	public int query(final int l, final int r) {
		final int k = logTable[r - l];
		return operator.applyAsInt(table[k][l], table[k][r - (1 << k)]);
	}
}
