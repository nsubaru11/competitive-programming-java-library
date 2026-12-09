package unit.sort;

import java.util.*;
import java.util.function.*;

import lib.sort.*;

final class CombSortTest extends SortContract {

	Map<String, Consumer<int[]>> sorters() {
		return Map.ofEntries(
				Map.entry("sort", (Consumer<int[]>) CombSort::sort),
				Map.entry("basicSort", (Consumer<int[]>) CombSort::basicSort)
		);
	}
}
