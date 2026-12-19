package lib.ds;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * プリミティブ値の読み取り用コレクション。走査順は実装に依存し、走査中は要素数と順序を固定します。
 * 既定の contains は線形探索、spliterator は SIZED・SUBSIZED のみを指定し、intStream は逐次実行です。
 * toList は変更不可のリスト、toArray は独立した配列を走査順で返します。
 */
public interface IntCollection extends Iterable<Integer> {

	int size();

	PrimitiveIterator.OfInt iterator();

	default boolean isEmpty() {
		return size() == 0;
	}

	default boolean contains(final int v) {
		for (final PrimitiveIterator.OfInt it = iterator(); it.hasNext(); ) {
			if (it.nextInt() == v) return true;
		}
		return false;
	}

	default void forEachInt(final IntConsumer action) {
		iterator().forEachRemaining(action);
	}

	default Spliterator.OfInt spliterator() {
		return Spliterators.spliterator(iterator(), size(), 0);
	}

	default IntStream intStream() {
		return StreamSupport.intStream(spliterator(), false);
	}

	default List<Integer> toList() {
		return intStream().boxed().toList();
	}

	default int[] toArray() {
		final int len = size();
		final int[] a = new int[len];
		final PrimitiveIterator.OfInt it = iterator();
		for (int i = 0; i < len; i++) a[i] = it.nextInt();
		return a;
	}
}
