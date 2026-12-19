package lib.math;

import java.util.*;
import java.util.function.*;

/**
 * 素因数分解と正の約数の列挙を行います。
 * <p>{@code primeFactors} は重複を含めて昇順に列挙し、{@code uniquePrimeFactorCount} は異なる素因数だけを数えます。
 * {@code primeFactors2D} は0行目に昇順の素因数、1行目に指数を格納します。Map 版のキーは素因数、値は指数です。
 * {@code n <= 1} の素因数は0個です。コレクションの反復順と重複の扱いは指定した型に従います。
 * <p>{@code divisors} は正の整数の約数を昇順に列挙します。{@code divisorCount} は {@code n <= 0} で0を返します。
 */
public final class FactorUtils {
	private FactorUtils() {}

	// region <prime factorize>

	public static int uniquePrimeFactorCount(long n) {
		if (n <= 1) return 0;
		int cnt = 0, e = 0;
		for (; n % 2 == 0; n /= 2, e++) ;
		if (e > 0) cnt++;
		e = 0;
		for (; n % 3 == 0; n /= 3, e++) ;
		if (e > 0) cnt++;
		for (long i = 5, j = 7; i * i <= n; i += 6, j += 6) {
			e = 0;
			for (; n % i == 0; n /= i, e++) ;
			if (e > 0) cnt++;
			if (j * j > n) break;
			e = 0;
			for (; n % j == 0; n /= j, e++) ;
			if (e > 0) cnt++;
		}
		return n > 1 ? cnt + 1 : cnt;
	}

	/** 素因数を重複込みで数えます。 */
	public static int primeFactorCount(long n) {
		if (n <= 1) return 0;
		int cnt = 0;
		for (; n % 2 == 0; n /= 2, cnt++) ;
		for (; n % 3 == 0; n /= 3, cnt++) ;
		for (long i = 5, j = 7; i * i <= n; i += 6, j += 6) {
			for (; n % i == 0; n /= i, cnt++) ;
			if (j * j > n) break;
			for (; n % j == 0; n /= j, cnt++) ;
		}
		return n > 1 ? cnt + 1 : cnt;
	}

	public static int[] primeFactors(final int n) {
		if (n <= 1) return new int[0];
		final List<Integer> factors = primeFactors(n, () -> new ArrayList<Integer>(32));
		final int size = factors.size();
		final int[] res = new int[size];
		for (int i = 0; i < size; i++) res[i] = factors.get(i);
		return res;
	}

	public static long[] primeFactors(final long n) {
		if (n <= 1) return new long[0];
		final List<Long> factors = primeFactors(n, () -> new ArrayList<>(32));
		final int size = factors.size();
		final long[] res = new long[size];
		for (int i = 0; i < size; i++) res[i] = factors.get(i);
		return res;
	}

	public static <T extends Collection<Integer>> T primeFactors(int n, final Supplier<T> supplier) {
		final T factors = supplier.get();
		if (n <= 1) return factors;
		for (; n % 2 == 0; n /= 2) factors.add(2);
		for (; n % 3 == 0; n /= 3) factors.add(3);
		for (int i = 5, j = 7; i * i <= n; i += 6, j += 6) {
			for (; n % i == 0; n /= i) factors.add(i);
			if (j * j > n) break;
			for (; n % j == 0; n /= j) factors.add(j);
		}
		if (n > 1) factors.add(n);
		return factors;
	}

	public static <T extends Collection<Long>> T primeFactors(long n, final Supplier<T> supplier) {
		final T factors = supplier.get();
		if (n <= 1) return factors;
		for (; n % 2 == 0; n /= 2) factors.add(2L);
		for (; n % 3 == 0; n /= 3) factors.add(3L);
		for (long i = 5, j = 7; i * i <= n; i += 6, j += 6) {
			for (; n % i == 0; n /= i) factors.add(i);
			if (j * j > n) break;
			for (; n % j == 0; n /= j) factors.add(j);
		}
		if (n > 1) factors.add(n);
		return factors;
	}

	public static int[][] primeFactors2D(int n) {
		if (n <= 1) return new int[2][0];
		final int count = uniquePrimeFactorCount(n);
		final int[][] res = new int[2][count];
		int idx = 0, e = 0;
		for (; n % 2 == 0; n /= 2, e++) ;
		if (e > 0) {
			res[0][idx] = 2;
			res[1][idx++] = e;
		}
		e = 0;
		for (; n % 3 == 0; n /= 3, e++) ;
		if (e > 0) {
			res[0][idx] = 3;
			res[1][idx++] = e;
		}
		for (int i = 5, j = 7; i * i <= n; i += 6, j += 6) {
			e = 0;
			for (; n % i == 0; n /= i, e++) ;
			if (e > 0) {
				res[0][idx] = i;
				res[1][idx++] = e;
			}
			if (j * j > n) break;
			e = 0;
			for (; n % j == 0; n /= j, e++) ;
			if (e > 0) {
				res[0][idx] = j;
				res[1][idx++] = e;
			}
		}
		if (n > 1) {
			res[0][idx] = n;
			res[1][idx] = 1;
		}
		return res;
	}

	public static long[][] primeFactors2D(long n) {
		if (n <= 1) return new long[2][0];
		final int count = uniquePrimeFactorCount(n);
		final long[][] res = new long[2][count];
		int idx = 0, e = 0;
		for (; n % 2 == 0; n /= 2, e++) ;
		if (e > 0) {
			res[0][idx] = 2;
			res[1][idx++] = e;
		}
		e = 0;
		for (; n % 3 == 0; n /= 3, e++) ;
		if (e > 0) {
			res[0][idx] = 3;
			res[1][idx++] = e;
		}
		for (long i = 5, j = 7; i * i <= n; i += 6, j += 6) {
			e = 0;
			for (; n % i == 0; n /= i, e++) ;
			if (e > 0) {
				res[0][idx] = i;
				res[1][idx++] = e;
			}
			if (j * j > n) break;
			e = 0;
			for (; n % j == 0; n /= j, e++) ;
			if (e > 0) {
				res[0][idx] = j;
				res[1][idx++] = e;
			}
		}
		if (n > 1) {
			res[0][idx] = n;
			res[1][idx] = 1;
		}
		return res;
	}

	public static <T extends Map<Long, Integer>> T primeFactorsMap(long n, final Supplier<T> supplier) {
		final T factors = supplier.get();
		if (n <= 1) return factors;
		int e = 0;
		for (; n % 2 == 0; n /= 2, e++) ;
		if (e > 0) factors.put(2L, e);
		e = 0;
		for (; n % 3 == 0; n /= 3, e++) ;
		if (e > 0) factors.put(3L, e);
		for (long i = 5, j = 7; i * i <= n; i += 6, j += 6) {
			e = 0;
			for (; n % i == 0; n /= i, e++) ;
			if (e > 0) factors.put(i, e);
			if (j * j > n) break;
			e = 0;
			for (; n % j == 0; n /= j, e++) ;
			if (e > 0) factors.put(j, e);
		}
		if (n > 1) factors.put(n, 1);
		return factors;
	}

	public static <T extends Map<Integer, Integer>> T primeFactorsMap(int n, final Supplier<T> supplier) {
		final T factors = supplier.get();
		if (n <= 1) return factors;
		int e = 0;
		for (; n % 2 == 0; n /= 2, e++) ;
		if (e > 0) factors.put(2, e);
		e = 0;
		for (; n % 3 == 0; n /= 3, e++) ;
		if (e > 0) factors.put(3, e);
		for (int i = 5, j = 7; i * i <= n; i += 6, j += 6) {
			e = 0;
			for (; n % i == 0; n /= i, e++) ;
			if (e > 0) factors.put(i, e);
			if (j * j > n) break;
			e = 0;
			for (; n % j == 0; n /= j, e++) ;
			if (e > 0) factors.put(j, e);
		}
		if (n > 1) factors.put(n, 1);
		return factors;
	}
	// endregion

	// region <divisors>

	public static int divisorCount(final long n) {
		int cnt = 0;
		long p = 1;
		for (; p * p < n; p++) {
			if (n % p == 0) cnt += 2;
		}
		if (p * p == n) cnt++;
		return cnt;
	}

	public static int[] divisors(final int n) {
		final ArrayList<Integer> values = divisorsInner(n);
		int[] divisors = new int[values.size()];
		for (int i = 0; i < values.size(); i++) {
			divisors[i] = values.get(i);
		}
		return divisors;
	}

	public static long[] divisors(final long n) {
		final ArrayList<Long> values = divisorsInner(n);
		long[] divisors = new long[values.size()];
		for (int i = 0; i < values.size(); i++) {
			divisors[i] = values.get(i);
		}
		return divisors;
	}

	public static <T extends Collection<Integer>> T divisors(final int n, final Supplier<T> supplier) {
		final T collection = supplier.get();
		collection.addAll(divisorsInner(n));
		return collection;
	}

	public static <T extends Collection<Long>> T divisors(final long n, final Supplier<T> supplier) {
		final T collection = supplier.get();
		collection.addAll(divisorsInner(n));
		return collection;
	}

	private static ArrayList<Integer> divisorsInner(final int n) {
		final ArrayList<Integer> lo = new ArrayList<>(32), hi = new ArrayList<>(32);
		int p = 1;
		for (; p * p < n; p++) {
			if (n % p == 0) {
				lo.add(p);
				hi.add(n / p);
			}
		}
		if (p * p == n) lo.add(p);
		for (int i = hi.size() - 1; i >= 0; i--) lo.add(hi.get(i));
		return lo;
	}

	private static ArrayList<Long> divisorsInner(final long n) {
		final ArrayList<Long> lo = new ArrayList<>(32), hi = new ArrayList<>(32);
		long p = 1;
		for (; p * p < n; p++) {
			if (n % p == 0) {
				lo.add(p);
				hi.add(n / p);
			}
		}
		if (p * p == n) lo.add(p);
		for (int i = hi.size() - 1; i >= 0; i--) lo.add(hi.get(i));
		return lo;
	}
	// endregion
}
