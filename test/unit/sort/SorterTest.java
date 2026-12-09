package unit.sort;

import java.util.*;

import org.junit.jupiter.api.*;

import lib.ds.arrays.*;
import lib.sort.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Sorter の実装済みのメソッド（isSorted・descendingSort・inversionCount）を愚直解と照合する。未実装のメソッドは検査しない。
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
}
