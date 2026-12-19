package lib.ds.arrays;

import java.util.*;
import java.util.function.*;

/**
 * 0 始まりの配列更新。set は旧値、他の点更新は新値、全体の更新は自身を返します。
 * affine は旧値 × m + d、apply は f(旧値, x) に更新します。
 */
public interface LongMutableArray extends LongArray {

	long set(int i, long v);

	default long add(final int i, final long d) {
		return affine(i, 1, d);
	}

	default long multiply(final int i, final long m) {
		return affine(i, m, 0);
	}

	default long affine(final int i, final long m, final long d) {
		final long v = get(i) * m + d;
		set(i, v);
		return v;
	}

	default long apply(final int i, final long x, final LongBinaryOperator f) {
		final long v = f.applyAsLong(get(i), x);
		set(i, v);
		return v;
	}

	default LongMutableArray fill(final long v) {
		for (int i = 0, n = size(); i < n; i++) set(i, v);
		return this;
	}

	default LongMutableArray setAll(final IntToLongFunction init) {
		for (int i = 0, n = size(); i < n; i++) set(i, init.applyAsLong(i));
		return this;
	}

	default LongMutableArray swap(final int i, final int j) {
		set(i, set(j, get(i)));
		return this;
	}

	default LongMutableArray reverse() {
		return reverse(0, size());
	}

	default LongMutableArray reverse(int l, int r) {
		Objects.checkFromToIndex(l, r, size());
		while (l < --r) swap(l++, r);
		return this;
	}
}
