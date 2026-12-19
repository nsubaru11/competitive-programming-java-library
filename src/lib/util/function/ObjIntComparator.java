package lib.util.function;

/** 値と添字の組 (a, i) と (b, j) を比較し、前者が先なら負、同順位なら 0、後なら正を返します。 */
@FunctionalInterface
public interface ObjIntComparator<T> {

	int compare(T a, int i, T b, int j);

	default ObjIntComparator<T> reversed() {
		return (a, i, b, j) -> compare(b, j, a, i);
	}
}
