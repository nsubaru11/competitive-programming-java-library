package unit.util.function;

import org.junit.jupiter.api.*;

import lib.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

final class LongIntComparatorTest {

	@Test
	void reversedSwapsPairs() {
		final LongIntComparator byValueThenLaterIndex = (a, i, b, j) -> a != b ? Long.compare(a, b) : Integer.compare(j, i);
		assertTrue(byValueThenLaterIndex.compare(1L, 0, 2L, 1) < 0);
		assertTrue(byValueThenLaterIndex.compare(1L, 0, 1L, 1) > 0);
		assertTrue(byValueThenLaterIndex.reversed().compare(1L, 0, 2L, 1) > 0);
		assertTrue(byValueThenLaterIndex.reversed().compare(1L, 0, 1L, 1) < 0);
	}
}
