package lib.math.number;

/**
 * 正の法と剰余を保持する不変の数値。既定の値は 0、法は 998244353 です。
 * 二項演算は同じ法で行います。div は法が素数で除数の剰余が非零、pow は指数が非負の場合に使います。
 */
public final class ModInt extends Number {
	public final int value;
	public final int mod;

	public ModInt(final int value, final int mod) {
		this.value = value;
		this.mod = mod;
	}

	public ModInt() {
		this(0, 998244353);
	}

	public ModInt(final int value) {
		this(value, 998244353);
	}

	public int value() {
		return value;
	}

	public int mod() {
		return mod;
	}

	public ModInt add(final ModInt other) {
		return new ModInt((value + other.value) % mod, mod);
	}

	public ModInt sub(final ModInt other) {
		return new ModInt((value - other.value + mod) % mod, mod);
	}

	public ModInt mul(final ModInt other) {
		return new ModInt((int) ((long) value * other.value % mod), mod);
	}

	public ModInt div(final ModInt other) {
		return new ModInt((int) ((long) value * modPow(other.value, mod - 2) % mod), mod);
	}

	public ModInt pow(final int exp) {
		return new ModInt(modPow(value, exp), mod);
	}

	private int modPow(int n, long k) {
		int res = 1;
		for (n %= mod; k > 0; k >>= 1, n = (int) ((long) n * n % mod)) {
			if ((k & 1) == 1) res = (int) ((long) res * n % mod);
		}
		return res;
	}

	@Override
	public int intValue() {
		return value;
	}

	@Override
	public long longValue() {
		return value;
	}

	@Override
	public float floatValue() {
		return value;
	}

	@Override
	public double doubleValue() {
		return value;
	}

	@Override
	public boolean equals(final Object obj) {
		return this == obj || obj instanceof ModInt other && value == other.value && mod == other.mod;
	}

	@Override
	public int hashCode() {
		return 31 * value + mod;
	}

	@Override
	public String toString() {
		return Integer.toString(value);
	}
}
