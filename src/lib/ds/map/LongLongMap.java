package lib.ds.map;

import java.util.concurrent.*;
import java.util.function.*;

import lib.util.function.*;

import static java.lang.Math.*;

/**
 * 線形探索法のハッシュマップ。clear は O(1)、走査はハッシュの配置順です。
 * 未登録のキーに対し、get は挿入せず defaultValue を返し、add・increment・decrement は既定値から計算します。
 * put・putIfAbsent・remove は旧値（未登録なら既定値）、他の値更新は新値を返します。
 */
public final class LongLongMap {
	private static final int DEFAULT_EXPECTED_SIZE = 1024;
	private static final long SALT64 = ThreadLocalRandom.current().nextLong();
	long[] keys, values;
	int[] stamps;
	private long defaultValue;
	private int stamp, size, capacity, resizeThreshold, mask, modCount;

	public LongLongMap() {
		this(DEFAULT_EXPECTED_SIZE, 0);
	}

	/** expectedSize 件まで再確保を避けます。 */
	public LongLongMap(final int expectedSize) {
		this(expectedSize, 0);
	}

	public LongLongMap(final int expectedSize, final long defaultValue) {
		this.defaultValue = defaultValue;
		capacity = normalizeCapacity(expectedSize);
		stamp = 1;
		resizeThreshold = capacity - (capacity >>> 2);
		mask = capacity - 1;
		keys = new long[capacity];
		values = new long[capacity];
		stamps = new int[capacity];
	}

	public LongLongMap(final LongLongMap other) {
		defaultValue = other.defaultValue;
		stamp = other.stamp;
		size = other.size;
		capacity = other.capacity;
		resizeThreshold = other.resizeThreshold;
		mask = other.mask;
		keys = other.keys.clone();
		values = other.values.clone();
		stamps = other.stamps.clone();
	}

	private static int normalizeCapacity(final int expectedSize) {
		final int required = (expectedSize * 4 + 2) / 3;
		if (required <= 16) return 16;
		int cap = required;
		if ((cap & (cap - 1)) == 0) return cap;
		cap |= cap >>> 1;
		cap |= cap >>> 2;
		cap |= cap >>> 4;
		cap |= cap >>> 8;
		cap |= cap >>> 16;
		return cap + 1;
	}

	public int size() {
		return size;
	}

	public boolean isEmpty() {
		return size == 0;
	}

	public long getDefaultValue() {
		return defaultValue;
	}

	public void setDefaultValue(final long defaultValue) {
		this.defaultValue = defaultValue;
	}

	public boolean containsKey(final long key) {
		for (int hash = hash(key); stamps[hash] == stamp; hash = (hash + 1) & mask) {
			if (keys[hash] == key) return true;
		}
		return false;
	}

	public long get(final long key) {
		return getOrDefault(key, defaultValue);
	}

	public long getOrDefault(final long key, final long defaultValue) {
		for (int hash = hash(key); stamps[hash] == stamp; hash = (hash + 1) & mask) {
			if (keys[hash] == key) return values[hash];
		}
		return defaultValue;
	}

	public long put(final long key, final long value) {
		int hash = hash(key);
		for (; stamps[hash] == stamp; hash = (hash + 1) & mask) {
			if (keys[hash] == key) {
				final long old = values[hash];
				values[hash] = value;
				return old;
			}
		}
		if (size >= resizeThreshold) {
			resize();
			hash = hash(key);
			while (stamps[hash] == stamp) hash = (hash + 1) & mask;
		}
		stamps[hash] = stamp;
		keys[hash] = key;
		size++;
		modCount++;
		values[hash] = value;
		return defaultValue;
	}

	public long putIfAbsent(final long key, final long value) {
		int hash = hash(key);
		for (; stamps[hash] == stamp; hash = (hash + 1) & mask) {
			if (keys[hash] == key) return values[hash];
		}
		if (size >= resizeThreshold) {
			resize();
			hash = hash(key);
			while (stamps[hash] == stamp) hash = (hash + 1) & mask;
		}
		stamps[hash] = stamp;
		keys[hash] = key;
		size++;
		modCount++;
		values[hash] = value;
		return defaultValue;
	}

	/** 未登録なら f(key) を挿入します。f がマップを変更した場合はキーを再検索します。 */
	public long computeIfAbsent(final long key, final LongUnaryOperator f) {
		int hash = hash(key);
		for (; stamps[hash] == stamp; hash = (hash + 1) & mask) {
			if (keys[hash] == key) return values[hash];
		}
		final int expectedModCount = modCount;
		final long value = f.applyAsLong(key);
		if (modCount != expectedModCount) {
			putIfAbsent(key, value);
			return get(key);
		}
		if (size >= resizeThreshold) {
			resize();
			hash = hash(key);
			while (stamps[hash] == stamp) hash = (hash + 1) & mask;
		}
		stamps[hash] = stamp;
		keys[hash] = key;
		size++;
		modCount++;
		return values[hash] = value;
	}

	public long remove(final long key) {
		for (int hash = hash(key); stamps[hash] == stamp; hash = (hash + 1) & mask) {
			if (keys[hash] != key) continue;
			final long old = values[hash];
			int hole = hash;
			for (int next = (hole + 1) & mask; stamps[next] == stamp; next = (next + 1) & mask) {
				final int home = hash(keys[next]);
				if (((next - home) & mask) >= ((next - hole) & mask)) {
					keys[hole] = keys[next];
					values[hole] = values[next];
					hole = next;
				}
			}
			stamps[hole] = 0;
			size--;
			modCount++;
			return old;
		}
		return defaultValue;
	}

	public long increment(final long key) {
		return addOrDefault(key, 1, defaultValue + 1);
	}

	public long decrement(final long key) {
		return addOrDefault(key, -1, defaultValue - 1);
	}

	public long add(final long key, final long delta) {
		return addOrDefault(key, delta, defaultValue + delta);
	}

	/** 登録済みなら delta を加え、未登録なら absentValue を挿入します。 */
	public long addOrDefault(final long key, final long delta, final long absentValue) {
		int hash = hash(key);
		for (; stamps[hash] == stamp; hash = (hash + 1) & mask) {
			if (keys[hash] == key) return values[hash] += delta;
		}
		if (size >= resizeThreshold) {
			resize();
			hash = hash(key);
			while (stamps[hash] == stamp) hash = (hash + 1) & mask;
		}
		stamps[hash] = stamp;
		keys[hash] = key;
		size++;
		modCount++;
		return values[hash] = absentValue;
	}

	public long mergeMin(final long key, final long value) {
		int hash = hash(key);
		for (; stamps[hash] == stamp; hash = (hash + 1) & mask) {
			if (keys[hash] == key) return values[hash] = min(values[hash], value);
		}
		if (size >= resizeThreshold) {
			resize();
			hash = hash(key);
			while (stamps[hash] == stamp) hash = (hash + 1) & mask;
		}
		stamps[hash] = stamp;
		keys[hash] = key;
		size++;
		modCount++;
		return values[hash] = value;
	}

	public long mergeMax(final long key, final long value) {
		int hash = hash(key);
		for (; stamps[hash] == stamp; hash = (hash + 1) & mask) {
			if (keys[hash] == key) return values[hash] = max(values[hash], value);
		}
		if (size >= resizeThreshold) {
			resize();
			hash = hash(key);
			while (stamps[hash] == stamp) hash = (hash + 1) & mask;
		}
		stamps[hash] = stamp;
		keys[hash] = key;
		size++;
		modCount++;
		return values[hash] = value;
	}

	/** 登録済みなら f(旧値, value)、未登録なら value を格納します。 */
	public long merge(final long key, final long value, final LongBinaryOperator f) {
		int hash = hash(key);
		for (; stamps[hash] == stamp; hash = (hash + 1) & mask) {
			if (keys[hash] == key) return values[hash] = f.applyAsLong(values[hash], value);
		}
		if (size >= resizeThreshold) {
			resize();
			hash = hash(key);
			while (stamps[hash] == stamp) hash = (hash + 1) & mask;
		}
		stamps[hash] = stamp;
		keys[hash] = key;
		size++;
		modCount++;
		return values[hash] = value;
	}

	public void clear() {
		size = 0;
		stamp++;
		modCount++;
	}

	public long[] keys() {
		final long[] res = new long[size];
		for (int i = 0, idx = 0; i < capacity; i++) {
			if (stamps[i] != stamp) continue;
			res[idx++] = keys[i];
		}
		return res;
	}

	public long[] values() {
		final long[] res = new long[size];
		for (int i = 0, idx = 0; i < capacity; i++) {
			if (stamps[i] != stamp) continue;
			res[idx++] = values[i];
		}
		return res;
	}

	/** キーを第 0 行、値を第 1 行に並べます。 */
	public long[][] entries() {
		final long[][] res = new long[2][size];
		for (int i = 0, idx = 0; i < capacity; i++) {
			if (stamps[i] != stamp) continue;
			res[0][idx] = keys[i];
			res[1][idx] = values[i];
			idx++;
		}
		return res;
	}

	public void forEach(final LongBinaryConsumer action) {
		for (int i = 0; i < capacity; i++) {
			if (stamps[i] != stamp) continue;
			action.accept(keys[i], values[i]);
		}
	}

	public void forEachKey(final LongConsumer action) {
		for (int i = 0; i < capacity; i++) {
			if (stamps[i] != stamp) continue;
			action.accept(keys[i]);
		}
	}

	public void forEachValue(final LongConsumer action) {
		for (int i = 0; i < capacity; i++) {
			if (stamps[i] != stamp) continue;
			action.accept(values[i]);
		}
	}

	public long reduce(final long identity, final EntryToLongAccumulator accumulator) {
		long res = identity;
		for (int i = 0; i < capacity; i++) {
			if (stamps[i] != stamp) continue;
			res = accumulator.apply(res, keys[i], values[i]);
		}
		return res;
	}

	public long reduceKeys(final long identity, final LongBinaryOperator accumulator) {
		long res = identity;
		for (int i = 0; i < capacity; i++) {
			if (stamps[i] != stamp) continue;
			res = accumulator.applyAsLong(res, keys[i]);
		}
		return res;
	}

	public long reduceValues(final long identity, final LongBinaryOperator accumulator) {
		long res = identity;
		for (int i = 0; i < capacity; i++) {
			if (stamps[i] != stamp) continue;
			res = accumulator.applyAsLong(res, values[i]);
		}
		return res;
	}

	int currentStamp() {
		return stamp;
	}

	private void resize() {
		final int oldCapacity = capacity;
		final long[] oldKeys = keys, oldValues = values;
		final int[] oldStamps = stamps;
		capacity <<= 1;
		resizeThreshold = capacity - (capacity >>> 2);
		keys = new long[capacity];
		values = new long[capacity];
		stamps = new int[capacity];
		mask = capacity - 1;
		for (int i = 0; i < oldCapacity; i++) {
			if (oldStamps[i] != stamp) continue;
			final long key = oldKeys[i];
			int hash = hash(key);
			while (stamps[hash] == stamp) hash = (hash + 1) & mask;
			stamps[hash] = stamp;
			keys[hash] = key;
			values[hash] = oldValues[i];
		}
	}

	private int hash(final long key) {
		long h = key ^ SALT64;
		h ^= h >>> 33;
		h *= 0xff51afd7ed558ccdL;
		h ^= h >>> 33;
		return (int) h & mask;
	}

	/** 累積値とエントリから次の累積値を求めます。 */
	public interface EntryToLongAccumulator {
		long apply(long accumulator, long key, long value);
	}
}
