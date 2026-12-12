package unit.sort;

import java.util.*;
import java.util.function.*;

import org.junit.jupiter.api.*;

import lib.sort.*;

import static org.junit.jupiter.api.Assertions.*;

final class CountingSortTest extends SortContract {

	Map<String, Consumer<int[]>> sorters() {
		return Map.ofEntries(
				Map.entry("sort(int[])", (Consumer<int[]>) CountingSort::sort),
				Map.entry("sort(int[], int, int)", (Consumer<int[]>) a -> CountingSort.sort(a, 0, a.length))
		);
	}

	@Test
	void charRanges() {
		final Random random = new Random(2);
		for (final int base : new int[]{0, 'a', Character.MAX_VALUE - 100}) {
			final char[] a = new char[300];
			for (int i = 0; i < a.length; i++) a[i] = (char) (base + random.nextInt(100));
			for (final int[] range : new int[][]{{0, 0}, {0, 1}, {10, 200}, {300, 300}, {0, 300}}) {
				final int l = range[0], r = range[1];
				final char[] expected = a.clone(), actual = a.clone();
				Arrays.sort(expected, l, r);
				CountingSort.sort(actual, l, r);
				assertArrayEquals(expected, actual, "base=" + base + " [" + l + ", " + r + ")");
			}
			final char[] expected = a.clone(), actual = a.clone();
			Arrays.sort(expected);
			CountingSort.sort(actual);
			assertArrayEquals(expected, actual, "base=" + base);
		}
	}

	@Test
	void ranges() {
		final Random random = new Random(1);
		for (final int base : new int[]{0, -50, Integer.MIN_VALUE, Integer.MAX_VALUE - 100}) {
			final int[] a = random.ints(300, 0, 100).map(v -> v + base).toArray();
			for (final int[] range : new int[][]{{0, 0}, {0, 1}, {10, 200}, {299, 300}, {0, 300}}) {
				final int l = range[0], r = range[1];
				final int[] expected = a.clone(), actual = a.clone();
				Arrays.sort(expected, l, r);
				CountingSort.sort(actual, l, r);
				assertArrayEquals(expected, actual, "base=" + base + " [" + l + ", " + r + ")");
			}
		}
	}
}
