package unit.ds.priorityqueue;

import java.util.*;

import org.junit.jupiter.api.*;

import lib.ds.arrays.*;
import lib.ds.priorityqueue.*;
import lib.util.function.*;

import unit.support.*;

import static org.junit.jupiter.api.Assertions.*;

final class LongIndexedPriorityQueueTest extends IndexedPriorityQueueContract {

	private static final LongComparator COMPARATOR = (x, y) -> CUSTOM.compare((long) x, (long) y);

	Target create(final int n) {
		return Adapter.of(Target.class, new LongIndexedPriorityQueue(n));
	}

	Target create(final int n, final boolean descending) {
		return Adapter.of(Target.class, new LongIndexedPriorityQueue(n, descending));
	}

	Target createWithComparator(final int n) {
		return Adapter.of(Target.class, new LongIndexedPriorityQueue(n, COMPARATOR));
	}

	Target createWithIndexedComparator(final int n) {
		return Adapter.of(Target.class, new LongIndexedPriorityQueue(n, (LongIntComparator) (a, i, b, j) -> INDEXED.compare(a, i, b, j)));
	}

	Target create(final long[] a, final boolean descending) {
		return Adapter.of(Target.class, descending ? new LongIndexedPriorityQueue(a, true) : new LongIndexedPriorityQueue(a));
	}

	Target createWithComparator(final long[] a) {
		return Adapter.of(Target.class, new LongIndexedPriorityQueue(a, COMPARATOR));
	}

	Target createFromCollection(final long[] a, final boolean descending) {
		final LongArrayDeque c = new LongArrayDeque(a);
		return Adapter.of(Target.class, descending ? new LongIndexedPriorityQueue(c, true) : new LongIndexedPriorityQueue(c));
	}

	@Test
	void collectionWithComparator() {
		final LongIndexedPriorityQueue q = new LongIndexedPriorityQueue(new LongArrayDeque(new long[]{13, 21, 5}), COMPARATOR);
		assertEquals(1, q.pollIndex());
		assertEquals(0, q.pollIndex());
	}

	@Test
	void comparatorMustNotBeNull() {
		assertThrows(NullPointerException.class, () -> new LongIndexedPriorityQueue(1, (LongComparator) null));
	}

	@Test
	void incrementDecrementAndAddCost() {
		final LongIndexedPriorityQueue q = new LongIndexedPriorityQueue(3, true);
		assertEquals(1, q.increment(0), "未追加ならコスト 1 で入れる");
		assertEquals(2, q.increment(0));
		assertEquals(-1, q.decrement(1), "未追加ならコスト -1 で入れる");
		assertEquals(5, q.addCost(2, 5), "未追加ならコスト delta で入れる");
		assertEquals(2, q.peekIndex());
		assertEquals(7, q.addCost(0, 5));
		assertEquals(0, q.peekIndex());
		assertEquals(0, q.pollIndex());
		assertEquals(3, q.addCostOrDefault(0, 100, 3), "取り出し済みは absentCost で入れ直す");
		assertEquals(103, q.addCostOrDefault(0, 100, 3));
		assertEquals(0, q.peekIndex());
		assertEquals(3, q.size());
	}

	@Test
	void addCostMatchesGetAndSet() {
		final Random random = new Random(1);
		for (int rep = 0; rep < 60; rep++) {
			final int n = 1 + random.nextInt(rep % 4 == 0 ? 150 : 12);
			final boolean descending = random.nextBoolean();
			final LongIndexedPriorityQueue a = new LongIndexedPriorityQueue(n, descending), b = new LongIndexedPriorityQueue(n, descending);
			for (int k = 0; k < 600; k++) {
				final int i = random.nextInt(n), d = random.nextInt(-3, 4);
				if (random.nextInt(6) == 0 && !b.isEmpty()) {
					assertEquals(b.pollIndex(), a.pollIndex());
				} else {
					final long expected = b.getOrDefault(i, 0) + d;
					b.set(i, expected);
					assertEquals(expected, a.addCost(i, d));
				}
				assertEquals(b.size(), a.size());
			}
			while (!b.isEmpty()) assertEquals(b.pollIndex(), a.pollIndex());
		}
	}

	@Test
	void getCostsAndForEachEntry() {
		final LongIndexedPriorityQueue q = new LongIndexedPriorityQueue(4);
		q.add(0, 5);
		q.add(2, 3);
		q.add(3, 8);
		assertEquals(2, q.pollIndex());
		assertArrayEquals(new long[]{5, -1, 3, 8}, q.getCosts(-1));
		final Map<Integer, Long> seen = new TreeMap<>();
		q.forEachEntry((i, c) -> seen.put(i, c));
		assertEquals(Map.of(0, 5L, 3, 8L), seen);
	}

	@Test
	void indexedComparatorSeesIndices() {
		final LongIndexedPriorityQueue q = new LongIndexedPriorityQueue(4, (a, i, b, j) -> Integer.compare(j, i));
		for (int i = 0; i < 4; i++) q.add(i, 0);
		assertEquals(3, q.pollIndex());
		q.set(0, 9);
		assertEquals(2, q.pollIndex());
		assertEquals(1, q.pollIndex());
		assertEquals(0, q.pollIndex());
	}

	@Test
	void indexedComparatorMustNotBeNull() {
		assertThrows(NullPointerException.class, () -> new LongIndexedPriorityQueue(1, (LongIntComparator) null));
	}
}
