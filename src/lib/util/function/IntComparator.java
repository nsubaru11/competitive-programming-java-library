package lib.util.function;

/** 値を比較し、第 1 引数が先なら負、同順位なら 0、後なら正を返します。 */
@FunctionalInterface
public interface IntComparator {

	static IntComparator naturalOrder() {
		return Integer::compare;
	}

	static IntComparator reverseOrder() {
		return (a, b) -> Integer.compare(b, a);
	}

	int compare(int a, int b);

	default IntComparator reversed() {
		return (a, b) -> compare(b, a);
	}
}
