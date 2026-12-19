package lib.util.function;

import java.util.*;

/**
 * 3つの {@code int} 値を受け取る処理を表します。
 */
@FunctionalInterface
public interface IntTernaryConsumer {
	void accept(int a, int b, int c);

	default IntTernaryConsumer andThen(final IntTernaryConsumer after) {
		Objects.requireNonNull(after);
		return (a, b, c) -> {
			accept(a, b, c);
			after.accept(a, b, c);
		};
	}
}
