package unit.sort;

import java.util.*;
import java.util.function.*;

import org.junit.jupiter.api.*;

import lib.sort.*;

import static org.junit.jupiter.api.Assertions.*;

final class QuickSortTest extends SortContract {

	Map<String, Consumer<int[]>> sorters() {
		return Map.ofEntries(
				Map.entry("sort(int[])", (Consumer<int[]>) QuickSort::sort),
				Map.entry("sort(int[], l, r)", (Consumer<int[]>) a -> QuickSort.sort(a, 0, a.length))
		);
	}

	@RepeatedTest(100)
	void sortsOnlyTheRange(final RepetitionInfo info) {
		final Random random = new Random(info.getCurrentRepetition());
		final int n = random.nextInt(40), l = random.nextInt(n + 1), r = l + random.nextInt(n - l + 1);
		final int[] a = random.ints(n, -20, 20).toArray();

		final int[] expected = a.clone();
		Arrays.sort(expected, l, r);
		final int[] actual = a.clone();
		QuickSort.sort(actual, l, r);
		assertArrayEquals(expected, actual, Arrays.toString(a) + " [" + l + ", " + r + ")");
	}
}
