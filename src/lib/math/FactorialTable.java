package lib.math;

import static java.lang.Math.*;
import static java.util.Arrays.*;

/**
 * 素数 mod を法とする階乗と逆元の表です。初期上限 n は既定で1024、mod は既定で998244353です。
 * <p>表は自動で拡張します。初期上限と参照する添字は {@code [0, mod)}、{@code inv} の引数は正とします。
 * {@code fact(n)} は {@code n >= mod} で0を返します。Lucas の定理による計算には対応しません。
 */
public final class FactorialTable {
	public final int mod;
	private int capacity;
	private int[] inv, fact, invFact;

	public FactorialTable() {
		this(1024, 998244353);
	}

	public FactorialTable(final int n) {
		this(n, 998244353);
	}

	public FactorialTable(final int n, final int mod) {
		this.mod = mod;
		capacity = max(2, n + 1);
		inv = new int[capacity];
		fact = new int[capacity];
		invFact = new int[capacity];
		fact[0] = fact[1] = 1;
		inv[1] = 1;
		invFact[0] = invFact[1] = 1;
		build(2);
	}

	private void ensureCapacity(final int n) {
		if (n < capacity) return;
		int oldCapacity = capacity;
		capacity = max(n + 1, capacity * 2);
		if (capacity > mod) capacity = mod;
		inv = copyOf(inv, capacity);
		fact = copyOf(fact, capacity);
		invFact = copyOf(invFact, capacity);
		build(oldCapacity);
	}

	private void build(final int oldCapacity) {
		for (int i = oldCapacity; i < capacity; i++) {
			inv[i] = (int) (mod - (long) (mod / i) * inv[mod % i] % mod);
			fact[i] = (int) ((long) fact[i - 1] * i % mod);
			invFact[i] = (int) ((long) invFact[i - 1] * inv[i] % mod);
		}
	}

	public int inv(final int n) {
		ensureCapacity(n);
		return inv[n];
	}

	public int fact(final int n) {
		if (n >= mod) return 0;
		ensureCapacity(n);
		return fact[n];
	}

	/** 階乗の逆元を返します。 */
	public int invFact(final int n) {
		ensureCapacity(n);
		return invFact[n];
	}

	public int nCr(final int n, final int r) {
		if (r < 0 || r > n) return 0;
		ensureCapacity(n);
		return (int) ((long) fact[n] * invFact[r] % mod * invFact[n - r] % mod);
	}

	public int nPr(final int n, final int r) {
		if (r < 0 || r > n) return 0;
		ensureCapacity(n);
		return (int) ((long) fact[n] * invFact[n - r] % mod);
	}

	/** n 種類から重複を許して r 個を選ぶ組合せ数です。最大添字は {@code n + r - 1} です。 */
	public int nHr(final int n, final int r) {
		if (n < 0 || r < 0) return 0;
		if (n == 0 && r == 0) return 1;
		return nCr(n + r - 1, r);
	}

	/** 長さ 2n の正しい括弧列の個数です。最大添字は 2n です。 */
	public int catalan(final int n) {
		if (n < 0) return 0;
		return (nCr(2 * n, n) - nCr(2 * n, n - 1) + mod) % mod;
	}

	/** 異なる n 個の要素を、順序を区別しない k 本の空でない列に分ける方法の数です。 */
	public int lah(final int n, final int k) {
		if (n < k || k < 0) return 0;
		if (n == 0) return 1;
		ensureCapacity(n);
		long res = (long) nCr(n - 1, k - 1) * fact[n] % mod;
		return (int) (res * invFact[k] % mod);
	}

	/** 長さ 2n の正しい括弧列のうち、ピークが k 個あるものの数です。 */
	public int narayana(final int n, final int k) {
		if (k < 1 || k > n) return 0;
		long res = (long) nCr(n, k) * nCr(n, k - 1) % mod;
		long invN = (long) fact[n - 1] * invFact[n] % mod;
		return (int) (res * invN % mod);
	}

	/** 対角線を越えずに原点から (n, k) へ進む経路数です。{@code n >= k} とし、最大添字は n + k です。 */
	public int ballotTheorem(final int n, final int k) {
		if (n < k || k < 0) return 0;
		if (n == 0) return 1;
		return (nCr(n + k, k) - nCr(n + k, k - 1) + mod) % mod;
	}
}
