package lib.util.function;

/**
 * 3つの {@code int} 値を受け取り、{@code int} 値を返す演算を表します。
 */
@FunctionalInterface
public interface IntTernaryOperator {
	int applyAsInt(int a, int b, int c);
}
