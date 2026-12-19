package lib.util.function;

import java.util.*;

/**
 * 3つの {@code int} 値と1つの {@code long} 値を受け取る処理を表します。
 */
@FunctionalInterface
public interface IntTernaryLongConsumer {
	void accept(int a, int b, int c, long d);

	default IntTernaryLongConsumer andThen(final IntTernaryLongConsumer after) {
		Objects.requireNonNull(after);
		return (a, b, c, d) -> {
			accept(a, b, c, d);
			after.accept(a, b, c, d);
		};
	}
}
