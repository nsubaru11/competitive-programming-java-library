package unit.sort;

import java.util.*;
import java.util.function.*;

import org.junit.jupiter.api.*;

import lib.sort.*;

import static org.junit.jupiter.api.Assertions.*;

final class InsertionSortTest extends SortContract {

	private static long naiveInversions(final long[] a) {
		long cnt = 0;
		for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) if (a[i] > a[j]) cnt++;
		return cnt;
	}

	Map<String, Consumer<int[]>> sorters() {
		return Map.ofEntries(
				Map.entry("sort(int[])", (Consumer<int[]>) InsertionSort::sort),
				Map.entry("sort(int[], l, r)", (Consumer<int[]>) a -> InsertionSort.sort(a, 0, a.length)),
				Map.entry("sort(long[])", (Consumer<int[]>) a -> {
					final long[] b = Arrays.stream(a).asLongStream().toArray();
					InsertionSort.sort(b);
					for (int i = 0; i < a.length; i++) a[i] = (int) b[i];
				})
		);
	}

	@RepeatedTest(100)
	void sortsOnlyTheRange(final RepetitionInfo info) {
		final Random random = new Random(info.getCurrentRepetition());
		final int n = random.nextInt(1, 40), l = random.nextInt(n + 1), r = l + random.nextInt(n - l + 1);
		final long[] a = random.longs(n, -20, 20).toArray();

		final long[] expected = a.clone();
		Arrays.sort(expected, l, r);
		final long[] actual = a.clone();
		InsertionSort.sort(actual, l, r);
		assertArrayEquals(expected, actual, Arrays.toString(a) + " [" + l + ", " + r + ")");

		final int[] ia = Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
		final int[] iexpected = ia.clone();
		Arrays.sort(iexpected, l, r);
		InsertionSort.sort(ia, l, r);
		assertArrayEquals(iexpected, ia, Arrays.toString(a) + " [" + l + ", " + r + ")");
	}

	@RepeatedTest(100)
	void inversionCountMatchesNaiveAndSorts(final RepetitionInfo info) {
		final Random random = new Random(info.getCurrentRepetition());
		final long[] a = random.longs(random.nextInt(40), -20, 20).toArray();
		final String at = Arrays.toString(a);
		final long expected = naiveInversions(a);
		final long[] sorted = a.clone();
		Arrays.sort(sorted);

		final long[] l = a.clone();
		assertEquals(expected, InsertionSort.inversionCount(l), at);
		assertArrayEquals(sorted, l, at);

		final int[] i = Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
		assertEquals(expected, InsertionSort.inversionCount(i), at);
		assertArrayEquals(sorted, Arrays.stream(i).asLongStream().toArray(), at);
	}

	@Test
	void inversionCountOfRangeCountsOnlyTheRange() {
		final int[] a = {9, 3, 2, 1, 0};
		assertEquals(3, InsertionSort.inversionCount(a, 1, 4));
		assertArrayEquals(new int[]{9, 1, 2, 3, 0}, a);
	}
}
