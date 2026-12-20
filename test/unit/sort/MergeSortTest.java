package unit.sort;

import java.util.*;
import java.util.function.*;

import org.junit.jupiter.api.*;

import lib.sort.*;
import lib.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

final class MergeSortTest extends SortContract {

	Map<String, Consumer<int[]>> sorters() {
		return Map.ofEntries(
				Map.entry("sort(int[])", (Consumer<int[]>) MergeSort::sort),
				Map.entry("sort(int[], l, r)", (Consumer<int[]>) a -> MergeSort.sort(a, 0, a.length)),
				Map.entry("sort(int[], c)", (Consumer<int[]>) a -> MergeSort.sort(a, IntComparator.naturalOrder())),
				Map.entry("sort(int[], l, r, c)", (Consumer<int[]>) a -> MergeSort.sort(a, 0, a.length, IntComparator.naturalOrder())),
				Map.entry("sort(long[], c)", (Consumer<int[]>) a -> {
					final long[] b = Arrays.stream(a).asLongStream().toArray();
					MergeSort.sort(b, LongComparator.naturalOrder());
					for (int i = 0; i < a.length; i++) a[i] = (int) b[i];
				}),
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
	 * 比較関数の結果が同じ要素が元の順序のままであることと、範囲の外を変えないことを検査する。
	 */
	@RepeatedTest(100)
	void comparatorSortIsStableAndKeepsOutside(final RepetitionInfo info) {
		final Random random = new Random(5000 + info.getCurrentRepetition());
		final int n = random.nextInt(1, 300), l = random.nextInt(n + 1), r = l + random.nextInt(n - l + 1);
		final int[] a = random.ints(n, -50, 50).toArray();
		final IntComparator byLowBits = (x, y) -> Integer.compare(x & 3, y & 3);

		final Integer[] boxed = Arrays.stream(a, l, r).boxed().toArray(Integer[]::new);
		Arrays.sort(boxed, byLowBits::compare);
		final int[] expected = a.clone();
		for (int i = l; i < r; i++) expected[i] = boxed[i - l];
		final int[] actual = a.clone();
		MergeSort.sort(actual, l, r, byLowBits);
		assertArrayEquals(expected, actual, "n=" + n + " [" + l + ", " + r + ")");

		final LongComparator longByLowBits = (x, y) -> Integer.compare((int) x & 3, (int) y & 3);
		final long[] la = Arrays.stream(a).asLongStream().toArray();
		MergeSort.sort(la, l, r, longByLowBits);
		assertArrayEquals(Arrays.stream(expected).asLongStream().toArray(), la, "long n=" + n + " [" + l + ", " + r + ")");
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

	@RepeatedTest(100)
	void countsMatchNaive(final RepetitionInfo info) {
		final Random random = new Random(3000 + info.getCurrentRepetition());
		final int n = random.nextInt(300), l = random.nextInt(n + 1), r = l + random.nextInt(n - l + 1);
		final long[] a = random.longs(n, -20, 20).toArray();
		final int[] ia = Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
		final String at = Arrays.toString(a) + " [" + l + ", " + r + ")";

		long expected = 0;
		for (int i = l; i < r; i++) for (int j = i + 1; j < r; j++) if (a[i] > a[j]) expected++;
		final long[] sorted = a.clone();
		Arrays.sort(sorted, l, r);
		final int[] isorted = Arrays.stream(sorted).mapToInt(Math::toIntExact).toArray();

		final long[] b = a.clone();
		assertEquals(expected, MergeSort.inversionCount(b, l, r), at);
		assertArrayEquals(a, b, at);
		assertEquals(expected, MergeSort.sortAndCount(b, l, r), at);
		assertArrayEquals(sorted, b, at);

		final int[] ib = ia.clone();
		assertEquals(expected, MergeSort.inversionCount(ib, l, r), at);
		assertArrayEquals(ia, ib, at);
		assertEquals(expected, MergeSort.sortAndCount(ib, l, r), at);
		assertArrayEquals(isorted, ib, at);

		long all = 0;
		for (int i = 0; i < n; i++) for (int j = i + 1; j < n; j++) if (a[i] > a[j]) all++;
		assertEquals(all, MergeSort.inversionCount(a), at);
		assertEquals(all, MergeSort.inversionCount(ia), at);
		assertEquals(all, MergeSort.sortAndCount(a.clone()), at);
		assertEquals(all, MergeSort.sortAndCount(ia.clone()), at);
	}

	@Test
	void wholeArrayCounts() {
		final int[] a = {2, 5, 8, 1, 3, 9};
		assertEquals(5, MergeSort.inversionCount(a));
		assertEquals(5, MergeSort.sortAndCount(a));
		assertArrayEquals(new int[]{1, 2, 3, 5, 8, 9}, a);

		final long[] b = {2, 5, 8, 1, 3, 9};
		assertEquals(5, MergeSort.inversionCount(b));
		assertEquals(5, MergeSort.sortAndCount(b));
		assertArrayEquals(new long[]{1, 2, 3, 5, 8, 9}, b);
	}

	@RepeatedTest(200)
	void linkedIntRowsMatchReference(final RepetitionInfo info) {
		final Random random = new Random(info.getCurrentRepetition());
		final LinkedSortSupport c = LinkedSortSupport.of(random, 1 + random.nextInt(5), 600, true, false);
		final int[][] a = c.ints();
		MergeSort.sortLinked(a, c.l(), c.r());
		assertArrayEquals(c.expectedInts(), a, c.message());
	}

	@RepeatedTest(200)
	void linkedLongRowsMatchReference(final RepetitionInfo info) {
		final Random random = new Random(1000 + info.getCurrentRepetition());
		final LinkedSortSupport c = LinkedSortSupport.of(random, 1 + random.nextInt(5), 600, false, false);
		final long[][] a = c.longs();
		MergeSort.sortLinked(a, c.l(), c.r());
		assertArrayEquals(c.expected(), a, c.message());
	}

	@Test
	void linkedSortComparesArraysInOrder() {
		final int[][] a = {{2, 1, 2, 1, 2}, {9, 8, 7, 6, 5}, {0, 0, 0, 0, 0}};
		MergeSort.sortLinked(a);
		assertArrayEquals(new int[][]{{1, 1, 2, 2, 2}, {6, 8, 5, 7, 9}, {0, 0, 0, 0, 0}}, a);

		final long[][] b = {{1, 1, 1}, {3, 1, 2}};
		MergeSort.sortLinked(b, 1, 3);
		assertArrayEquals(new long[][]{{1, 1, 1}, {3, 1, 2}}, b);
	}
}
