package lib.util.function;

/**
 * 2つの組（オブジェクト、添字）を比較する関数です。添字付き優先度キューで、コストと添字の両方を見て順序を決めるときに使います。
 *
 * @param <T> 値の型
 */
@FunctionalInterface
public interface ObjIntComparator<T> {

	/**
	 * 2つの組を比較します。
	 *
	 * @param a 1つ目の値
	 * @param i 1つ目の添字
	 * @param b 2つ目の値
	 * @param j 2つ目の添字
	 * @return 1つ目が先なら負、同順位なら0、2つ目が先なら正
	 */
	int compare(T a, int i, T b, int j);

	/**
	 * 比較順序を反転したComparatorを返します。
	 *
	 * @return 反転したComparator
	 */
	default ObjIntComparator<T> reversed() {
		return (a, i, b, j) -> compare(b, j, a, i);
	}
}
