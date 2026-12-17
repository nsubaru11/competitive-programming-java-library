package unit.sort;

import java.util.*;
import java.util.function.*;

import org.junit.jupiter.api.*;

import lib.sort.*;

import static org.junit.jupiter.api.Assertions.*;

final class RadixSortTest extends SortContract {

	Map<String, Consumer<int[]>> sorters() {
		return Map.ofEntries(
				Map.entry("sort(int[])", (Consumer<int[]>) RadixSort::sort),
				Map.entry("sort(long[])", (Consumer<int[]>) a -> {
					final long[] b = Arrays.stream(a).asLongStream().toArray();
					RadixSort.sort(b);
					for (int i = 0; i < a.length; i++) a[i] = (int) b[i];
				})
		);
	}

	// 小さい配列は Arrays.sort になるので、基数ソートになる大きさを別に検査する
	private static int[] ints(final Random random, final int n, final int kind) {
		final int[] special = {Integer.MIN_VALUE, Integer.MAX_VALUE, -1, 0, 1, 255, 256, -256, 65536};
		final int[] a = new int[n];
		for (int i = 0; i < n; i++) {
			a[i] = switch (kind) {
				case 0 -> random.nextInt();
				case 1 -> random.nextInt(2001) - 1000;
				case 2 -> special[random.nextInt(special.length)];
				case 3 -> random.nextInt(256) << 24;
				case 4 -> random.nextInt(256) << 8;
				case 5 -> 7;
				case 6 -> i;
				default -> n - i;
			};
		}
		return a;
	}

	private static long[] longs(final Random random, final int n, final int kind) {
		final long[] special = {Long.MIN_VALUE, Long.MAX_VALUE, -1, 0, 1, 255, 1L << 32, -(1L << 32), 1L << 56};
		final long[] a = new long[n];
		for (int i = 0; i < n; i++) {
			a[i] = switch (kind) {
				case 0 -> random.nextLong();
				case 1 -> random.nextInt(2001) - 1000;
				case 2 -> special[random.nextInt(special.length)];
				case 3 -> (long) random.nextInt(256) << 56;
				case 4 -> (long) random.nextInt(256) << 40;
				case 5 -> 7;
				case 6 -> i;
				default -> n - i;
			};
		}
		return a;
	}

	@Test
	void largeArrays() {
		final Random random = new Random(1);
		for (final int n : new int[]{513, 1025, 3000, 70_000}) {
			for (int kind = 0; kind < 8; kind++) {
				final int[] a = ints(random, n, kind), expectedInts = a.clone();
				Arrays.sort(expectedInts);
				RadixSort.sort(a);
				assertArrayEquals(expectedInts, a, "int n=" + n + " kind=" + kind);

				final long[] b = longs(random, n, kind), expectedLongs = b.clone();
				Arrays.sort(expectedLongs);
				RadixSort.sort(b);
				assertArrayEquals(expectedLongs, b, "long n=" + n + " kind=" + kind);
			}
		}
	}

	@Test
	void ranges() {
		final Random random = new Random(2);
		final int n = 5000;
		for (final int[] range : new int[][]{{0, 0}, {0, 100}, {10, 700}, {1, 4000}, {1234, 5000}, {0, 5000}}) {
			final int l = range[0], r = range[1];
			for (int kind = 0; kind < 8; kind++) {
				final String at = "[" + l + ", " + r + ") kind=" + kind;

				final int[] a = ints(random, n, kind), expectedInts = a.clone();
				Arrays.sort(expectedInts, l, r);
				RadixSort.sort(a, l, r);
				assertArrayEquals(expectedInts, a, at);

				final long[] b = longs(random, n, kind), expectedLongs = b.clone();
				Arrays.sort(expectedLongs, l, r);
				RadixSort.sort(b, l, r);
				assertArrayEquals(expectedLongs, b, at);
			}
		}
	}

	/**
	 * 作業用の long 配列を基数ソートする長さ（513以上）と、しない長さの両方を検査する。y に int の端の値も入る。
	 */
	@RepeatedTest(200)
	void sortsTwoArraysLexicographically(final RepetitionInfo info) {
		final Random random = new Random(info.getCurrentRepetition());
		final LinkedSortSupport c = LinkedSortSupport.of(random, 2, info.getCurrentRepetition() % 4 == 0 ? 3000 : 100, true, false);
		final int[][] a = c.ints();
		RadixSort.sort(a[0], a[1], c.l(), c.r());
		assertArrayEquals(c.expectedInts(), a, c.message());

		final LinkedSortSupport w = LinkedSortSupport.of(random, 2, 100, true, true);
		final int[][] b = w.ints();
		RadixSort.sort(b[0], b[1]);
		assertArrayEquals(w.expectedInts(), b, w.message());
	}
}
