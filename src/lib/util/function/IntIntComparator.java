package lib.util.function;

/** 値と添字の組 (a, i) と (b, j) を比較し、前者が先なら負、同順位なら 0、後なら正を返します。 */
@FunctionalInterface
public interface IntIntComparator {

	int compare(int a, int i, int b, int j);

	default IntIntComparator reversed() {
		return (a, i, b, j) -> compare(b, j, a, i);
	}
}
