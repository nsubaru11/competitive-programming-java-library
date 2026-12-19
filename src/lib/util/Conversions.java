package lib.util;

/**
 * 非負整数と10進の各桁を変換します。数字配列の要素は0～9、文字配列は {@code '0'}～{@code '9'} です。
 * <p>既定は上位桁が先です。{@code 00121} は通常は121、{@code littleEndian=true} なら下位桁が先なので12100です。
 * 数値を length 桁にするときは上位を0で埋め、収まらなければ上位桁を捨てます。121を5桁にすると順に {@code 00121}、{@code 12100} です。
 */
public final class Conversions {
	private Conversions() {}

	public static int toInt(final char[] a) {
		return toInt(a, false);
	}

	public static int toInt(final char[] a, final boolean littleEndian) {
		int res = 0;
		if (littleEndian) {
			for (int i = a.length; i-- > 0; ) res = res * 10 + a[i] - '0';
		} else {
			for (final char c : a) res = res * 10 + c - '0';
		}
		return res;
	}

	public static long toLong(final char[] a) {
		return toLong(a, false);
	}

	public static long toLong(final char[] a, final boolean littleEndian) {
		long res = 0;
		if (littleEndian) {
			for (int i = a.length; i-- > 0; ) res = res * 10 + a[i] - '0';
		} else {
			for (final char c : a) res = res * 10 + c - '0';
		}
		return res;
	}

	public static int toInt(final int[] a) {
		return toInt(a, false);
	}

	public static int toInt(final int[] a, final boolean littleEndian) {
		int res = 0;
		if (littleEndian) {
			for (int i = a.length; i-- > 0; ) res = res * 10 + a[i];
		} else {
			for (final int v : a) res = res * 10 + v;
		}
		return res;
	}

	public static long toLong(final int[] a) {
		return toLong(a, false);
	}

	public static long toLong(final int[] a, final boolean littleEndian) {
		long res = 0;
		if (littleEndian) {
			for (int i = a.length; i-- > 0; ) res = res * 10 + a[i];
		} else {
			for (final int v : a) res = res * 10 + v;
		}
		return res;
	}

	public static char[] toCharArray(final int n) {
		return toCharArray(n, DigitUtils.digits10(n));
	}

	public static char[] toCharArray(final int n, final int length) {
		return toCharArray(n, length, false);
	}

	public static char[] toCharArray(int n, final int length, final boolean littleEndian) {
		final char[] chars = new char[length];
		if (littleEndian) {
			for (int i = 0; i < length; i++) {
				chars[i] = (char) (n % 10 + '0');
				n /= 10;
			}
		} else {
			for (int i = length; i-- > 0; ) {
				chars[i] = (char) (n % 10 + '0');
				n /= 10;
			}
		}
		return chars;
	}

	public static char[] toCharArray(final long n) {
		return toCharArray(n, DigitUtils.digits10(n));
	}

	public static char[] toCharArray(final long n, final int length) {
		return toCharArray(n, length, false);
	}

	public static char[] toCharArray(long n, final int length, final boolean littleEndian) {
		final char[] chars = new char[length];
		if (littleEndian) {
			for (int i = 0; i < length; i++) {
				chars[i] = (char) (n % 10 + '0');
				n /= 10;
			}
		} else {
			for (int i = length; i-- > 0; ) {
				chars[i] = (char) (n % 10 + '0');
				n /= 10;
			}
		}
		return chars;
	}

	public static char[] toCharArray(final int[] a) {
		return toCharArray(a, false);
	}

	/** 各数字を文字に変えます。{@code littleEndian=true} なら配列の順序を反転します。 */
	public static char[] toCharArray(final int[] a, final boolean littleEndian) {
		final int len = a.length;
		final char[] chars = new char[len];
		if (littleEndian) {
			for (int i = 0; i < len; i++) chars[i] = (char) (a[len - 1 - i] + '0');
		} else {
			for (int i = 0; i < len; i++) chars[i] = (char) (a[i] + '0');
		}
		return chars;
	}

	public static int[] toIntArray(final char[] a) {
		final int len = a.length;
		final int[] res = new int[len];
		for (int i = 0; i < len; i++) res[i] = a[i] - '0';
		return res;
	}

	public static int[] toIntArray(final String s) {
		final int len = s.length();
		final int[] res = new int[len];
		for (int i = 0; i < len; i++) res[i] = s.charAt(i) - '0';
		return res;
	}
}
