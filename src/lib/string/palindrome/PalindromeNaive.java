package lib.string.palindrome;

/** 文字列・文字配列の回文判定。空区間や不正な範囲は false です。 */
public final class PalindromeNaive {

	public static boolean isPalindrome(String s) {
		int n = s.length();
		for (int i = 0; i < n / 2; i++) {
			if (s.charAt(i) != s.charAt(n - i - 1)) {
				return false;
			}
		}
		return true;
	}

	public static boolean isPalindrome(char[] c) {
		int n = c.length;
		for (int i = 0; i < n / 2; i++) {
			if (c[i] != c[n - i - 1]) {
				return false;
			}
		}
		return true;
	}

	public static boolean isPalindromeRange(String s, int l, int r) {
		if (l < 0 || r > s.length() || l >= r) {
			return false;
		}
		for (int i = 0; i < (r - l) / 2; i++) {
			if (s.charAt(l + i) != s.charAt(r - 1 - i)) {
				return false;
			}
		}
		return true;
	}

	public static boolean isPalindromeRange(char[] c, int l, int r) {
		if (l < 0 || r > c.length || l >= r) {
			return false;
		}
		for (int i = 0; i < (r - l) / 2; i++) {
			if (c[l + i] != c[r - 1 - i]) {
				return false;
			}
		}
		return true;
	}

	/** 最長の回文部分文字列のうち先頭に最も近いものを O(n²) で求めます。 */
	public static String findLongestPalindrome(String s) {
		if (s == null || s.isEmpty()) return "";
		int start = 0;
		int maxLen = 1;
		for (int i = 0; i < s.length(); i++) {
			for (int j = 1; i - j >= 0 && i + j < s.length(); j++) {
				if (s.charAt(i - j) != s.charAt(i + j)) {
					break;
				}
				int len = 2 * j + 1;
				if (len > maxLen) {
					start = i - j;
					maxLen = len;
				}
			}
		}
		for (int i = 0; i < s.length() - 1; i++) {
			if (s.charAt(i) == s.charAt(i + 1)) {
				if (2 > maxLen) {
					start = i;
					maxLen = 2;
				}
				for (int j = 1; i - j >= 0 && i + 1 + j < s.length(); j++) {
					if (s.charAt(i - j) != s.charAt(i + 1 + j)) {
						break;
					}
					int length = 2 * j + 2;
					if (length > maxLen) {
						start = i - j;
						maxLen = length;
					}
				}
			}
		}

		return s.substring(start, start + maxLen);
	}

	/** 末尾に最小限の文字を補って回文にします。 */
	public static String makePalindrome(String s) {
		if (s == null || s.isEmpty() || isPalindrome(s)) return s;
		int sufStart = s.length() - 1;
		for (int i = 1; i < s.length(); i++) {
			if (isPalindromeRange(s, i, s.length())) {
				sufStart = i;
				break;
			}
		}
		StringBuilder res = new StringBuilder(s);
		for (int i = sufStart - 1; i >= 0; i--) {
			res.append(s.charAt(i));
		}
		return res.toString();
	}
}
