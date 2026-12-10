package unit.sort;

import java.util.*;
import java.util.function.*;

import org.junit.jupiter.api.*;

import lib.sort.*;

import static org.junit.jupiter.api.Assertions.*;

final class HeapSortTest extends SortContract {

	Map<String, Consumer<int[]>> sorters() {
		return Map.ofEntries(
				Map.entry("sort(int[])", (Consumer<int[]>) HeapSort::sort),
				Map.entry("sort(long[])", (Consumer<int[]>) a -> {
					final long[] b = Arrays.stream(a).asLongStream().toArray();
					HeapSort.sort(b);
					for (int i = 0; i < a.length; i++) a[i] = (int) b[i];
				})
		);
	}

	@Test
	void everySizeAroundTheHeapPath() {
		// 256要素以下は挿入ソートになるので、ヒープを作る大きさを1つずつ検査する
		final Random random = new Random(1);
		for (int n = 250; n <= 420; n++) {
			final long[] a = random.longs(n, -50, 50).toArray();
			final int[] b = Arrays.stream(a).mapToInt(Math::toIntExact).toArray();
			final String at = Arrays.toString(a);

			final long[] expected = a.clone();
			Arrays.sort(expected);
			HeapSort.sort(a);
			assertArrayEquals(expected, a, at);

			HeapSort.sort(b);
			assertArrayEquals(Arrays.stream(expected).mapToInt(Math::toIntExact).toArray(), b, at);
		}
	}
}
