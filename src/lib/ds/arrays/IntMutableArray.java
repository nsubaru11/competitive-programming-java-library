package lib.ds.arrays;

import java.util.*;
import java.util.function.*;

/**
 * 0 始まりの配列更新。set は旧値、他の点更新は新値、全体の更新は自身を返します。
 * affine は旧値 × m + d、apply は f(旧値, x) に更新します。
 */
public interface IntMutableArray extends IntArray {

	int set(int i, int v);

	default int add(final int i, final int d) {
		return affine(i, 1, d);
	}

	default int multiply(final int i, final int m) {
		return affine(i, m, 0);
	}

	default int affine(final int i, final int m, final int d) {
		final int v = get(i) * m + d;
		set(i, v);
		return v;
	}

	default int apply(final int i, final int x, final IntBinaryOperator f) {
		final int v = f.applyAsInt(get(i), x);
		set(i, v);
		return v;
	}

	default IntMutableArray fill(final int v) {
		for (int i = 0, n = size(); i < n; i++) set(i, v);
		return this;
	}

	default IntMutableArray setAll(final IntUnaryOperator init) {
		for (int i = 0, n = size(); i < n; i++) set(i, init.applyAsInt(i));
		return this;
	}

	default IntMutableArray swap(final int i, final int j) {
		set(i, set(j, get(i)));
		return this;
	}

	default IntMutableArray reverse() {
		return reverse(0, size());
	}

	default IntMutableArray reverse(int l, int r) {
		Objects.checkFromToIndex(l, r, size());
		while (l < --r) swap(l++, r);
		return this;
	}
}
