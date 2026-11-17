package unit.search;

import java.util.*;

import org.junit.jupiter.api.*;

import lib.search.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 探索範囲は半開区間 [l, r)。比較関数は添字 i の値と目標値の大小を返す（値が大きければ正）。
 * contains は一致する添字の有無、lowerBound は最初、upperBound は最後の一致を返し、
 * 見つからなければ -(挿入位置 + 1) を返す。
 */
final class BinarySearchTest {

	private static final long[] SORTED = {1, 3, 3, 3, 7};

	private static BinarySearch.CompareFunction against(final long target) {
		return i -> Long.compare(SORTED[(int) i], target);
	}

	@Nested
	class Search {

		@Test
		void intRange() {
			assertEquals(1, BinarySearch.lowerBound(0, 5, against(3)));
			assertEquals(3, BinarySearch.upperBound(0, 5, against(3)));
			assertTrue(BinarySearch.contains(0, 5, against(3)));
			assertTrue(BinarySearch.contains(0, 5, against(1)));
			assertTrue(BinarySearch.contains(0, 5, against(7)));
			assertEquals(-(4 + 1), BinarySearch.lowerBound(0, 5, against(5)));
			assertEquals(-(4 + 1), BinarySearch.upperBound(0, 5, against(5)));
			assertFalse(BinarySearch.contains(0, 5, against(5)));
			assertFalse(BinarySearch.contains(0, 5, against(0)));
			assertEquals(-(2 + 1), BinarySearch.lowerBound(2, 4, against(1)), "区間外の要素は見つからない");
			assertFalse(BinarySearch.contains(2, 4, against(1)), "区間外の要素は見つからない");
			assertTrue(BinarySearch.contains(2, 4, against(3)));
			assertFalse(BinarySearch.contains(2, 2, against(3)), "空区間");
		}

		@Test
		void negativeRange() {
			// 失敗時の ~l が、見つかった添字と同じ値になる範囲でも誤らない
			assertFalse(BinarySearch.contains(-5, 5, i -> Long.compare(i, -100)), "全添字が目標より大きい");
			assertFalse(BinarySearch.contains(-5, 5, i -> Long.compare(i, 100)), "全添字が目標より小さい");
			assertTrue(BinarySearch.contains(-5, 5, i -> Long.compare(i, 4)));
			assertTrue(BinarySearch.contains(-5, 5, i -> Long.compare(i, -5)));
		}

		@Test
		void longRange() {
			// f(i) = i^2 と 10^12 を比べる
			final BinarySearch.CompareFunction square = i -> Long.compare(i * i, 1_000_000_000_000L);
			assertTrue(BinarySearch.contains(0L, 2_000_000L, square));
			assertEquals(1_000_000L, BinarySearch.lowerBound(0L, 2_000_000L, square));
			assertEquals(1_000_000L, BinarySearch.upperBound(0L, 2_000_000L, square));
			final BinarySearch.CompareFunction odd = i -> Long.compare(i * i, 1_000_000_000_001L);
			assertFalse(BinarySearch.contains(0L, 2_000_000L, odd));
			assertEquals(-(1_000_001L + 1), BinarySearch.lowerBound(0L, 2_000_000L, odd));
		}

		@Test
		void matchesNaive() {
			final Random random = new Random(1);
			for (int t = 0; t < 500; t++) {
				final long[] a = random.longs(random.nextInt(0, 15), -5, 6).sorted().toArray();
				final long v = random.nextLong(-6, 7);
				final BinarySearch.CompareFunction cmp = i -> Long.compare(a[(int) i], v);
				int first = -1, last = -1, less = 0;
				for (int i = 0; i < a.length; i++) {
					if (a[i] == v && first < 0) first = i;
					if (a[i] == v) last = i;
					if (a[i] < v) less = i + 1;
				}
				final String at = "a=" + Arrays.toString(a) + ", v=" + v;
				assertEquals(first >= 0 ? first : -(less + 1), BinarySearch.lowerBound(0, a.length, cmp), at);
				assertEquals(last >= 0 ? last : -(less + 1), BinarySearch.upperBound(0, a.length, cmp), at);
				assertEquals(first >= 0 ? first : -(less + 1), BinarySearch.lowerBound(0L, (long) a.length, cmp), at);
				assertEquals(first >= 0, BinarySearch.contains(0, a.length, cmp), at);
				assertEquals(last >= 0 ? last : -(less + 1), BinarySearch.upperBound(0L, (long) a.length, cmp), at);
			}
		}
	}

	/**
	 * count は [l, r) のうち比較結果が 0 になる添字の個数を返す。l が負の範囲でも正しく数える。
	 */
	@Nested
	class Count {

		@Test
		void intRange() {
			assertEquals(3, BinarySearch.count(0, 5, against(3)));
			assertEquals(1, BinarySearch.count(0, 5, against(7)));
			assertEquals(0, BinarySearch.count(0, 5, against(5)), "存在しない値");
			assertEquals(0, BinarySearch.count(0, 5, against(0)));
			assertEquals(0, BinarySearch.count(0, 5, against(8)));
			assertEquals(2, BinarySearch.count(2, 4, against(3)), "区間 [2, 4) は 3 3");
			assertEquals(1, BinarySearch.count(0, 2, against(3)));
			assertEquals(0, BinarySearch.count(2, 4, against(1)), "区間外の要素は数えない");
			assertEquals(0, BinarySearch.count(2, 2, against(3)), "空区間");
		}

		@Test
		void longRange() {
			final BinarySearch.CompareFunction hundred = i -> i < 1_000_000_000_000L ? -1 : i >= 1_000_000_000_100L ? 1 : 0;
			assertEquals(100L, BinarySearch.count(0L, 1L << 40, hundred));
			final BinarySearch.CompareFunction square = i -> Long.compare(i * i, 1_000_000_000_000L);
			assertEquals(1L, BinarySearch.count(0L, 2_000_000L, square));
			final BinarySearch.CompareFunction odd = i -> Long.compare(i * i, 1_000_000_000_001L);
			assertEquals(0L, BinarySearch.count(0L, 2_000_000L, odd));
		}

		@Test
		void negativeRange() {
			// 失敗時の ~l が、見つかった添字と同じ値になる範囲でも誤らない
			assertEquals(0, BinarySearch.count(-5, 5, i -> Long.compare(i, -100)), "全添字が目標より大きい");
			assertEquals(0, BinarySearch.count(-5, 5, i -> Long.compare(i, 100)), "全添字が目標より小さい");
			assertEquals(1, BinarySearch.count(-5, 5, i -> Long.compare(i, 4)));
			assertEquals(1, BinarySearch.count(-5, 5, i -> Long.compare(i, -5)));
			assertEquals(3, BinarySearch.count(-10, 10, i -> i < -2 ? -1 : i >= 1 ? 1 : 0));
			assertEquals(3L, BinarySearch.count(-10L, 10L, i -> i < -2 ? -1 : i >= 1 ? 1 : 0));
		}

		@Test
		void matchesNaive() {
			final Random random = new Random(2);
			for (int t = 0; t < 2000; t++) {
				final int l = random.nextInt(-20, 21), r = l + random.nextInt(0, 25);
				final int from = random.nextInt(-30, 31), to = from + random.nextInt(0, 8);
				// 比較結果が 0 になるのは添字が [from, to) のとき。範囲の外にも同じ規則で延長する
				final BinarySearch.CompareFunction cmp = i -> i < from ? -1 : i >= to ? 1 : 0;
				int expected = 0;
				for (int i = l; i < r; i++) if (cmp.compare(i) == 0) expected++;
				final String at = "[" + l + ", " + r + "), zero=[" + from + ", " + to + ")";
				assertEquals(expected, BinarySearch.count(l, r, cmp), at);
				assertEquals(expected, BinarySearch.count((long) l, (long) r, cmp), at);
			}
		}
	}
}
