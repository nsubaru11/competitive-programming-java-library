package unit.util.function;

import org.junit.jupiter.api.*;

import lib.util.function.*;

import static org.junit.jupiter.api.Assertions.*;

final class ObjIntComparatorTest {

	@Test
	void reversedSwapsPairs() {
		final ObjIntComparator<String> byValueThenLaterIndex = (a, i, b, j) -> a.equals(b) ? Integer.compare(j, i) : a.compareTo(b);
		assertTrue(byValueThenLaterIndex.compare("a", 0, "b", 1) < 0);
		assertTrue(byValueThenLaterIndex.compare("a", 0, "a", 1) > 0);
		assertTrue(byValueThenLaterIndex.reversed().compare("a", 0, "b", 1) > 0);
		assertTrue(byValueThenLaterIndex.reversed().compare("a", 0, "a", 1) < 0);
	}
}
