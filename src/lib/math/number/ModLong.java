package lib.math.number;

/**
 * 正の法と剰余を保持する不変の数値。中間積は long に収めます。
 * 二項演算は同じ法で行います。div は法が素数で除数の剰余が非零、pow は指数が非負の場合に使います。
 */
public final class ModLong extends Number {
	public final long value;
	public final long mod;

	public ModLong(final long value, final long mod) {
		this.value = value;
		this.mod = mod;
	}

	public long value() {
		return value;
	}

	public long mod() {
		return mod;
	}

	public ModLong add(final ModLong other) {
		return new ModLong((value + other.value) % mod, mod);
	}

	public ModLong sub(final ModLong other) {
		return new ModLong((value - other.value + mod) % mod, mod);
	}

	public ModLong mul(final ModLong other) {
		return new ModLong(value * other.value % mod, mod);
	}

	public ModLong div(final ModLong other) {
		return new ModLong(value * modPow(other.value, mod - 2) % mod, mod);
	}

	public ModLong pow(final int exp) {
		return new ModLong(modPow(value, exp), mod);
	}

	private long modPow(long n, long k) {
		long res = 1;
		for (n %= mod; k > 0; k >>= 1, n = n * n % mod) {
			if ((k & 1) == 1) res = res * n % mod;
		}
		return res;
	}

	@Override
	public int intValue() {
		return (int) value;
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
		return this == obj || obj instanceof ModLong other && value == other.value && mod == other.mod;
	}

	@Override
	public int hashCode() {
		int res = Long.hashCode(value);
		res = 31 * res + Long.hashCode(mod);
		return res;
	}

	@Override
	public String toString() {
		return Long.toString(value);
	}
}
