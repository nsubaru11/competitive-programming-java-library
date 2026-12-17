package unit.sort;

import java.util.*;
import java.util.function.*;

import org.junit.jupiter.api.*;

import lib.sort.*;

import static org.junit.jupiter.api.Assertions.*;

final class InsertionSortTest extends SortContract {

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
	void sortsCharRange(final RepetitionInfo info) {
		final Random random = new Random(5000 + info.getCurrentRepetition());
		final int n = random.nextInt(40), l = random.nextInt(n + 1), r = l + random.nextInt(n - l + 1);
		final char[] a = new char[n];
		for (int i = 0; i < n; i++) a[i] = (char) ('a' + random.nextInt(5));

		final char[] expected = a.clone(), actual = a.clone();
		Arrays.sort(expected, l, r);
		InsertionSort.sort(actual, l, r);
		assertArrayEquals(expected, actual, new String(a) + " [" + l + ", " + r + ")");

		final char[] whole = a.clone();
		Arrays.sort(a);
		InsertionSort.sort(whole);
		assertArrayEquals(a, whole);
	}

	@RepeatedTest(100)
	void countsMatchNaive(final RepetitionInfo info) {
		final Random random = new Random(3000 + info.getCurrentRepetition());
		final int n = random.nextInt(40), l = random.nextInt(n + 1), r = l + random.nextInt(n - l + 1);
		final long[] a = random.longs(n, -20, 20).toArray();
		final int[] ia = Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
		final String at = Arrays.toString(a) + " [" + l + ", " + r + ")";

		long expected = 0;
		for (int i = l; i < r; i++) for (int j = i + 1; j < r; j++) if (a[i] > a[j]) expected++;
		final long[] sorted = a.clone();
		Arrays.sort(sorted, l, r);
		final int[] isorted = Arrays.stream(sorted).mapToInt(Math::toIntExact).toArray();

		final long[] b = a.clone();
		assertEquals(expected, InsertionSort.inversionCount(b, l, r), at);
		assertArrayEquals(a, b, at);
		assertEquals(expected, InsertionSort.sortAndCount(b, l, r), at);
		assertArrayEquals(sorted, b, at);

		final int[] ib = ia.clone();
		assertEquals(expected, InsertionSort.inversionCount(ib, l, r), at);
		assertArrayEquals(ia, ib, at);
		assertEquals(expected, InsertionSort.sortAndCount(ib, l, r), at);
		assertArrayEquals(isorted, ib, at);

		long all = 0;
		for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (a[i] > a[j]) all++;
		assertEquals(all, InsertionSort.inversionCount(a), at);
		assertEquals(all, InsertionSort.inversionCount(ia), at);
		assertEquals(all, InsertionSort.sortAndCount(a.clone()), at);
		assertEquals(all, InsertionSort.sortAndCount(ia.clone()), at);
	}

	@Test
	void wholeArrayCounts() {
		final int[] a = {2, 5, 8, 1, 3, 9};
		assertEquals(5, InsertionSort.inversionCount(a));
		assertEquals(5, InsertionSort.sortAndCount(a));
		assertArrayEquals(new int[]{1, 2, 3, 5, 8, 9}, a);

		final long[] b = {2, 5, 8, 1, 3, 9};
		assertEquals(5, InsertionSort.inversionCount(b));
		assertEquals(5, InsertionSort.sortAndCount(b));
		assertArrayEquals(new long[]{1, 2, 3, 5, 8, 9}, b);
	}

	@RepeatedTest(200)
	void linkedIntRowsMatchReference(final RepetitionInfo info) {
		final Random random = new Random(info.getCurrentRepetition());
		final LinkedSortSupport c = LinkedSortSupport.of(random, 1 + random.nextInt(5), 60, true, false);
		final int[][] a = c.ints();
		InsertionSort.sort(a, c.l(), c.r());
		assertArrayEquals(c.expectedInts(), a, c.message());
	}

	@RepeatedTest(200)
	void linkedLongRowsMatchReference(final RepetitionInfo info) {
		final Random random = new Random(1000 + info.getCurrentRepetition());
		final LinkedSortSupport c = LinkedSortSupport.of(random, 1 + random.nextInt(5), 60, false, false);
		final long[][] a = c.longs();
		InsertionSort.sort(a, c.l(), c.r());
		assertArrayEquals(c.expected(), a, c.message());
	}

	@Test
	void linkedSortComparesRowsInOrder() {
		final int[][] a = {{2, 1, 2, 1, 2}, {9, 8, 7, 6, 5}, {0, 0, 0, 0, 0}};
		InsertionSort.sort(a);
		assertArrayEquals(new int[][]{{1, 1, 2, 2, 2}, {6, 8, 5, 7, 9}, {0, 0, 0, 0, 0}}, a);

		final long[][] b = {{1, 1, 1}, {3, 1, 2}};
		InsertionSort.sort(b, 1, 3);
		assertArrayEquals(new long[][]{{1, 1, 1}, {3, 1, 2}}, b);
	}
}
