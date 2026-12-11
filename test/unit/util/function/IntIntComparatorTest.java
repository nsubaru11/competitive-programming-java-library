package unit.util.function;

import org.junit.jupiter.api.*;

import lib.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

final class IntIntComparatorTest {

	@Test
	void reversedSwapsPairs() {
		final IntIntComparator byValueThenLaterIndex = (a, i, b, j) -> a != b ? Integer.compare(a, b) : Integer.compare(j, i);
		assertTrue(byValueThenLaterIndex.compare(1, 0, 2, 1) < 0);
		assertTrue(byValueThenLaterIndex.compare(1, 0, 1, 1) > 0);
		assertTrue(byValueThenLaterIndex.reversed().compare(1, 0, 2, 1) > 0);
		assertTrue(byValueThenLaterIndex.reversed().compare(1, 0, 1, 1) < 0);
	}
}
