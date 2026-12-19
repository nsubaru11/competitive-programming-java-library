package lib.util;

import java.math.*;

/**
 * 数値や配列を文字列に変換します。要素の区切りは既定で半角空白です。
 * {@code joinLines} は空行と最終行を含む各行の末尾に行区切り（既定は LF）を付けます。
 */
public final class FormatUtils {
	private static final long[] POW10 = {1, 10, 100, 1_000, 10_000, 100_000, 1_000_000, 10_000_000, 100_000_000, 1_000_000_000, 10_000_000_000L, 100_000_000_000L, 1_000_000_000_000L, 10_000_000_000_000L, 100_000_000_000_000L, 1_000_000_000_000_000L, 10_000_000_000_000_000L, 100_000_000_000_000_000L, 1_000_000_000_000_000_000L};

	private FormatUtils() {}

	// region join

	public static String join(final int[] a) {
		return join(a, " ");
	}

	public static String join(final int[] a, final String delimiter) {
		final int len = a.length;
		if (len == 0) return "";
		final StringBuilder sb = new StringBuilder(len * 11 + delimiter.length() * (len - 1));
		sb.append(a[0]);
		for (int i = 1; i < len; i++) sb.append(delimiter).append(a[i]);
		return sb.toString();
	}

	public static String join(final long[] a) {
		return join(a, " ");
	}

	public static String join(final long[] a, final String delimiter) {
		final int len = a.length;
		if (len == 0) return "";
		final StringBuilder sb = new StringBuilder(len * 20 + delimiter.length() * (len - 1));
		sb.append(a[0]);
		for (int i = 1; i < len; i++) sb.append(delimiter).append(a[i]);
		return sb.toString();
	}

	public static String joinLines(final int[][] a) {
		return joinLines(a, " ", "\n");
	}

	public static String joinLines(final int[][] a, final String delimiter) {
		return joinLines(a, delimiter, "\n");
	}

	public static String joinLines(final int[][] a, final String delimiter, final String lineDelimiter) {
		final StringBuilder sb = new StringBuilder();
		for (final int[] row : a) {
			if (row.length > 0) {
				sb.append(row[0]);
				for (int i = 1; i < row.length; i++) sb.append(delimiter).append(row[i]);
			}
			sb.append(lineDelimiter);
		}
		return sb.toString();
	}

	public static String joinLines(final long[][] a) {
		return joinLines(a, " ", "\n");
	}

	public static String joinLines(final long[][] a, final String delimiter) {
		return joinLines(a, delimiter, "\n");
	}

	public static String joinLines(final long[][] a, final String delimiter, final String lineDelimiter) {
		final StringBuilder sb = new StringBuilder();
		for (final long[] row : a) {
			if (row.length > 0) {
				sb.append(row[0]);
				for (int i = 1; i < row.length; i++) sb.append(delimiter).append(row[i]);
			}
			sb.append(lineDelimiter);
		}
		return sb.toString();
	}
	// endregion

	// region format double

	/**
	 * 有限値を小数点以下0～18桁に丸めます。桁を移して丸めた絶対値が {@code long} に収まることが前提です。
	 * 既定は {@code HALF_UP} です。{@code UNNECESSARY} で丸めが必要なら {@code ArithmeticException} を投げます。
	 */
	public static String formatDouble(double x, int digits) {
		return formatDouble(x, digits, RoundingMode.HALF_UP);
	}

	public static String formatDouble(final double x, final int digits, final RoundingMode roundingMode) {
		final long scale = POW10[digits];
		final boolean negative = x < 0;
		final double scaledValue = (negative ? -x : x) * scale;
		long scaled = (long) scaledValue;
		final double fraction = scaledValue - scaled;
		if (shouldIncrement(fraction, scaled, negative, roundingMode)) scaled++;

		final long integral = scaled / scale;
		final long fractionDigits = scaled % scale;
		final StringBuilder sb = new StringBuilder(digits + 24);
		if (negative) sb.append('-');
		sb.append(integral);
		if (digits > 0) {
			sb.append('.');
			final String fractionString = Long.toString(fractionDigits);
			sb.repeat("0", Math.max(0, digits - fractionString.length()));
			sb.append(fractionString);
		}
		return sb.toString();
	}

	private static boolean shouldIncrement(final double fraction, final long scaled, final boolean negative, final RoundingMode roundingMode) {
		if (fraction == 0) return false;
		return switch (roundingMode) {
			case DOWN -> false;
			case UP -> true;
			case CEILING -> !negative;
			case FLOOR -> negative;
			case HALF_UP -> fraction >= 0.5;
			case HALF_DOWN -> fraction > 0.5;
			case HALF_EVEN -> fraction > 0.5 || fraction == 0.5 && (scaled & 1) != 0;
			case UNNECESSARY -> throw new ArithmeticException("Rounding necessary");
		};
	}
	// endregion

	// region to padded string

	/** 符号を先頭に残し、幅が足りない分だけ数字の左側を埋めます。基数は2～36で、既定は10進・0埋めです。 */
	public static String toPaddedString(final long num, final int width) {
		return toPaddedString(num, width, 10, '0');
	}

	public static String toPaddedString(final long num, final int width, final char padding) {
		return toPaddedString(num, width, 10, padding);
	}

	public static String toPaddedString(final long num, final int width, final int radix) {
		return toPaddedString(num, width, radix, '0');
	}

	public static String toPaddedString(final long num, final int width, final int radix, final char padding) {
		final String str = Long.toString(num, radix);
		final int paddingLength = width - str.length();
		if (paddingLength <= 0) return str;
		final int signLength = num < 0 ? 1 : 0;
		final StringBuilder sb = new StringBuilder(width);
		if (signLength != 0) sb.append('-');
		sb.repeat(String.valueOf(padding), paddingLength);
		sb.append(str, signLength, str.length());
		return sb.toString();
	}
	// endregion
}
