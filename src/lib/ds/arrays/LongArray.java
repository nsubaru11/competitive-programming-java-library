package lib.ds.arrays;

import java.util.*;

import lib.ds.*;

/** 0 始まりの配列参照。範囲外の get は実装に依存し、空の getFirst・getLast は NoSuchElementException を投げます。OrDefault 系は範囲外や空のとき既定値を返します。 */
public interface LongArray extends LongCollection {

	long get(int i);

	default long getOrDefault(final int i, final long defaultValue) {
		return 0 <= i && i < size() ? get(i) : defaultValue;
	}

	default long getFirst() {
		if (isEmpty()) throw new NoSuchElementException();
		return get(0);
	}

	default long getFirstOrDefault(final long defaultValue) {
		return getOrDefault(0, defaultValue);
	}

	default long getLast() {
		if (isEmpty()) throw new NoSuchElementException();
		return get(size() - 1);
	}

	default long getLastOrDefault(final long defaultValue) {
		return getOrDefault(size() - 1, defaultValue);
	}

	default int indexOf(final long v) {
		for (int i = 0, n = size(); i < n; i++) {
			if (get(i) == v) return i;
		}
		return -1;
	}

	default int lastIndexOf(final long v) {
		for (int i = size() - 1; i >= 0; i--) {
			if (get(i) == v) return i;
		}
		return -1;
	}

	default Spliterator.OfLong spliterator() {
		return Spliterators.spliterator(iterator(), size(), Spliterator.ORDERED);
	}
}
