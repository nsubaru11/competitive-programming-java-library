package lib.math;

import static java.lang.Math.*;

/**
 * 整数の計算に使います。途中の積も型の範囲に収まることが前提です。
 * <p>{@code pow}・{@code modPow} の指数は非負、法は正とします。
 * 逆元を使う {@code modInv}・{@code invFact}・法付きの {@code nCr}・{@code nHr} は素数を法とします。
 * 逆元を求める値は法の倍数を除き、{@code invFact} は {@code n < mod}、組合せは {@code r < mod} とします。
 * <p>平方根・立方根・対数の床と天井は {@code n <= 0} で0を返します。
 */
public final class MathUtils {
	private static final long[] SMALL_FACTORIALS = {1, 1, 2, 6, 24, 120, 720, 5040, 40320, 362880, 3628800, 39916800, 479001600, 6227020800L, 87178291200L, 1307674368000L, 20922789888000L, 355687428096000L, 6402373705728000L, 121645100408832000L, 2432902008176640000L};

	private MathUtils() {}

	public static int min(final int a, final int b) {
		return Math.min(a, b);
	}

	public static long min(final long a, final long b) {
		return Math.min(a, b);
	}

	public static int min(final int a, final int b, final int c) {
		return Math.min(a, Math.min(b, c));
	}

	public static long min(final long a, final long b, final long c) {
		return Math.min(a, Math.min(b, c));
	}

	public static int min(final int... a) {
		final int len = a.length;
		int min = a[0];
		for (int i = 1; i < len; i++) if (min > a[i]) min = a[i];
		return min;
	}

	public static long min(final long... a) {
		final int len = a.length;
		long min = a[0];
		for (int i = 1; i < len; i++) if (min > a[i]) min = a[i];
		return min;
	}

	public static int max(final int a, final int b) {
		return Math.max(a, b);
	}

	public static long max(final long a, final long b) {
		return Math.max(a, b);
	}

	public static int max(final int a, final int b, final int c) {
		return Math.max(a, Math.max(b, c));
	}

	public static long max(final long a, final long b, final long c) {
		return Math.max(a, Math.max(b, c));
	}

	public static int max(final int... a) {
		final int len = a.length;
		int max = a[0];
		for (int i = 1; i < len; i++) if (max < a[i]) max = a[i];
		return max;
	}

	public static long max(final long... a) {
		final int len = a.length;
		long max = a[0];
		for (int i = 1; i < len; i++) if (max < a[i]) max = a[i];
		return max;
	}

	/** 差の絶対値を返します。 */
	public static int diff(final int a, final int b) {
		return a > b ? a - b : b - a;
	}

	public static long diff(final long a, final long b) {
		return a > b ? a - b : b - a;
	}

	public static long pow(long a, int b) {
		if (b == 0) return 1;
		long ans = 1;
		for (; b > 1; b >>= 1, a *= a) {
			if ((b & 1) == 1) ans *= a;
		}
		return ans * a;
	}

	public static int modPow(int a, int b, final int mod) {
		if (b == 0) return 1;
		int ans = 1;
		for (a %= mod; b > 1; b >>= 1) {
			if ((b & 1) == 1) ans = (int) ((long) ans * a % mod);
			a = (int) ((long) a * a % mod);
		}
		return (int) ((long) ans * a % mod);
	}

	public static long modPow(long a, long b, final long mod) {
		if (b == 0) return 1;
		long ans = 1;
		for (a %= mod; b > 1; b >>= 1) {
			if ((b & 1) == 1) ans = ans * a % mod;
			a = a * a % mod;
		}
		return ans * a % mod;
	}

	public static int modInv(final int a, final int mod) {
		return modPow(a, mod - 2, mod);
	}

	public static long modInv(final long a, final long mod) {
		return modPow(a, mod - 2, mod);
	}

	public static int floorSqrt(final int n) {
		if (n <= 0) return 0;
		return (int) Math.sqrt(n);
	}

	public static int ceilSqrt(final int n) {
		if (n <= 0) return 0;
		final int x = floorSqrt(n);
		return x * x == n ? x : x + 1;
	}

	public static long floorSqrt(final long n) {
		if (n <= 0) return 0;
		long x = (long) Math.sqrt(n);
		if (x > n / x) x--;
		else if (x + 1 <= n / (x + 1)) x++;
		return x;
	}

	public static long ceilSqrt(final long n) {
		if (n <= 0) return 0;
		final long x = floorSqrt(n);
		return x * x == n ? x : x + 1;
	}

	public static int floorCbrt(final int n) {
		if (n <= 0) return 0;
		return (int) Math.cbrt(n);
	}

	public static int ceilCbrt(final int n) {
		if (n <= 0) return 0;
		final int x = floorCbrt(n);
		return x * x * x == n ? x : x + 1;
	}

	public static int floorCbrt(final long n) {
		if (n <= 0) return 0;
		long x = (long) Math.cbrt(n);
		if (x > n / x / x) x--;
		else if (x + 1 <= n / (x + 1) / (x + 1)) x++;
		return (int) x;
	}

	public static int ceilCbrt(final long n) {
		if (n <= 0) return 0;
		final long x = floorCbrt(n);
		return x * x * x == n ? (int) x : (int) x + 1;
	}

	public static int floorLog2(final int n) {
		if (n <= 1) return 0;
		return 31 - Integer.numberOfLeadingZeros(n);
	}

	public static int ceilLog2(final int n) {
		if (n <= 1) return 0;
		return 32 - Integer.numberOfLeadingZeros(n - 1);
	}

	public static int floorLog10(final int n) {
		if (n <= 1) return 0;
		int res = 0;
		for (int x = n; x >= 10; x /= 10) res++;
		return res;
	}

	public static int ceilLog10(final int n) {
		if (n <= 1) return 0;
		final int floor = floorLog10(n);
		int pow10 = 1;
		for (int i = 0; i < floor; i++) pow10 *= 10;
		return n == pow10 ? floor : floor + 1;
	}

	public static int floorLog2(final long n) {
		if (n <= 1) return 0;
		return 63 - Long.numberOfLeadingZeros(n);
	}

	public static int ceilLog2(final long n) {
		if (n <= 1) return 0;
		return 64 - Long.numberOfLeadingZeros(n - 1);
	}

	public static int floorLog10(final long n) {
		if (n <= 1) return 0;
		int res = 0;
		for (long x = n; x >= 10; x /= 10) res++;
		return res;
	}

	public static int ceilLog10(final long n) {
		if (n <= 1) return 0;
		final int floor = floorLog10(n);
		long pow10 = 1;
		for (int i = 0; i < floor; i++) pow10 *= 10;
		return n == pow10 ? floor : floor + 1;
	}

	public static boolean isSquare(final int n) {
		int sqrt = floorSqrt(n);
		return n == sqrt * sqrt;
	}

	public static boolean isCube(final int n) {
		int cbrt = floorCbrt(n);
		return n == cbrt * cbrt * cbrt;
	}

	public static boolean isSquare(final long n) {
		long sqrt = floorSqrt(n);
		return n == sqrt * sqrt;
	}

	public static boolean isCube(final long n) {
		long cbrt = floorCbrt(n);
		return n == cbrt * cbrt * cbrt;
	}

	public static int lcm(final int x, final int y) {
		return x == 0 || y == 0 ? 0 : x / gcd(x, y) * y;
	}

	public static long lcm(final long x, final long y) {
		return x == 0 || y == 0 ? 0 : x / gcd(x, y) * y;
	}

	public static int gcd(int a, int b) {
		a = abs(a);
		b = abs(b);
		if (a == 0) return b;
		if (b == 0) return a;
		int commonShift = Integer.numberOfTrailingZeros(a | b);
		a >>= Integer.numberOfTrailingZeros(a);
		while (b != 0) {
			b >>= Integer.numberOfTrailingZeros(b);
			if (a > b) {
				int tmp = a;
				a = b;
				b = tmp;
			}
			b -= a;
		}
		return a << commonShift;
	}

	public static long gcd(long a, long b) {
		a = abs(a);
		b = abs(b);
		if (a == 0) return b;
		if (b == 0) return a;
		int commonShift = Long.numberOfTrailingZeros(a | b);
		a >>= Long.numberOfTrailingZeros(a);
		while (b != 0) {
			b >>= Long.numberOfTrailingZeros(b);
			if (a > b) {
				long tmp = a;
				a = b;
				b = tmp;
			}
			b -= a;
		}
		return a << commonShift;
	}

	/** 階乗が {@code long} に収まる {@code 0 <= n <= 20} が対象です。 */
	public static long fact(final int n) {
		return SMALL_FACTORIALS[n];
	}

	public static int modFact(final int n, final int mod) {
		long ans = 1;
		for (int i = 1; i <= n; i++) ans = ans * i % mod;
		return (int) ans;
	}

	public static long modFact(final int n, final long mod) {
		long ans = 1;
		for (int i = 1; i <= n; i++) ans = ans * i % mod;
		return ans;
	}

	/** 階乗の逆元を返します。 */
	public static int invFact(final int n, final int mod) {
		long ans = 1;
		for (long a = modFact(n, mod), b = mod - 2; b > 0; a = a * a % mod, b >>= 1) {
			if ((b & 1) == 1) ans = ans * a % mod;
		}
		return (int) ans;
	}

	public static long invFact(final int n, final long mod) {
		long ans = 1;
		for (long a = modFact(n, mod), b = mod - 2; b > 0; a = a * a % mod, b >>= 1) {
			if ((b & 1) == 1) ans = ans * a % mod;
		}
		return ans;
	}

	public static boolean isPrime(final long n) {
		return PrimeUtils.isPrime(n);
	}

	/** 精度を k で指定して確率的に素数を判定します。 */
	public static boolean isProbablePrime(long n, int k) {
		return PrimeUtils.isProbablePrime(n, k);
	}

	/** 階乗 {@code n!} に含まれる素数 {@code prime} の指数を返します。 */
	public static int primeExponent(final int n, final int prime) {
		int cnt = 0;
		for (int p = prime; p <= n; p *= prime) {
			cnt += n / p;
		}
		return cnt;
	}

	public static long primeExponent(final long n, final long prime) {
		long cnt = 0;
		for (long p = prime; p <= n; p *= prime) {
			cnt += n / p;
		}
		return cnt;
	}

	/** 組合せ数を返します。各段階で割る前の積も {@code long} に収めます。 */
	public static long nCr(long n, int r) {
		if (r < 0 || r > n) return 0;
		r = (int) min(n - r, r);
		// ans は常に nC(i-1) なので、毎回割り切れる
		long ans = 1;
		for (int i = 1; i <= r; i++) ans = ans * (n - i + 1) / i;
		return ans;
	}

	public static long nCr(long n, int r, final long mod) {
		if (r < 0 || r > n) return 0;
		r = (int) min(n - r, r);
		long ans = 1;
		for (int i = 1; i <= r; i++) {
			ans = ans * (n - i + 1) % mod;
		}
		return ans * MathUtils.invFact(r, mod) % mod;
	}

	public static long nPr(long n, int r) {
		if (r < 0 || r > n) return 0;
		long res = 1;
		for (int i = 0; i < r; i++) {
			res *= (n - i);
		}
		return res;
	}

	public static long nPr(long n, int r, final long mod) {
		if (r < 0 || r > n) return 0;
		long res = 1;
		for (long i = 0; i < r; i++) {
			res = (res * (n - i)) % mod;
		}
		return res;
	}

	/** 重複組合せの個数を返します。 */
	public static long nHr(final long n, final int r) {
		if (n < 0 || r < 0) return 0;
		if (n == 0 && r == 0) return 1;
		return nCr(n + r - 1, r);
	}

	public static long nHr(final long n, final int r, final long mod) {
		if (n < 0 || r < 0) return 0;
		if (n == 0 && r == 0) return 1;
		return nCr(n + r - 1, r, mod) % mod;
	}

	/** n 個を空でない k 組に分ける方法の数を返します。 */
	public static long stirlingNumber2(int n, int k) {
		if (n < k || k < 0) return 0;
		if (k == 0) return n == 0 ? 1 : 0;
		if (n == k || k == 1) return 1;
		long[] stirling = new long[n * (n + 1) >> 1];
		for (int i = 0, c = 0; i < n; i++, c += i) {
			stirling[c] = stirling[c + i] = 1;
			for (int j = 1; j < min(i, k); j++) {
				stirling[c + j] = stirling[c + j - i - 1] + (j + 1) * stirling[c + j - i];
			}
		}
		return stirling[((n - 1) * n >> 1) + k - 1];
	}

	/** n 個の要素からなる集合の分割数を返します。 */
	public static long bellNumber(int n) {
		if (n <= 0) return 1;

		long[][] bell = new long[n + 1][n + 1];
		bell[0][0] = 1;

		for (int i = 1; i <= n; i++) {
			bell[i][0] = bell[i - 1][i - 1];
			for (int j = 1; j <= i; j++) {
				bell[i][j] = bell[i - 1][j - 1] + bell[i][j - 1];
			}
		}

		return bell[n][0];
	}

	/** 1 以上 n 以下で n と互いに素な整数の個数を返します（{@code n >= 1}）。 */
	public static int eulerTotient(int n) {
		int sum = 1;
		for (int i = 2; i <= 3; i++) {
			int tmp = 1;
			while (n % i == 0) {
				n /= i;
				tmp *= i;
			}
			sum *= tmp - tmp / i;
		}
		for (int i = 5; i * i <= n; i += 6) {
			for (int j = i; j <= i + 2; j += 2) {
				if (n % j == 0) {
					int tmp = 1;
					while (n % j == 0) {
						n /= j;
						tmp *= j;
					}
					sum *= tmp - tmp / j;
				}
			}
		}
		return n == 1 ? sum : sum * (n - 1);
	}

	public static long eulerTotient(long n) {
		long sum = 1;
		for (int i = 2; i <= 3; i++) {
			long tmp = 1;
			while (n % i == 0) {
				n /= i;
				tmp *= i;
			}
			sum *= tmp - tmp / i;
		}
		for (int i = 5; (long) i * i <= n; i += 6) {
			for (int j = i; j <= i + 2; j += 2) {
				if (n % j == 0) {
					long tmp = 1;
					while (n % j == 0) {
						n /= j;
						tmp *= j;
					}
					sum *= tmp - tmp / j;
				}
			}
		}
		return n == 1 ? sum : sum * (n - 1);
	}

	/** 最大公約数を返し、{@code a * x[0] + b * y[0] = gcd(a, b)} を満たす係数を書き込みます。 */
	public static int exgcd(int a, int b, int[] x, int[] y) {
		int r0 = a, r1 = b;
		int x0 = 1, x1 = 0;
		int y0 = 0, y1 = 1;
		while (r1 != 0) {
			int q = r0 / r1;
			int nr = r0 % r1;
			r0 = r1;
			r1 = nr;
			int nx = x0 - q * x1;
			x0 = x1;
			x1 = nx;
			int ny = y0 - q * y1;
			y0 = y1;
			y1 = ny;
		}
		x[0] = x0;
		y[0] = y0;
		return r0;
	}

	public static long exgcd(long a, long b, long[] x, long[] y) {
		long r0 = a, r1 = b;
		long x0 = 1, x1 = 0;
		long y0 = 0, y1 = 1;
		while (r1 != 0) {
			long q = r0 / r1;
			long nr = r0 % r1;
			r0 = r1;
			r1 = nr;
			long nx = x0 - q * x1;
			x0 = x1;
			x1 = nx;
			long ny = y0 - q * y1;
			y0 = y1;
			y1 = ny;
		}
		x[0] = x0;
		y[0] = y0;
		return r0;
	}

}
