package unit.sort;

import java.util.*;
import java.util.function.*;

import lib.sort.*;

final class HeapSortTest extends SortContract {

	Map<String, Consumer<int[]>> sorters() {
		return Map.ofEntries(
				Map.entry("sort", (Consumer<int[]>) HeapSort::sort)
		);
	}
}
