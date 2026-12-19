package lib.util;

import java.util.function.*;

import lib.sort.*;

import static java.lang.Math.*;

/**
 * Mo 法で静的な区間クエリを処理します。クエリ i は0始まりの半開区間 {@code [lr[0][i], lr[1][i])} です。
 * {@code n < 2^20}、クエリ数は {@code 2^20} 以下、指定する {@code blockSize} は正とします。
 * <p>空区間から始め、追加・削除時に要素の添字を、区間が揃うと {@code query} に元のクエリ番号を渡します。
 * 左右で同じ処理を使う場合は {@code add}・{@code remove} だけを指定できます。
 */
public final class MoAlgorithm {
	private static final int IDX_BITS = 20;
	private static final long IDX_MASK = (1L << IDX_BITS) - 1;

	private MoAlgorithm() {}

	public static void run(final int n, final int[][] lr, final IntConsumer addLeft, final IntConsumer addRight, final IntConsumer removeLeft, final IntConsumer removeRight, final IntConsumer query) {
		final int[] left = lr[0], right = lr[1];
		final int q = left.length;
		if (q == 0) return;
		runPacked(n, left, right, defaultBlockSize(n, q), addLeft, addRight, removeLeft, removeRight, query);
	}

	/** 左端のブロック幅を大きくすると、右端の移動が減り左端の移動が増える傾向があります。 */
	public static void run(final int n, final int[][] lr, final int blockSize, final IntConsumer addLeft, final IntConsumer addRight, final IntConsumer removeLeft, final IntConsumer removeRight, final IntConsumer query) {
		final int[] left = lr[0], right = lr[1];
		if (left.length == 0) return;
		runPacked(n, left, right, blockSize, addLeft, addRight, removeLeft, removeRight, query);
	}

	public static void run(final int n, final int[][] lr, final IntConsumer add, final IntConsumer remove, final IntConsumer query) {
		run(n, lr, add, add, remove, remove, query);
	}

	public static void run(final int n, final int[][] lr, final int blockSize, final IntConsumer add, final IntConsumer remove, final IntConsumer query) {
		run(n, lr, blockSize, add, add, remove, remove, query);
	}

	private static int defaultBlockSize(final int n, final int q) {
		return max(1, (int) (n / sqrt(q * 2.0 / 3.0)));
	}

	private static void runPacked(final int n, final int[] left, final int[] right, final int blockSize, final IntConsumer addLeft, final IntConsumer addRight, final IntConsumer removeLeft, final IntConsumer removeRight, final IntConsumer query) {
		final int q = left.length;
		final long[] order = new long[q];
		for (int i = 0; i < q; i++) {
			int lb = left[i] / blockSize, r = right[i];
			if ((lb & 1) == 1) r = n - r;
			order[i] = ((long) lb << (IDX_BITS << 1)) | ((long) r << IDX_BITS) | i;
		}
		Sorter.sort(order);
		int curL = 0, curR = 0;
		for (final long entry : order) {
			final int id = (int) (entry & IDX_MASK);
			final int ql = left[id], qr = right[id];
			while (curL > ql) addLeft.accept(--curL);
			while (curR < qr) addRight.accept(curR++);
			while (curL < ql) removeLeft.accept(curL++);
			while (curR > qr) removeRight.accept(--curR);
			query.accept(id);
		}
	}
}
