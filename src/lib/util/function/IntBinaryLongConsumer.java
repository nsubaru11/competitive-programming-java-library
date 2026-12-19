package lib.util.function;

import java.util.*;

/**
 * 2つの {@code int} 値と1つの {@code long} 値を受け取る処理を表します。
 */
@FunctionalInterface
public interface IntBinaryLongConsumer {
	void accept(int a, int b, long c);

	default IntBinaryLongConsumer andThen(final IntBinaryLongConsumer after) {
		Objects.requireNonNull(after);
		return (a, b, c) -> {
			accept(a, b, c);
			after.accept(a, b, c);
		};
	}
}
