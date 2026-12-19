package lib.util.function;

/** 値を比較し、第 1 引数が先なら負、同順位なら 0、後なら正を返します。 */
@FunctionalInterface
public interface LongComparator {

	static LongComparator naturalOrder() {
		return Long::compare;
	}

	static LongComparator reverseOrder() {
		return (a, b) -> Long.compare(b, a);
	}

	int compare(long a, long b);

	default LongComparator reversed() {
		return (a, b) -> compare(b, a);
	}
}
