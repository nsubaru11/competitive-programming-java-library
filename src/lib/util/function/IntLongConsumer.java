package lib.util.function;

import java.util.*;

/**
 * {@code int} 値と {@code long} 値を受け取る処理を表します。
 */
@FunctionalInterface
public interface IntLongConsumer {
	void accept(int a, long b);

	default IntLongConsumer andThen(final IntLongConsumer after) {
		Objects.requireNonNull(after);
		return (a, b) -> {
			accept(a, b);
			after.accept(a, b);
		};
	}

}
