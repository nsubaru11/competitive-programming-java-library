package lib.math;

import java.util.*;

/** 整数の性質を判定します。 */
public final class NumberPredicates {
	private NumberPredicates() {}

	public static boolean isPerfectNumber(long n) {
		if (n <= 1) return false;
		long sum = 1;
		for (long i = 2; i * i <= n; i++) {
			if (n % i == 0) {
				sum += i;
				if (i * i != n) {
					sum += n / i;
				}
			}
		}
		return sum == n;
	}

	public static boolean isPalindrome(long n) {
		if (n < 0) return false;
		long original = n;
		long reversed = 0;
		while (n > 0) {
			reversed = reversed * 10 + n % 10;
			n /= 10;
		}
		return original == reversed;
	}

	/** 対象は {@code 0 <= n <= 1_358_187_913} です。 */
	public static boolean isFibonacci(long n) {
		return MathUtils.isSquare(5 * n * n + 4) || MathUtils.isSquare(5 * n * n - 4);
	}

	public static boolean isArmstrong(long n) {
		if (n < 0) return false;
		long original = n;
		int digits = 0;
		long tmp = n;
		while (tmp > 0) {
			digits++;
			tmp /= 10;
		}
		long sum = 0;
		while (n > 0) {
			sum += MathUtils.pow(n % 10, digits);
			n /= 10;
		}
		return sum == original;
	}

	public static boolean isHappyNumber(long n) {
		if (n <= 0) return false;
		Set<Long> seen = new HashSet<>();
		while (n != 1 && !seen.contains(n)) {
			seen.add(n);
			long sum = 0;
			while (n > 0) {
				sum += (n % 10) * (n % 10);
				n /= 10;
			}
			n = sum;
		}
		return n == 1;
	}
}
