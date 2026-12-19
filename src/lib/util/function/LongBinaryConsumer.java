package lib.util.function;

import java.util.*;

/**
 * 2つの {@code long} 値を受け取る処理を表します。
 */
@FunctionalInterface
public interface LongBinaryConsumer {
	void accept(long a, long b);

	default LongBinaryConsumer andThen(final LongBinaryConsumer after) {
		Objects.requireNonNull(after);
		return (a, b) -> {
			accept(a, b);
			after.accept(a, b);
		};
	}
}
