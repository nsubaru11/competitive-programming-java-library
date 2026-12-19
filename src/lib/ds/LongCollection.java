package lib.ds;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * プリミティブ値の読み取り用コレクション。走査順は実装に依存し、走査中は要素数と順序を固定します。
 * 既定の contains は線形探索、spliterator は SIZED・SUBSIZED のみを指定し、longStream は逐次実行です。
 * toList は変更不可のリスト、toArray は独立した配列を走査順で返します。
 */
public interface LongCollection extends Iterable<Long> {

	int size();

	PrimitiveIterator.OfLong iterator();

	default boolean isEmpty() {
		return size() == 0;
	}

	default boolean contains(final long v) {
		for (final PrimitiveIterator.OfLong it = iterator(); it.hasNext(); ) {
			if (it.nextLong() == v) return true;
		}
		return false;
	}

	default void forEachLong(final LongConsumer action) {
		iterator().forEachRemaining(action);
	}

	default Spliterator.OfLong spliterator() {
		return Spliterators.spliterator(iterator(), size(), 0);
	}

	default LongStream longStream() {
		return StreamSupport.longStream(spliterator(), false);
	}

	default List<Long> toList() {
		return longStream().boxed().toList();
	}

	default long[] toArray() {
		final int len = size();
		final long[] a = new long[len];
		final PrimitiveIterator.OfLong it = iterator();
		for (int i = 0; i < len; i++) a[i] = it.nextLong();
		return a;
	}
}
