package lib.util.function;

import java.util.*;

/**
 * 2つの {@code int} 値を受け取る処理を表します。
 */
@FunctionalInterface
public interface IntBinaryConsumer {
	void accept(int a, int b);

	default IntBinaryConsumer andThen(final IntBinaryConsumer after) {
		Objects.requireNonNull(after);
		return (a, b) -> {
			accept(a, b);
			after.accept(a, b);
		};
	}
}
