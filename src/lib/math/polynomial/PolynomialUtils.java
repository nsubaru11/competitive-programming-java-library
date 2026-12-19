package lib.math.polynomial;

/** 多項式は係数を降べきの順に並べた配列で表します。例えば {@code [2, 3, 1]} は 2x² + 3x + 1 です。 */
public final class PolynomialUtils {
	private PolynomialUtils() {}

	public static double[] add(double[] a, double[] b) {
		int maxLength = Math.max(a.length, b.length);
		double[] res = new double[maxLength];

		for (int i = 0, offset = maxLength - a.length; i < a.length; i++) {
			res[offset + i] += a[i];
		}

		for (int i = 0, offset = maxLength - b.length; i < b.length; i++) {
			res[offset + i] += b[i];
		}

		return res;
	}

	public static double[] subtract(double[] a, double[] b) {
		int maxLength = Math.max(a.length, b.length);
		double[] res = new double[maxLength];

		for (int i = 0, offset = maxLength - a.length; i < a.length; i++) {
			res[offset + i] += a[i];
		}

		for (int i = 0, offset = maxLength - b.length; i < b.length; i++) {
			res[offset + i] -= b[i];
		}

		return res;
	}

	public static double[] multiply(double[] a, double[] b) {
		double[] res = new double[a.length + b.length - 1];

		for (int i = 0; i < a.length; i++) {
			for (int j = 0; j < b.length; j++) {
				res[i + j] += a[i] * b[j];
			}
		}

		return res;
	}

	/** 定数の微分は空配列を返します。 */
	public static double[] differentiate(double[] a) {
		if (a.length <= 1) {
			return new double[0];
		}

		double[] res = new double[a.length - 1];
		for (int i = 0; i < res.length; i++) {
			res[i] = a[i] * (a.length - 1 - i);
		}

		return res;
	}

	/** c を積分定数とします。 */
	public static double[] integrate(double[] a, double c) {
		double[] res = new double[a.length + 1];
		res[a.length] = c;

		for (int i = 0; i < a.length; i++) {
			res[i] = a[i] / (a.length - i);
		}

		return res;
	}

	public static double evaluate(double[] a, double x) {
		double res = 0;
		for (final double c : a) {
			res = res * x + c;
		}
		return res;
	}

	/** 零多項式の次数は -1 です。 */
	public static int degree(double[] a) {
		for (int i = 0; i < a.length; i++) {
			if (a[i] != 0) {
				return a.length - 1 - i;
			}
		}
		return -1; // 零多項式
	}

	/** 浮動小数点で最大公約多項式を求めます。先頭のゼロは残ります。 */
	public static double[] gcd(double[] a, double[] b) {
		double[] x = a.clone(), y = b.clone();
		while (degree(y) >= 0) {
			final int dx = degree(x), dy = degree(y);
			if (dx < dy) {
				final double[] tmp = x;
				x = y;
				y = tmp;
				continue;
			}
			final int ox = x.length - 1 - dx, oy = y.length - 1 - dy;
			final double factor = x[ox] / y[oy];
			for (int i = 1; i <= dy; i++) {
				x[ox + i] -= factor * y[oy + i];
			}
			// 先頭項は厳密に消去し、丸め誤差による無限ループを防ぐ
			x[ox] = 0;
		}
		return x;
	}
}
