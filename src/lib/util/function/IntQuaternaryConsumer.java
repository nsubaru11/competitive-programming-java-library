package lib.util.function;

import java.util.*;

/**
 * 4つの {@code int} 値を受け取る処理を表します。
 */
@FunctionalInterface
public interface IntQuaternaryConsumer {
	void accept(int a, int b, int c, int d);

	default IntQuaternaryConsumer andThen(final IntQuaternaryConsumer after) {
		Objects.requireNonNull(after);
		return (a, b, c, d) -> {
			accept(a, b, c, d);
			after.accept(a, b, c, d);
		};
	}
}
