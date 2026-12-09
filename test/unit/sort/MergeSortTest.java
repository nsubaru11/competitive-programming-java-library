package unit.sort;

import java.util.*;
import java.util.function.*;

import org.junit.jupiter.api.*;

import lib.sort.*;

import static org.junit.jupiter.api.Assertions.*;

final class MergeSortTest extends SortContract {

	Map<String, Consumer<int[]>> sorters() {
		return Map.ofEntries(
				Map.entry("sort(int[])", (Consumer<int[]>) MergeSort::sort),
				Map.entry("sort(int[], l, r)", (Consumer<int[]>) a -> MergeSort.sort(a, 0, a.length)),
				Map.entry("sort(long[])", (Consumer<int[]>) a -> {
					final long[] b = Arrays.stream(a).asLongStream().toArray();
					MergeSort.sort(b);
					for (int i = 0; i < a.length; i++) a[i] = (int) b[i];
				})
		);
	}

	@Test
	void sortsOnlyTheRange() {
		final int[] a = {3, 1, 2, 0};
		MergeSort.sort(a, 0, 3);
		assertArrayEquals(new int[]{1, 2, 3, 0}, a);

		final long[] b = {9, 3, 1, 2, 0};
		MergeSort.sort(b, 1, 4);
		assertArrayEquals(new long[]{9, 1, 2, 3, 0}, b);
	}

	/**
	 * 挿入ソートのブロック（16個）をまたぐ長さと、範囲の端が16の倍数でない場合を検査する。
	 */
	@RepeatedTest(100)
	void sortsLargeRanges(final RepetitionInfo info) {
		final Random random = new Random(info.getCurrentRepetition());
		final int n = random.nextInt(1, 300), l = random.nextInt(n + 1), r = l + random.nextInt(n - l + 1);
		final long[] a = random.longs(n, -50, random.nextBoolean() ? 50 : 100000).toArray();

		final long[] expected = a.clone();
		Arrays.sort(expected, l, r);
		final long[] actual = a.clone();
		MergeSort.sort(actual, l, r);
		assertArrayEquals(expected, actual, "n=" + n + " [" + l + ", " + r + ")");

		final int[] ia = Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
		final int[] iexpected = ia.clone();
		Arrays.sort(iexpected, l, r);
		MergeSort.sort(ia, l, r);
		assertArrayEquals(iexpected, ia, "n=" + n + " [" + l + ", " + r + ")");
	}
}
