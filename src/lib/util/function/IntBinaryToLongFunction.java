package lib.util.function;

import java.util.*;
import java.util.function.*;

/**
 * 2つの {@code int} 値を受け取り、{@code long} 値を返す関数を表します。
 */
@FunctionalInterface
public interface IntBinaryToLongFunction {
	long applyAsLong(int a, int b);

	default IntBinaryToLongFunction andThen(final LongUnaryOperator after) {
		Objects.requireNonNull(after);
		return (a, b) -> after.applyAsLong(applyAsLong(a, b));
	}
}
