package lib.math;

import java.math.*;
import java.util.*;
import java.util.function.*;

/**
 * 試し割りによる素数判定と篩による計数・列挙。篩を再利用する場合は {@link PrimeTable} を使います。
 * 下限の既定値は 2 です。素数は昇順に列挙・追加します。
 */
public final class PrimeUtils {
	private PrimeUtils() {}

	public static boolean isPrime(final long n) {
		if (n <= 1) return false;
		if (n == 2 || n == 3) return true;
		if (n % 2L == 0 || n % 3L == 0) return false;
		for (long i = 5L; i * i <= n; i += 6L) {
			if (n % i == 0 || n % (i + 2L) == 0) return false;
		}
		return true;
	}

	/** 確率的素数判定。k が大きいほど精度が上がります。 */
	public static boolean isProbablePrime(final long n, final int k) {
		BigInteger a = BigInteger.valueOf(n);
		return a.isProbablePrime(k);
	}

	public static int primeCount(final int n) {
		return primeCount(2, n);
	}

	public static int primeCount(final int i, final int j) {
		final BitSet table = new BitSet(j + 1);
		int count = 0;
		if (i <= 2 && 2 <= j) count++;
		if (i <= 3 && 3 <= j) count++;
		for (int p = 4; p <= j; p += 2) table.set(p);
		for (int p = 9; p <= j; p += 6) table.set(p);
		for (int p = 5; p <= j; p += 6) {
			for (int q = p; q <= p + 2 && q <= j; q += 2) {
				if (!table.get(q)) {
					if (i <= q) count++;
					for (long k = (long) q * q; k <= j; k += (long) q + q) {
						table.set((int) k);
					}
				}
			}
		}
		return count;
	}

	public static int[] eratosthenes(final int i, final int j) {
		ArrayList<Integer> al = eratosthenes(i, j, ArrayList::new);
		int[] primeNum = new int[al.size()];
		for (int p = 0; p < al.size(); p++) {
			primeNum[p] = al.get(p);
		}
		return primeNum;
	}

	public static <T extends Collection<Integer>> T eratosthenes(final int i, final int j, final Supplier<T> supplier) {
		final T primeNum = supplier.get();
		final BitSet table = new BitSet(j + 1);
		if (i <= 2 && 2 <= j) primeNum.add(2);
		if (i <= 3 && 3 <= j) primeNum.add(3);
		for (int p = 4; p <= j; p += 2) table.set(p);
		for (int p = 9; p <= j; p += 6) table.set(p);
		for (int p = 5; p <= j; p += 6) {
			for (int q = p; q <= p + 2 && q <= j; q += 2) {
				if (!table.get(q)) {
					if (i <= q) primeNum.add(q);
					for (long k = (long) q * q; k <= j; k += (long) q + q) {
						table.set((int) k);
					}
				}
			}
		}
		return primeNum;
	}
}
