package lib.math;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

import static java.util.Arrays.*;

/**
 * 構築上限以下の素数をエラトステネスの篩で求め、昇順に保持します。{@code get} の添字は0始まりです。
 * <p>近傍検索は該当する素数がなければ -1 を返します。判定・計数・検索の引数は上限以下、{@code higherPrime} は上限未満とします。
 * <p>素因数分解には元の値の平方根以上の上限が必要です。
 * {@code primeFactors} は重複を含めて昇順に列挙し、{@code uniquePrimeFactorCount} は異なる素因数だけを数えます。
 * {@code primeFactors2D} は0行目に昇順の素因数、1行目に指数を格納します。Map 版のキーは素因数、値は指数です。
 * {@code n <= 1} の素因数は0個です。コレクションの反復順と重複の扱いは指定した型に従います。
 */
public final class PrimeTable implements Iterable<Long> {
	private final long limitValue;
	private final long[] oddBits;
	private long[] primes;
	private int primeCount;

	public PrimeTable(final long n) {
		primeCount = 0;
		limitValue = n;
		oddBits = new long[(int) (((n >>> 1) + 63) >>> 6) + 1];
		sieve(n);
	}

	public long getLimitValue() {
		return limitValue;
	}

	public int getPrimeCount() {
		return primeCount;
	}

	public boolean isPrime(final long n) {
		if (limitValue < n) throw new IllegalArgumentException();
		if (n <= 1) return false;
		if ((n & 1) == 0) return n == 2;
		if (n % 3 == 0) return n == 3;
		return isNotCompositeOdd(n);
	}

	public int countPrimesUpTo(final long n) {
		if (limitValue < n) throw new IllegalArgumentException();
		int index = binarySearch(primes, n);
		return index < 0 ? ~index : index + 1;
	}

	/** n 以上で最小の素数を返します。 */
	public long ceilingPrime(final long n) {
		if (limitValue < n) throw new IllegalArgumentException();
		int index = binarySearch(primes, n);
		index = index < 0 ? ~index : index;
		return index >= primeCount ? -1 : primes[index];
	}

	/** n より大きい最小の素数を返します。 */
	public long higherPrime(final long n) {
		return ceilingPrime(n + 1);
	}

	/** n 以下で最大の素数を返します。 */
	public long floorPrime(final long n) {
		if (limitValue < n) throw new IllegalArgumentException();
		int index = binarySearch(primes, n);
		index = index < 0 ? ~index - 1 : index;
		return index < 0 ? -1 : primes[index];
	}

	/** n より小さい最大の素数を返します。 */
	public long lowerPrime(final long n) {
		return floorPrime(n - 1);
	}

	public long get(final int i) {
		return primes[i];
	}

	public int uniquePrimeFactorCount(long n) {
		if (n <= 1) return 0;
		int count = 0;
		for (int i = 0; i < this.primeCount && n > 1; i++) {
			final long pi = primes[i];
			if (pi * pi > n) break;
			int e = 0;
			for (; n % pi == 0; n /= pi, e++) ;
			if (e > 0) count++;
		}
		return n > 1 ? count + 1 : count;
	}

	/** 素因数を重複込みで数えます。 */
	public int primeFactorCount(long n) {
		if (n <= 1) return 0;
		int count = 0;
		for (int i = 0; i < primeCount && n > 1; i++) {
			final long pi = primes[i];
			if (pi * pi > n) break;
			for (; n % pi == 0; n /= pi, count++) ;
		}
		return n > 1 ? count + 1 : count;
	}

	public int[] primeFactors(int n) {
		if (n <= 1) return new int[0];
		final int[] factors = new int[32];
		int size = 0;
		for (int i = 0; i < primeCount && n > 1; i++) {
			final int pi = (int) primes[i];
			if (pi * pi > n) break;
			for (; n % pi == 0; n /= pi) factors[size++] = pi;
		}
		if (n > 1) factors[size++] = n;
		return copyOf(factors, size);
	}

	public long[] primeFactors(long n) {
		if (n <= 1) return new long[0];
		final long[] factors = new long[64];
		int size = 0;
		for (int i = 0; i < primeCount && n > 1; i++) {
			final long pi = primes[i];
			if (pi * pi > n) break;
			for (; n % pi == 0; n /= pi) factors[size++] = pi;
		}
		if (n > 1) factors[size++] = n;
		return copyOf(factors, size);
	}

	public <T extends Collection<Integer>> T primeFactors(int n, final Supplier<T> supplier) {
		final T factors = supplier.get();
		if (n <= 1) return factors;
		for (int i = 0; i < primeCount && n > 1; i++) {
			final int pi = (int) primes[i];
			if (pi * pi > n) break;
			for (; n % pi == 0; n /= pi) factors.add(pi);
		}
		if (n > 1) factors.add(n);
		return factors;
	}

	public <T extends Collection<Long>> T primeFactors(long n, final Supplier<T> supplier) {
		final T factors = supplier.get();
		if (n <= 1) return factors;
		for (int i = 0; i < primeCount && n > 1; i++) {
			final long pi = primes[i];
			if (pi * pi > n) break;
			for (; n % pi == 0; n /= pi) factors.add(pi);
		}
		if (n > 1) factors.add(n);
		return factors;
	}

	public int[][] primeFactors2D(int n) {
		if (n <= 1) return new int[2][0];
		final int[][] res = new int[2][10];
		int size = 0;
		for (int i = 0; i < primeCount && n > 1; i++) {
			final int pi = (int) primes[i];
			if (pi * pi > n) break;
			int e = 0;
			for (; n % pi == 0; n /= pi, e++) ;
			if (e > 0) {
				res[0][size] = pi;
				res[1][size++] = e;
			}
		}
		if (n > 1) {
			res[0][size] = n;
			res[1][size++] = 1;
		}
		return size == res[0].length ? res : new int[][]{copyOf(res[0], size), copyOf(res[1], size)};
	}

	public long[][] primeFactors2D(long n) {
		if (n <= 1) return new long[2][0];
		final long[][] res = new long[2][16];
		int size = 0;
		for (int i = 0; i < primeCount && n > 1; i++) {
			final long pi = primes[i];
			if (pi * pi > n) break;
			int e = 0;
			for (; n % pi == 0; n /= pi, e++) ;
			if (e > 0) {
				res[0][size] = pi;
				res[1][size++] = e;
			}
		}
		if (n > 1) {
			res[0][size] = n;
			res[1][size++] = 1;
		}
		return size == res[0].length ? res : new long[][]{copyOf(res[0], size), copyOf(res[1], size)};
	}

	public <T extends Map<Integer, Integer>> T primeFactorsMap(int n, final Supplier<T> supplier) {
		final T factors = supplier.get();
		if (n <= 1) return factors;
		for (int i = 0; i < primeCount && n > 1; i++) {
			final int pi = (int) primes[i];
			if (pi * pi > n) break;
			int e = 0;
			for (; n % pi == 0; n /= pi, e++) ;
			if (e > 0) factors.put(pi, e);
		}
		if (n > 1) factors.put(n, 1);
		return factors;
	}

	public <T extends Map<Long, Integer>> T primeFactorsMap(long n, final Supplier<T> supplier) {
		final T factors = supplier.get();
		if (n <= 1) return factors;
		for (int i = 0; i < primeCount && n > 1; i++) {
			final long pi = primes[i];
			if (pi * pi > n) break;
			int e = 0;
			for (; n % pi == 0; n /= pi, e++) ;
			if (e > 0) factors.put(pi, e);
		}
		if (n > 1) factors.put(n, 1);
		return factors;
	}

	public PrimitiveIterator.OfLong iterator() {
		return new PrimitiveIterator.OfLong() {
			private int index = 0;

			public boolean hasNext() {
				return index < primeCount;
			}

			public long nextLong() {
				if (!hasNext()) throw new NoSuchElementException();
				return primes[index++];
			}
		};
	}

	public LongStream stream() {
		return Arrays.stream(primes);
	}

	private void sieve(final long n) {
		int estimatedCapacity = n < 20 ? 10 : (int) (1.05 * n / (Math.log(n) - 1.0));
		primes = new long[estimatedCapacity];
		final long sqrtN = (long) Math.sqrt(n);

		if (2 <= n) primes[primeCount++] = 2;
		if (3 <= n) primes[primeCount++] = 3;

		for (long i = 5; i <= n; i += 6) {
			if (isNotCompositeOdd(i)) {
				primes[primeCount++] = i;
				if (i <= sqrtN) {
					final long stepI = i * 6;
					final long deltaI = i * 2;
					for (long k = i * i; k <= n; k += stepI) {
						setCompositeOdd(k);
						long k2 = k + deltaI;
						if (k2 > n) break;
						setCompositeOdd(k2);
					}
				}
			}
			final long j = i + 2;
			if (j > n) break;
			if (isNotCompositeOdd(j)) {
				primes[primeCount++] = j;
				if (j <= sqrtN) {
					final long stepJ = j * 6;
					final long deltaJ = j * 2;
					for (long k = j * j - deltaJ; k <= n; k += stepJ) {
						setCompositeOdd(k);
						long k2 = k + deltaJ;
						if (k2 > n) break;
						setCompositeOdd(k2);
					}
				}
			}
		}
		primes = copyOf(primes, primeCount);
	}

	private int bitIndex(final long n) {
		return (int) (n >>> 7);
	}

	private long bitMask(final long n) {
		return 1L << ((n >>> 1) & 63);
	}

	private void setCompositeOdd(final long n) {
		oddBits[bitIndex(n)] |= bitMask(n);
	}

	private boolean isNotCompositeOdd(final long n) {
		return (oddBits[bitIndex(n)] & bitMask(n)) == 0;
	}
}
