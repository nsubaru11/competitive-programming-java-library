package lib.string.palindrome;

import java.nio.*;

import static java.lang.Math.*;

/**
 * 空でない長さ n の文字列について、各中心の最長回文を O(n) 時間で求めます。
 * 奇数長の中心は添字 center の文字、偶数長の中心はその直後の隙間です。偶数長では最後の文字を指定できません。
 * <p>最長の回文が複数あれば先頭のものを返します。入力の文字配列と取得した内部配列は変更しないでください。
 */
public final class Manacher {
	private final int[] palindromeLengths;
	private final char[] chars;
	private int maxOddLen, maxEvenLen;
	private int maxOddCtr, maxEvenCtr;

	public Manacher(String s) {
		this(s.toCharArray());
	}

	public Manacher(char[] chr) {
		chars = chr;
		int len = (chr.length << 1) - 1;
		palindromeLengths = new int[len];
		palindromeLengths[0] = palindromeLengths[len - 1] = 1;
		// 両端の中心はループで調べないため、先頭の1文字を初期値にする
		maxOddLen = 1;
		computePalindromicLengths();
	}

	private void computePalindromicLengths() {
		final char[] chars = this.chars;
		final int clen = chars.length;
		final int len = (clen << 1) - 1;

		for (int pos = 1, length = 0; pos < len - 1; ) {
			int l = (pos - length >> 1);
			int r = (pos + length >> 1) + 1;

			while (0 <= l && r < clen && chars[l--] == chars[r++]) {
				length += 2;
			}

			palindromeLengths[pos] = length;

			if ((length & 1) == 0) {
				if (length > maxEvenLen) {
					maxEvenLen = length;
					maxEvenCtr = pos;
				}
			} else {
				if (length > maxOddLen) {
					maxOddLen = length;
					maxOddCtr = pos;
				}
			}

			int k = 1;
			while (k <= pos && k + palindromeLengths[pos - k] < length) {
				palindromeLengths[pos + k] = palindromeLengths[pos - k];
				k++;
			}

			length = Math.max(length - k, pos & 1);
			pos += k;
		}
	}

	/** 添字 2i に文字 i を中心とする回文長、2i+1 にその直後を中心とする回文長を持つ内部配列を返します。 */
	public int[] getPalindromeLengths() {
		return palindromeLengths;
	}

	/** 空区間や範囲外では false を返します。 */
	public boolean isPalindromeRange(int l, int r) {
		if (l < 0 || r > chars.length || l >= r) return false;
		return ((palindromeLengths[l + r - 1] + r - l) & 1) == 0 && palindromeLengths[l + r - 1] >= r - l;
	}

	public int getLongestLen() {
		return max(maxEvenLen, maxOddLen);
	}

	public int getOddLongestLen() {
		return maxOddLen;
	}

	public int getEvenLongestLen() {
		return maxEvenLen;
	}

	public String getLongestPalindrome() {
		if (maxOddLen >= maxEvenLen) {
			return getLongestOddPalindrome();
		} else {
			return getLongestEvenPalindrome();
		}
	}

	public String getLongestOddPalindrome() {
		int ctr = maxOddCtr >> 1;
		int len = maxOddLen;
		int from = ctr - (len >> 1);
		return slice(from, from + len);
	}

	public String getLongestEvenPalindrome() {
		int ctr = maxEvenCtr >> 1;
		int len = maxEvenLen;
		int from = ctr - ((len - 1) >> 1);
		return slice(from, from + len);
	}

	public int getOddPalindromeLengthAt(int center) {
		if (center < 0 || center >= chars.length) {
			throw new IllegalArgumentException("Center index out of bounds: " + center);
		}
		return palindromeLengths[center << 1];
	}

	public int getEvenPalindromeLengthAt(int center) {
		if (center < 0 || center >= chars.length - 1) {
			throw new IllegalArgumentException("Center index out of bounds: " + center);
		}
		return palindromeLengths[(center << 1) + 1];
	}

	public String getOddPalindromeAt(int center) {
		if (center < 0 || center >= chars.length) {
			throw new IllegalArgumentException("Center index out of bounds: " + center);
		}
		int len = getOddPalindromeLengthAt(center);
		int start = center - (len >> 1);
		return slice(start, start + len);
	}

	public String getEvenPalindromeAt(int center) {
		if (center < 0 || center >= chars.length - 1) {
			throw new IllegalArgumentException("Center index out of bounds: " + center);
		}
		int length = getEvenPalindromeLengthAt(center);
		int start = center - ((length - 1) >> 1);
		return slice(start, start + length);
	}

	private String slice(int l, int r) {
		return CharBuffer.wrap(chars, l, r - l).toString();
	}
}
