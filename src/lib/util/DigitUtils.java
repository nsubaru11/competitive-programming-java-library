package lib.util;

import java.util.*;

import lib.sort.*;

/**
 * 非負整数の桁操作。digits2 は二進、digits10 は十進の桁数を返し、いずれも 0 は 1 桁です。
 * 反転・並べ替えは十進の各桁を対象とします。文字列は文字コード順に並べます。
 */
public final class DigitUtils {
	private DigitUtils() {}

	public static int digits2(int n) {
		if (n == 0) return 1;
		return 32 - Integer.numberOfLeadingZeros(n);
	}

	public static int digits2(long n) {
		if (n == 0) return 1;
		return 64 - Long.numberOfLeadingZeros(n);
	}

	public static int digits10(int n) {
		int digits = 1;
		for (; n >= 10; n /= 10) digits++;
		return digits;
	}

	public static int digits10(long n) {
		int digits = 1;
		for (; n >= 10; n /= 10) digits++;
		return digits;
	}

	public static int reverse(int n) {
		int res = 0;
		while (n > 0) {
			res = res * 10 + n % 10;
			n /= 10;
		}
		return res;
	}

	public static long reverse(long n) {
		long res = 0;
		while (n > 0) {
			res = res * 10 + n % 10;
			n /= 10;
		}
		return res;
	}

	public static int sort(final int n) {
		final long counts = digitCounts(n);
		int res = 0;
		for (int digit = 0; digit < 10; digit++) {
			int count = (int) (counts >>> (digit << 2)) & 15;
			while (count-- > 0) res = res * 10 + digit;
		}
		return res;
	}

	public static long sort(final long n) {
		final long counts = digitCounts(n);
		long res = 0;
		for (int digit = 0; digit < 10; digit++) {
			int count = (int) (counts >>> (digit * 5)) & 31;
			while (count-- > 0) res = res * 10 + digit;
		}
		return res;
	}

	public static String sort(final String s) {
		final char[] chars = s.toCharArray();
		Sorter.sort(chars);
		return new String(chars);
	}

	public static int descendingSort(final int n) {
		final long counts = digitCounts(n);
		int res = 0;
		for (int digit = 9; digit >= 0; digit--) {
			int count = (int) (counts >>> (digit << 2)) & 15;
			while (count-- > 0) res = res * 10 + digit;
		}
		return res;
	}

	public static long descendingSort(final long n) {
		final long counts = digitCounts(n);
		long res = 0;
		for (int digit = 9; digit >= 0; digit--) {
			int count = (int) (counts >>> (digit * 5)) & 31;
			while (count-- > 0) res = res * 10 + digit;
		}
		return res;
	}

	public static String descendingSort(final String s) {
		final char[] chars = s.toCharArray();
		Sorter.descendingSort(chars);
		return new String(chars);
	}

	private static long digitCounts(int n) {
		long counts = 0;
		do {
			counts += 1L << (n % 10 << 2);
			n /= 10;
		} while (n > 0);
		return counts;
	}

	private static long digitCounts(long n) {
		long counts = 0;
		do {
			counts += 1L << (n % 10 * 5);
			n /= 10;
		} while (n > 0);
		return counts;
	}
}
