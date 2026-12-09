package unit.sort;

import java.util.*;
import java.util.function.*;

import lib.sort.*;

final class BubbleSortTest extends SortContract {

	Map<String, Consumer<int[]>> sorters() {
		return Map.ofEntries(
				Map.entry("sort", (Consumer<int[]>) BubbleSort::sort),
				Map.entry("basicSort", (Consumer<int[]>) BubbleSort::basicSort)
		);
	}
}
