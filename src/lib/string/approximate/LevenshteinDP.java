package lib.string.approximate;

import static java.lang.Math.*;

/**
 * 挿入・削除・置換を各1回と数え、2つの列の編集距離を返します。
 * 非負の上限 k を指定すると、幅 {@code 2k + 1} の帯状 DP で計算し、距離が k を超える場合は -1 を返します。
 */
public final class LevenshteinDP {

	/* -------------------------- 文字列の編集距離計算メソッド -------------------------- */

	public static int computeEditDistance(String s, String t) {
		if (s.length() > t.length()) {
			String tmp = s;
			s = t;
			t = tmp;
		}
		int sLen = s.length(), tLen = t.length();
		int[] dp1 = new int[sLen + 1], dp2 = new int[sLen + 1];
		for (int i = 0; i < sLen + 1; i++) dp1[i] = i;
		for (int i = 0; i < tLen; i++) {
			dp2[0] = i + 1;
			char ti = t.charAt(i);
			for (int j = 0; j < sLen; j++) {
				if (ti == s.charAt(j)) {
					dp2[j + 1] = dp1[j];
				} else {
					dp2[j + 1] = min(dp1[j], min(dp2[j], dp1[j + 1])) + 1;
				}
			}
			int[] tmp = dp1;
			dp1 = dp2;
			dp2 = tmp;
		}
		return dp1[sLen];
	}

	public static int computeEditDistance(String s, String t, int k) {
		if (abs(s.length() - t.length()) > k) return -1;
		if (s.length() > t.length()) {
			String tmp = s;
			s = t;
			t = tmp;
		}
		int sLen = s.length(), tLen = t.length();
		int band = k << 1 | 1;
		int inf = k + 1;
		int[] dp1 = new int[band], dp2 = new int[band];
		for (int i = 0; i < band; i++) dp1[i] = abs(i - k);
		for (int i = 0; i < sLen; i++) {
			char si = s.charAt(i);
			final int l0 = max(k - i, 0);
			// 列0（t未消費）に対応する境界セルは削除コスト i+1（前々行の古い値の参照を防ぐ）
			if (l0 > 0) dp2[l0 - 1] = i + 1;
			for (int l = l0, j = i + l - k; l < band && j < tLen; l++, j++) {
				if (si == t.charAt(j)) {
					dp2[l] = dp1[l];
				} else {
					int sub = dp1[l];
					int del = l + 1 < band ? dp1[l + 1] : inf;
					int ins = l - 1 >= 0 ? dp2[l - 1] : inf;
					dp2[l] = min(sub, min(del, ins)) + 1;
				}
			}
			int[] tmp = dp1;
			dp1 = dp2;
			dp2 = tmp;
		}
		int ans = dp1[tLen - sLen + k];
		return ans > k ? -1 : ans;
	}

	/* -------------------------- 文字配列の編集距離計算メソッド -------------------------- */

	public static int computeEditDistance(char[] s, char[] t) {
		if (s.length > t.length) {
			char[] tmp = s;
			s = t;
			t = tmp;
		}
		int sLen = s.length, tLen = t.length;
		int[] dp1 = new int[sLen + 1], dp2 = new int[sLen + 1];
		for (int i = 0; i < sLen + 1; i++) dp1[i] = i;
		for (int i = 0; i < tLen; i++) {
			dp2[0] = i + 1;
			char ti = t[i];
			for (int j = 0; j < sLen; j++) {
				if (ti == s[j]) {
					dp2[j + 1] = dp1[j];
				} else {
					dp2[j + 1] = min(dp1[j], min(dp2[j], dp1[j + 1])) + 1;
				}
			}
			int[] tmp = dp1;
			dp1 = dp2;
			dp2 = tmp;
		}
		return dp1[sLen];
	}

	public static int computeEditDistance(char[] s, char[] t, int k) {
		if (abs(s.length - t.length) > k) return -1;
		if (s.length > t.length) {
			char[] tmp = s;
			s = t;
			t = tmp;
		}
		int sLen = s.length, tLen = t.length;
		int band = k << 1 | 1;
		int inf = k + 1;
		int[] dp1 = new int[band], dp2 = new int[band];
		for (int i = 0; i < band; i++) dp1[i] = abs(i - k);
		for (int i = 0; i < sLen; i++) {
			char si = s[i];
			final int l0 = max(k - i, 0);
			// 列0（t未消費）に対応する境界セルは削除コスト i+1（前々行の古い値の参照を防ぐ）
			if (l0 > 0) dp2[l0 - 1] = i + 1;
			for (int l = l0, j = i + l - k; l < band && j < tLen; l++, j++) {
				if (si == t[j]) {
					dp2[l] = dp1[l];
				} else {
					int sub = dp1[l];
					int del = l + 1 < band ? dp1[l + 1] : inf;
					int ins = l - 1 >= 0 ? dp2[l - 1] : inf;
					dp2[l] = min(sub, min(del, ins)) + 1;
				}
			}
			int[] tmp = dp1;
			dp1 = dp2;
			dp2 = tmp;
		}
		int ans = dp1[tLen - sLen + k];
		return ans > k ? -1 : ans;
	}

	/* -------------------------- 整数配列の編集距離計算メソッド -------------------------- */

	public static int computeEditDistance(int[] s, int[] t) {
		if (s.length < t.length) {
			int[] tmp = s;
			s = t;
			t = tmp;
		}
		int sLen = s.length, tLen = t.length;
		int[] dp1 = new int[tLen + 1], dp2 = new int[tLen + 1];
		for (int i = 0; i < tLen + 1; i++) dp1[i] = i;
		for (int i = 0; i < sLen; i++) {
			dp2[0] = i + 1;
			int si = s[i];
			for (int j = 0; j < tLen; j++) {
				if (si == t[j]) {
					dp2[j + 1] = dp1[j];
				} else {
					dp2[j + 1] = min(dp1[j], min(dp2[j], dp1[j + 1])) + 1;
				}
			}
			int[] tmp = dp1;
			dp1 = dp2;
			dp2 = tmp;
		}
		return dp1[tLen];
	}

	public static int computeEditDistance(int[] s, int[] t, int k) {
		if (abs(s.length - t.length) > k) return -1;
		if (s.length > t.length) {
			int[] tmp = s;
			s = t;
			t = tmp;
		}
		int sLen = s.length, tLen = t.length;
		int band = k << 1 | 1;
		int inf = k + 1;
		int[] dp1 = new int[band], dp2 = new int[band];
		for (int i = 0; i < band; i++) dp1[i] = abs(i - k);
		for (int i = 0; i < sLen; i++) {
			int si = s[i];
			final int l0 = max(k - i, 0);
			// 列0（t未消費）に対応する境界セルは削除コスト i+1（前々行の古い値の参照を防ぐ）
			if (l0 > 0) dp2[l0 - 1] = i + 1;
			for (int l = l0, j = i + l - k; l < band && j < tLen; l++, j++) {
				if (si == t[j]) {
					dp2[l] = dp1[l];
				} else {
					int sub = dp1[l];
					int del = l + 1 < band ? dp1[l + 1] : inf;
					int ins = l - 1 >= 0 ? dp2[l - 1] : inf;
					dp2[l] = min(sub, min(del, ins)) + 1;
				}
			}
			int[] tmp = dp1;
			dp1 = dp2;
			dp2 = tmp;
		}
		int ans = dp1[tLen - sLen + k];
		return ans > k ? -1 : ans;
	}
}
