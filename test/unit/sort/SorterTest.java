package unit.sort;

import java.util.*;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.*;
import org.junit.jupiter.params.provider.*;

import lib.ds.arrays.*;
import lib.sort.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sorter の実装済みのメソッド（sort・descendingSort・isSorted・inversionCount）を愚直解と照合する。未実装のメソッドは検査しない。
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

		// 値の幅は約2000なので、区間が1025要素から約4000要素なら基数ソート、それより長ければ int は計数ソートになる
		@ParameterizedTest
		@CsvSource({"0, 0, 0", "1, 0, 1", "40, 3, 30", "2000, 0, 2000", "2000, 100, 1900", "9000, 0, 9000", "9000, 100, 8900"})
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

		@RepeatedTest(200)
		void twoIntArraysMatchReference(final RepetitionInfo info) {
			final Random random = new Random(info.getCurrentRepetition());
			final LinkedSortSupport c = LinkedSortSupport.of(random, 2, info.getCurrentRepetition() % 4 == 0 ? 3000 : 100, true, true);
			final int[][] a = c.ints();
			Sorter.sort(a[0], a[1]);
			assertArrayEquals(c.expectedInts(), a, c.message());
		}

		@RepeatedTest(200)
		void twoLongArraysMatchReference(final RepetitionInfo info) {
			final Random random = new Random(1000 + info.getCurrentRepetition());
			final LinkedSortSupport c = LinkedSortSupport.of(random, 2, 300, false, true);
			final long[][] a = c.longs();
			Sorter.sort(a[0], a[1]);
			assertArrayEquals(c.expected(), a, c.message());
		}

		// 1行、2行（基数ソート）、3行以上（マージソート）の分岐を通る
		@RepeatedTest(200)
		void intRowsMatchReference(final RepetitionInfo info) {
			final Random random = new Random(2000 + info.getCurrentRepetition());
			final LinkedSortSupport c = LinkedSortSupport.of(random, 1 + info.getCurrentRepetition() % 5, 200, true, true);
			final int[][] a = c.ints();
			Sorter.sort(a);
			assertArrayEquals(c.expectedInts(), a, c.message());
		}

		@RepeatedTest(200)
		void longRowsMatchReference(final RepetitionInfo info) {
			final Random random = new Random(3000 + info.getCurrentRepetition());
			final LinkedSortSupport c = LinkedSortSupport.of(random, 1 + info.getCurrentRepetition() % 5, 200, false, true);
			final long[][] a = c.longs();
			Sorter.sort(a);
			assertArrayEquals(c.expected(), a, c.message());
		}
	}
}
