package lib.util.function;

import java.util.*;

/**
 * {@code long} 値と {@code int} 値を受け取る処理を表します。
 */
@FunctionalInterface
public interface LongIntConsumer {
	void accept(long a, int b);

	default LongIntConsumer andThen(final LongIntConsumer after) {
		Objects.requireNonNull(after);
		return (a, b) -> {
			accept(a, b);
			after.accept(a, b);
		};
	}

}
