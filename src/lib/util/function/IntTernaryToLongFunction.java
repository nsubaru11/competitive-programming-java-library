package lib.util.function;

import java.util.*;
import java.util.function.*;

/**
 * 3つの {@code int} 値を受け取り、{@code long} 値を返す関数を表します。
 */
@FunctionalInterface
public interface IntTernaryToLongFunction {
	long applyAsLong(int a, int b, int c);

	default IntTernaryToLongFunction andThen(final LongUnaryOperator after) {
		Objects.requireNonNull(after);
		return (a, b, c) -> after.applyAsLong(applyAsLong(a, b, c));
	}
}
