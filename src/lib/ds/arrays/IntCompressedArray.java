package lib.ds.arrays;

import java.util.*;

import lib.ds.*;
import lib.search.*;
import lib.sort.*;

import static java.util.Arrays.*;

/**
 * 入力をコピーして座標圧縮します。
 * get・走査・toArray は int の順位を返します。既定は 0 始まりの DENSE、oneBased が true なら 1 始まりです。
 * rankOfValue・valueOfRank には実在する値・順位を指定します。restore は元の配列、sorted は重複込みの昇順列、ranks はその順位列を返します。
 */
public final class IntCompressedArray implements IntArray {
	public final int size, uniqueSize;
	private final int[] compressed, sorted, ranks;

	public IntCompressedArray(final int[] a) {
		this(a, RankType.DENSE, false);
	}

	public IntCompressedArray(final int[] a, final RankType rankType) {
		this(a, rankType, false);
	}

	public IntCompressedArray(final int[] a, final RankType rankType, final boolean oneBased) {
		size = a.length;
		compressed = new int[size];
		sorted = a.clone();
		Sorter.sort(sorted);
		ranks = new int[size];
		if (size == 0) {
			uniqueSize = 0;
			return;
		}
		int r = oneBased ? 1 : 0, u = 1;
		switch (rankType) {
			case DENSE -> {
				ranks[0] = r;
				for (int i = 1; i < size; i++) {
					if (sorted[i] != sorted[i - 1]) {
						r++;
						u++;
					}
					ranks[i] = r;
				}
			}
			case COMPETITION -> {
				ranks[0] = r;
				for (int i = 1; i < size; i++) {
					if (sorted[i] != sorted[i - 1]) {
						ranks[i] = i + r;
						u++;
					} else {
						ranks[i] = ranks[i - 1];
					}
				}
			}
			case MODIFIED_COMPETITION -> {
				ranks[size - 1] = size - 1 + r;
				for (int i = size - 2; i >= 0; i--) {
					if (sorted[i] != sorted[i + 1]) {
						ranks[i] = i + r;
						u++;
					} else {
						ranks[i] = ranks[i + 1];
					}
				}
			}
		}
		uniqueSize = u;
		for (int i = 0; i < size; i++) compressed[i] = ranks[binarySearch(sorted, a[i])];
	}

	public IntCompressedArray(final IntCollection a) {
		this(a.toArray(), RankType.DENSE, false);
	}

	public IntCompressedArray(final IntCollection a, final RankType rankType) {
		this(a.toArray(), rankType, false);
	}

	public IntCompressedArray(final IntCollection a, final RankType rankType, final boolean oneBased) {
		this(a.toArray(), rankType, oneBased);
	}

	public IntCompressedArray(final IntCompressedArray other) {
		size = other.size;
		uniqueSize = other.uniqueSize;
		compressed = other.compressed.clone();
		sorted = other.sorted.clone();
		ranks = other.ranks.clone();
	}

	public int size() {
		return size;
	}

	public int get(final int i) {
		return compressed[i];
	}

	public int rankOfValue(final int v) {
		return ranks[binarySearch(sorted, v)];
	}

	public int valueOfRank(final int rank) {
		return sorted[binarySearch(ranks, rank)];
	}

	public boolean containsValue(final int v) {
		return binarySearch(sorted, v) >= 0;
	}

	public int count(final int v) {
		return ArrayBinarySearch.count(sorted, v);
	}

	public int[] restore() {
		final int[] res = new int[size];
		for (int i = 0; i < size; i++) res[i] = sorted[binarySearch(ranks, compressed[i])];
		return res;
	}

	public int[] toArray() {
		return compressed.clone();
	}

	public int[] sorted() {
		return sorted.clone();
	}

	public int[] ranks() {
		return ranks.clone();
	}

	public PrimitiveIterator.OfInt iterator() {
		return new PrimitiveIterator.OfInt() {
			private int i = 0;

			public boolean hasNext() {
				return i < size;
			}

			public int nextInt() {
				if (!hasNext()) throw new NoSuchElementException();
				return compressed[i++];
			}
		};
	}

	public Spliterator.OfInt spliterator() {
		return Arrays.spliterator(compressed);
	}

	public String toString() {
		if (isEmpty()) return "";
		final StringBuilder sb = new StringBuilder(11 * size - 1);
		sb.append(compressed[0]);
		for (int i = 1; i < size; i++) sb.append(' ').append(compressed[i]);
		return sb.toString();
	}
}
