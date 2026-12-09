package unit.sort;

import java.util.*;
import java.util.function.*;

import lib.sort.*;

final class SelectionSortTest extends SortContract {

	Map<String, Consumer<int[]>> sorters() {
		return Map.ofEntries(
				Map.entry("sort", (Consumer<int[]>) SelectionSort::sort),
				Map.entry("doubleEndedSort", (Consumer<int[]>) SelectionSort::doubleEndedSort)
		);
	}
}
