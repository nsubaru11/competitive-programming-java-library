package lib.string.matching;

/** 空でない文字列の Z 配列を線形時間で求めます。z[i] は文字列全体と位置 i からの接尾辞の最長共通接頭辞長です。 */
public final class ZAlgorithm {

	public static int[] getZArray(final String s) {
		final int len = s.length();
		final int[] z = new int[len];
		z[0] = len;
		for (int i = 1, l = 0, r = 0; i < len; i++) {
			if (i < r && z[i - l] < r - i) {
				z[i] = z[i - l];
				continue;
			}
			if (r < i) r = i;
			while (r < len && s.charAt(r) == s.charAt(r - i)) r++;
			z[i] = r - i;
			l = i;
		}
		return z;
	}

	public static int[] getZArray(final char[] s) {
		final int len = s.length;
		final int[] z = new int[len];
		z[0] = len;
		for (int i = 1, l = 0, r = 0; i < len; i++) {
			if (i < r && z[i - l] < r - i) {
				z[i] = z[i - l];
				continue;
			}
			if (r < i) r = i;
			while (r < len && s[r] == s[r - i]) r++;
			z[i] = r - i;
			l = i;
		}
		return z;
	}
}
