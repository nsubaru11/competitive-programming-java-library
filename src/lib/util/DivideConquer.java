package lib.util;

import static java.lang.Math.*;

/** 分割統治法。 */
public final class DivideConquer {

	private DivideConquer() {}

	public static long inversionCount(final int[] a, final int n) {
		// TODO: 転倒数を求める
		for (int b = (int) sqrt(n); b < n; b *= 2) {
			for (int i = 0; i < n; i += b) {
				for (int j = i; j < min(i + b, n); j++) {

				}
			}
		}
		return 0;
	}


}
