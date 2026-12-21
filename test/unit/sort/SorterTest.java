package unit.sort;

import java.util.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import lib.ds.arrays.*;
import lib.sort.*;
import lib.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sorter のメソッド（sort・sortLinked・descendingSort・isSorted・inversionCount・argsort・permute・sortedDistinct・minSwapCount）を愚直解と照合する。
 */
final class SorterTest {

	private static boolean naiveIsSorted(final long[] a) {
		final long[] sorted = a.clone();
		Arrays.sort(sorted);
		return Arrays.equals(sorted, a);
	}

	private static long[] naiveDescending(final long[] a) {
		return Arrays.stream(a).boxed().sorted(Comparator.reverseOrder()).mapToLong(Long::longValue).toArray();
	}

	/**
	 * 長さ0以上の配列。半分は整列済みにして、isSorted が true になる場合も作る。
	 */
	private static long[] randomArray(final Random random) {
		final long[] a = random.longs(random.nextInt(0, 12), 0, 5).toArray();
		if (random.nextBoolean()) Arrays.sort(a);
		return a;
	}

	@Nested
	class Sort {

		// 値の幅は約2000なので、区間が65要素から約4000要素なら基数ソート、それより長ければ int は計数ソートになる。64要素以下は Arrays.sort
		@ParameterizedTest
		@CsvSource({"0, 0, 0", "1, 0, 1", "40, 3, 30", "64, 0, 64", "65, 0, 65", "300, 10, 280", "2000, 0, 2000", "2000, 100, 1900", "9000, 0, 9000", "9000, 100, 8900"})
		void matchesArraysSort(final int n, final int l, final int r) {
			final Random random = new Random(n + l);
			final long[] a = random.longs(n, -1000, 1000).toArray();
			final int[] i = Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
			final long[] whole = a.clone(), range = a.clone();
			Arrays.sort(whole);
			Arrays.sort(range, l, r);
			final int[] wholeInts = Arrays.stream(whole).mapToInt(Math::toIntExact).toArray();
			final int[] rangeInts = Arrays.stream(range).mapToInt(Math::toIntExact).toArray();

			final long[] longWhole = a.clone(), longRange = a.clone();
			Sorter.sort(longWhole);
			Sorter.sort(longRange, l, r);
			assertArrayEquals(whole, longWhole);
			assertArrayEquals(range, longRange);

			final int[] intWhole = i.clone(), intRange = i.clone();
			Sorter.sort(intWhole);
			Sorter.sort(intRange, l, r);
			assertArrayEquals(wholeInts, intWhole);
			assertArrayEquals(rangeInts, intRange);
		}

		// 整列済みの部分が長い入力。前者は最小値と最大値が後半に、後者は前半の両端にある
		@ParameterizedTest
		@CsvSource({"200, 800, 0, 1000", "0, 1000, 200, 800"})
		void handlesLongSortedPrefix(final int headMin, final int headMax, final int tailMin, final int tailMax) {
			final Random random = new Random(headMin + 1);
			final int[] head = random.ints(3000, headMin, headMax).sorted().toArray();
			final int[] a = Arrays.copyOf(head, 4000);
			for (int i = head.length; i < a.length; i++) a[i] = random.nextInt(tailMin, tailMax);
			for (final int l : new int[]{0, 100}) {
				final int[] expected = a.clone(), actual = a.clone();
				Arrays.sort(expected, l, a.length);
				Sorter.sort(actual, l, a.length);
				assertArrayEquals(expected, actual, "l=" + l);
			}
		}
	}

	@Nested
	class SortWithComparator {

		// 下位2ビットだけで比べるので、同順位が多く出る。安定に並べると、元の順序のままになる
		@RepeatedTest(100)
		void intMatchesStableReference(final RepetitionInfo info) {
			final Random random = new Random(8000 + info.getCurrentRepetition());
			final int n = random.nextInt(info.getCurrentRepetition() % 10 == 0 ? 3000 : 60);
			final int l = random.nextInt(n + 1), r = l + random.nextInt(n - l + 1);
			final int[] a = random.ints(n, -100, 100).toArray();
			final IntComparator byLowBits = (x, y) -> Integer.compare(x & 3, y & 3);

			final Integer[] boxed = Arrays.stream(a, l, r).boxed().toArray(Integer[]::new);
			Arrays.sort(boxed, byLowBits::compare);
			final int[] expectedRange = a.clone();
			for (int i = l; i < r; i++) expectedRange[i] = boxed[i - l];
			final int[] range = a.clone();
			Sorter.sort(range, l, r, byLowBits);
			assertArrayEquals(expectedRange, range, "n=" + n + " [" + l + ", " + r + ")");

			final Integer[] boxedAll = Arrays.stream(a).boxed().toArray(Integer[]::new);
			Arrays.sort(boxedAll, byLowBits::compare);
			final int[] whole = a.clone();
			Sorter.sort(whole, byLowBits);
			assertArrayEquals(Arrays.stream(boxedAll).mapToInt(Integer::intValue).toArray(), whole, "n=" + n);
		}

		@RepeatedTest(100)
		void longMatchesStableReference(final RepetitionInfo info) {
			final Random random = new Random(9000 + info.getCurrentRepetition());
			final int n = random.nextInt(info.getCurrentRepetition() % 10 == 0 ? 3000 : 60);
			final int l = random.nextInt(n + 1), r = l + random.nextInt(n - l + 1);
			final long[] a = random.longs(n, Long.MIN_VALUE, Long.MAX_VALUE).map(v -> v >> random.nextInt(64)).toArray();
			final LongComparator byLowBits = (x, y) -> Long.compare(x & 3, y & 3);

			final Long[] boxed = Arrays.stream(a, l, r).boxed().toArray(Long[]::new);
			Arrays.sort(boxed, byLowBits::compare);
			final long[] expectedRange = a.clone();
			for (int i = l; i < r; i++) expectedRange[i] = boxed[i - l];
			final long[] range = a.clone();
			Sorter.sort(range, l, r, byLowBits);
			assertArrayEquals(expectedRange, range, "n=" + n + " [" + l + ", " + r + ")");

			final Long[] boxedAll = Arrays.stream(a).boxed().toArray(Long[]::new);
			Arrays.sort(boxedAll, byLowBits::compare);
			final long[] whole = a.clone();
			Sorter.sort(whole, byLowBits);
			assertArrayEquals(Arrays.stream(boxedAll).mapToLong(Long::longValue).toArray(), whole, "n=" + n);
		}

		@Test
		void descendingWithReverseOrder() {
			final int[] a = {3, 1, 4, 1, 5, 9, 2, 6};
			Sorter.sort(a, IntComparator.reverseOrder());
			assertArrayEquals(new int[]{9, 6, 5, 4, 3, 2, 1, 1}, a);

			final long[] b = {3, 1, 4, 1, 5, 9, 2, 6};
			Sorter.sort(b, LongComparator.reverseOrder());
			assertArrayEquals(new long[]{9, 6, 5, 4, 3, 2, 1, 1}, b);
		}
	}

	@Nested
	class Order {

		// 値が同じなら添字の昇順になる安定な添字順
		private static int[] reference(final long[] a) {
			final Integer[] order = new Integer[a.length];
			for (int i = 0; i < a.length; i++) order[i] = i;
			Arrays.sort(order, (i, j) -> Long.compare(a[i], a[j]));
			return Arrays.stream(order).mapToInt(Integer::intValue).toArray();
		}

		// 任意の2要素の交換だけで整列できる最小の回数を、幅優先で求める
		private static int bruteMinSwap(final int[] a) {
			final int[] target = a.clone();
			Arrays.sort(target);
			final Map<List<Integer>, Integer> dist = new HashMap<>();
			final ArrayDeque<int[]> queue = new ArrayDeque<>();
			dist.put(Arrays.stream(a).boxed().toList(), 0);
			queue.add(a.clone());
			while (!queue.isEmpty()) {
				final int[] cur = queue.poll();
				final int d = dist.get(Arrays.stream(cur).boxed().toList());
				if (Arrays.equals(cur, target)) return d;
				for (int i = 0; i < cur.length; i++) {
					for (int j = i + 1; j < cur.length; j++) {
						final int[] next = cur.clone();
						next[i] = cur[j];
						next[j] = cur[i];
						if (dist.putIfAbsent(Arrays.stream(next).boxed().toList(), d + 1) == null) queue.add(next);
					}
				}
			}
			throw new AssertionError();
		}

		private static void forEachPermutation(final int[] a, final int k, final java.util.function.Consumer<int[]> action) {
			if (k == a.length) {
				action.accept(a.clone());
				return;
			}
			for (int i = k; i < a.length; i++) {
				int t = a[k];
				a[k] = a[i];
				a[i] = t;
				forEachPermutation(a, k + 1, action);
				t = a[k];
				a[k] = a[i];
				a[i] = t;
			}
		}

		@RepeatedTest(200)
		void argsortIntMatchesStableReference(final RepetitionInfo info) {
			final Random random = new Random(10000 + info.getCurrentRepetition());
			final int n = random.nextInt(info.getCurrentRepetition() % 10 == 0 ? 3000 : 60);
			final int[] a = switch (info.getCurrentRepetition() % 3) {
				case 0 -> random.ints(n, -3, 4).toArray();
				case 1 -> random.ints(n).toArray();
				default -> random.ints(n, Integer.MAX_VALUE - 5, Integer.MAX_VALUE).toArray();
			};
			final int[] copy = a.clone();
			assertArrayEquals(reference(Arrays.stream(a).asLongStream().toArray()), Sorter.argsort(a), "n=" + n);
			assertArrayEquals(copy, a);
		}

		// 値の幅が小さければ添字と1つの long にまとめ、大きければ添字を比較関数で整列する。どちらの分岐も通す
		@RepeatedTest(200)
		void argsortLongMatchesStableReference(final RepetitionInfo info) {
			final Random random = new Random(11000 + info.getCurrentRepetition());
			final int n = random.nextInt(info.getCurrentRepetition() % 10 == 0 ? 3000 : 60);
			final long[] a = switch (info.getCurrentRepetition() % 5) {
				case 0 -> random.longs(n, -3, 4).toArray();
				case 1 -> random.longs(n, 1L << 40, (1L << 40) + 1_000_000).toArray();
				case 2 -> random.longs(n, -(1L << 50), 1L << 50).toArray();
				case 3 -> random.longs(n).toArray();
				default -> random.longs(n, 0, 2).map(v -> v == 0 ? Long.MIN_VALUE : Long.MAX_VALUE).toArray();
			};
			final long[] copy = a.clone();
			assertArrayEquals(reference(a), Sorter.argsort(a), "n=" + n);
			assertArrayEquals(copy, a);
		}

		@RepeatedTest(100)
		void permuteGathersByOrder(final RepetitionInfo info) {
			final Random random = new Random(12000 + info.getCurrentRepetition());
			final int n = random.nextInt(50);
			final long[] a = random.longs(n, -100, 100).toArray();
			final int[] ints = Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
			final int[] order = new int[n];
			for (int i = 0; i < n; i++) order[i] = i;
			for (int i = n - 1; i > 0; i--) {
				final int j = random.nextInt(i + 1), t = order[i];
				order[i] = order[j];
				order[j] = t;
			}
			final long[] expected = new long[n];
			for (int i = 0; i < n; i++) expected[i] = a[order[i]];
			assertArrayEquals(expected, Sorter.permute(a, order));
			assertArrayEquals(Arrays.stream(expected).mapToInt(Math::toIntExact).toArray(), Sorter.permute(ints, order));
		}

		@RepeatedTest(200)
		void sortedDistinctMatchesTreeSet(final RepetitionInfo info) {
			final Random random = new Random(13000 + info.getCurrentRepetition());
			final int n = random.nextInt(info.getCurrentRepetition() % 10 == 0 ? 3000 : 40);
			final long[] a = random.longs(n, -5, 6).toArray();
			final int[] ints = Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
			final long[] copy = a.clone();
			final long[] expected = Arrays.stream(a).distinct().sorted().toArray();
			assertArrayEquals(expected, Sorter.sortedDistinct(a), "n=" + n);
			assertArrayEquals(Arrays.stream(expected).mapToInt(Math::toIntExact).toArray(), Sorter.sortedDistinct(ints), "n=" + n);
			assertArrayEquals(copy, a);
		}

		@Test
		void sortedDistinctEdgeCases() {
			assertArrayEquals(new int[0], Sorter.sortedDistinct(new int[0]));
			assertArrayEquals(new long[]{7}, Sorter.sortedDistinct(new long[]{7}));
			assertArrayEquals(new int[]{5}, Sorter.sortedDistinct(new int[]{5, 5, 5}));
			assertArrayEquals(new int[]{1, 2, 3}, Sorter.sortedDistinct(new int[]{3, 1, 3, 2, 1}));
		}

		@ParameterizedTest
		@ValueSource(ints = {0, 1, 2, 3, 4, 5, 6})
		void minSwapCountMatchesBruteForceOnAllPermutations(final int n) {
			final int[] base = new int[n];
			for (int i = 0; i < n; i++) base[i] = i * 3 - 4;
			forEachPermutation(base, 0, p -> {
				final int expected = bruteMinSwap(p);
				final int[] copy = p.clone();
				assertEquals(expected, Sorter.minSwapCount(p), Arrays.toString(copy));
				assertArrayEquals(copy, p);
				final long[] longs = Arrays.stream(p).asLongStream().map(v -> v * 1_000_000_007L - 5_000_000_000L).toArray();
				assertEquals(expected, Sorter.minSwapCount(longs), Arrays.toString(copy));
			});
		}

		// 異なる値の配列は、順位の置換の巡回の個数から求めた n - (巡回の個数) と一致する
		@RepeatedTest(100)
		void minSwapCountMatchesCycleCount(final RepetitionInfo info) {
			final Random random = new Random(14000 + info.getCurrentRepetition());
			final int n = random.nextInt(info.getCurrentRepetition() % 10 == 0 ? 5000 : 200);
			final long[] a = random.longs(n * 2L + 10).distinct().limit(n).toArray();
			final long[] sorted = a.clone();
			Arrays.sort(sorted);
			final int[] rank = new int[n];
			for (int i = 0; i < n; i++) rank[i] = Arrays.binarySearch(sorted, a[i]);
			final boolean[] seen = new boolean[n];
			int cycles = 0;
			for (int i = 0; i < n; i++) {
				if (seen[i]) continue;
				cycles++;
				for (int u = i; !seen[u]; u = rank[u]) seen[u] = true;
			}
			final long[] copy = a.clone();
			assertEquals(n - cycles, Sorter.minSwapCount(a), "n=" + n);
			assertArrayEquals(copy, a);
			final int[] ints = Arrays.stream(rank).map(r -> r * 2 - n).toArray();
			assertEquals(n - cycles, Sorter.minSwapCount(ints), "n=" + n);
		}

		@Test
		void minSwapCountOfSortedIsZero() {
			assertEquals(0, Sorter.minSwapCount(new int[]{1, 2, 3, 4}));
			assertEquals(0, Sorter.minSwapCount(new long[]{-5, 0, 7}));
			assertEquals(3, Sorter.minSwapCount(new int[]{4, 3, 1, 2}));
		}

		@Test
		void permuteByArgsortSorts() {
			final long[] a = {5, 3, 5, 1, 3};
			final long[] sorted = Sorter.permute(a, Sorter.argsort(a));
			assertArrayEquals(new long[]{1, 3, 3, 5, 5}, sorted);
			assertArrayEquals(new int[]{3, 1, 4, 0, 2}, Sorter.argsort(a));
		}
	}

	@Nested
	class SortChars {

		// 32要素以下は挿入ソート、それより多いと計数ソートになる。区間の左端が末尾の場合と空配列も含める
		@ParameterizedTest
		@CsvSource({"0, 0, 0", "1, 0, 1", "40, 40, 40", "40, 3, 3", "32, 0, 32", "33, 0, 33", "40, 3, 30", "3000, 100, 2900"})
		void matchesArraysSort(final int n, final int l, final int r) {
			final Random random = new Random(n + l);
			final char[] a = new char[n];
			for (int i = 0; i < n; i++) a[i] = (char) ('a' + random.nextInt(26));

			final char[] whole = a.clone(), range = a.clone();
			Arrays.sort(whole);
			Arrays.sort(range, l, r);

			final char[] actualWhole = a.clone(), actualRange = a.clone();
			Sorter.sort(actualWhole);
			Sorter.sort(actualRange, l, r);
			assertArrayEquals(whole, actualWhole);
			assertArrayEquals(range, actualRange);

			final char[] reversed = new char[n];
			for (int i = 0; i < n; i++) reversed[i] = whole[n - 1 - i];
			final char[] descending = a.clone();
			Sorter.descendingSort(descending);
			assertArrayEquals(reversed, descending);
		}
	}

	@Nested
	class DescendingSort {

		@RepeatedTest(100)
		void matchesNaive(final RepetitionInfo info) {
			final long[] a = randomArray(new Random(info.getCurrentRepetition()));
			final long[] expected = naiveDescending(a);
			final String at = Arrays.toString(a);

			final long[] l = a.clone();
			Sorter.descendingSort(l);
			assertArrayEquals(expected, l, at);

			final int[] i = Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
			Sorter.descendingSort(i);
			assertArrayEquals(expected, Arrays.stream(i).asLongStream().toArray(), at);

			final char[] c = new char[a.length];
			for (int k = 0; k < a.length; k++) c[k] = (char) ('a' + a[k]);
			Sorter.descendingSort(c);
			for (int k = 0; k < a.length; k++) assertEquals((char) ('a' + expected[k]), c[k], at);
		}
	}

	@Nested
	class IsSorted {

		@RepeatedTest(200)
		void matchesNaive(final RepetitionInfo info) {
			final long[] a = randomArray(new Random(1000 + info.getCurrentRepetition()));
			final boolean expected = naiveIsSorted(a);
			final String at = Arrays.toString(a);
			final int[] i = Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
			final char[] c = new char[a.length];
			for (int k = 0; k < a.length; k++) c[k] = (char) ('a' + a[k]);

			assertEquals(expected, Sorter.isSorted(a), at);
			assertEquals(expected, Sorter.isSorted(i), at);
			assertEquals(expected, Sorter.isSorted(c), at);
			assertEquals(expected, Sorter.isSorted(new LongArrayDeque(a)), at);
			assertEquals(expected, Sorter.isSorted(new IntArrayDeque(i)), at);
		}
	}

	@Nested
	class InversionCount {

		@RepeatedTest(100)
		void matchesNaiveAndKeepsInput(final RepetitionInfo info) {
			final Random random = new Random(2000 + info.getCurrentRepetition());
			final long[] a = random.longs(random.nextInt(info.getCurrentRepetition() % 10 == 0 ? 300 : 40), -20, 20).toArray();
			long expected = 0;
			for (int i = 0; i < a.length; i++) for (int j = i + 1; j < a.length; j++) if (a[i] > a[j]) expected++;
			final String at = Arrays.toString(a);
			final int[] i = Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
			final long[] aCopy = a.clone();
			final int[] iCopy = i.clone();

			assertEquals(expected, Sorter.inversionCount(a), at);
			assertEquals(expected, Sorter.inversionCount(i), at);
			assertArrayEquals(aCopy, a, at);
			assertArrayEquals(iCopy, i, at);
		}
	}

	@Nested
	class LinkedSort {

		// 比較関数は、0本目の降順、同じなら最後の配列の昇順。並べ替え中の配列を読んでも、位置は並べ替え前のものである
		private static IntComparator firstDescendingThenLast(final int[][] a) {
			return (i, j) -> {
				final int[] f = a[0], z = a[a.length - 1];
				return f[i] != f[j] ? Integer.compare(f[j], f[i]) : Integer.compare(z[i], z[j]);
			};
		}

		private static IntComparator firstDescendingThenLast(final long[][] a) {
			return (i, j) -> {
				final long[] f = a[0], z = a[a.length - 1];
				return f[i] != f[j] ? Long.compare(f[j], f[i]) : Long.compare(z[i], z[j]);
			};
		}

		@RepeatedTest(200)
		void twoIntArraysMatchReference(final RepetitionInfo info) {
			final Random random = new Random(info.getCurrentRepetition());
			final LinkedSortSupport c = LinkedSortSupport.of(random, 2, info.getCurrentRepetition() % 4 == 0 ? 3000 : 100, true, true);
			final int[][] a = c.ints();
			Sorter.sortLinked(a[0], a[1]);
			assertArrayEquals(c.expectedInts(), a, c.message());
		}

		@RepeatedTest(200)
		void twoLongArraysMatchReference(final RepetitionInfo info) {
			final Random random = new Random(1000 + info.getCurrentRepetition());
			final LinkedSortSupport c = LinkedSortSupport.of(random, 2, 300, false, true);
			final long[][] a = c.longs();
			Sorter.sortLinked(a[0], a[1]);
			assertArrayEquals(c.expected(), a, c.message());
		}

		// 1本、2本（基数ソート）、3本以上（マージソート）の分岐を通る
		@RepeatedTest(200)
		void intRowsMatchReference(final RepetitionInfo info) {
			final Random random = new Random(2000 + info.getCurrentRepetition());
			final LinkedSortSupport c = LinkedSortSupport.of(random, 1 + info.getCurrentRepetition() % 5, 200, true, true);
			final int[][] a = c.ints();
			Sorter.sortLinked(a);
			assertArrayEquals(c.expectedInts(), a, c.message());
		}

		@RepeatedTest(200)
		void longRowsMatchReference(final RepetitionInfo info) {
			final Random random = new Random(3000 + info.getCurrentRepetition());
			final LinkedSortSupport c = LinkedSortSupport.of(random, 1 + info.getCurrentRepetition() % 5, 200, false, true);
			final long[][] a = c.longs();
			Sorter.sortLinked(a);
			assertArrayEquals(c.expected(), a, c.message());
		}

		@RepeatedTest(200)
		void twoIntArraysWithComparatorMatchReference(final RepetitionInfo info) {
			final Random random = new Random(4000 + info.getCurrentRepetition());
			final LinkedSortSupport c = LinkedSortSupport.of(random, 2, 200, true, true);
			final int[][] a = c.ints();
			Sorter.sortLinked(a[0], a[1], firstDescendingThenLast(a));
			assertArrayEquals(c.expectedIntsBy(firstDescendingThenLast(c.longs())), a, c.message());
		}

		@RepeatedTest(200)
		void twoLongArraysWithComparatorMatchReference(final RepetitionInfo info) {
			final Random random = new Random(5000 + info.getCurrentRepetition());
			final LinkedSortSupport c = LinkedSortSupport.of(random, 2, 200, false, true);
			final long[][] a = c.longs();
			Sorter.sortLinked(a[0], a[1], firstDescendingThenLast(a));
			assertArrayEquals(c.expectedBy(firstDescendingThenLast(c.longs())), a, c.message());
		}

		@RepeatedTest(200)
		void intArraysWithComparatorMatchReference(final RepetitionInfo info) {
			final Random random = new Random(6000 + info.getCurrentRepetition());
			final LinkedSortSupport c = LinkedSortSupport.of(random, 1 + info.getCurrentRepetition() % 5, 200, true, true);
			final int[][] a = c.ints();
			Sorter.sortLinked(a, firstDescendingThenLast(a));
			assertArrayEquals(c.expectedIntsBy(firstDescendingThenLast(c.longs())), a, c.message());
		}

		@RepeatedTest(200)
		void longArraysWithComparatorMatchReference(final RepetitionInfo info) {
			final Random random = new Random(7000 + info.getCurrentRepetition());
			final LinkedSortSupport c = LinkedSortSupport.of(random, 1 + info.getCurrentRepetition() % 5, 200, false, true);
			final long[][] a = c.longs();
			Sorter.sortLinked(a, firstDescendingThenLast(a));
			assertArrayEquals(c.expectedBy(firstDescendingThenLast(c.longs())), a, c.message());
		}

		// 同順位の位置は、元の順序のままである
		@Test
		void comparatorKeepsOrderOfEqualPositions() {
			final int[] key = {1, 0, 1, 0, 1, 0}, id = {0, 1, 2, 3, 4, 5};
			Sorter.sortLinked(key, id, (i, j) -> Integer.compare(key[i], key[j]));
			assertArrayEquals(new int[]{0, 0, 0, 1, 1, 1}, key);
			assertArrayEquals(new int[]{1, 3, 5, 0, 2, 4}, id);
		}
	}
}
