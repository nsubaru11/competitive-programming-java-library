package lib.util;

/**
 * 上、下、前、後、左、右の順で面を保持する可変な六面体ダイスです。
 *
 * @param dice 6面の値を保持する配列
 */
public record Dice(int[] dice) {
	private static final int U = 0;
	private static final int D = 1;
	private static final int F = 2;
	private static final int B = 3;
	private static final int L = 4;
	private static final int R = 5;

	/**
	 * 面を {@code 1, 6, 3, 4, 2, 5} で初期化します。
	 */
	public Dice() {
		this(1, 6, 3, 4, 2, 5);
	}

	/**
	 * 各面の値を指定して作成します。
	 */
	public Dice(final int u, final int d, final int f, final int b, final int l, int r) {
		this(new int[6]);
		dice[U] = u;
		dice[D] = d;
		dice[F] = f;
		dice[B] = b;
		dice[L] = l;
		dice[R] = r;
	}

	/**
	 * 1〜6の標準的なサイコロを、上面と前面の値から作成します。
	 * 向かい合う面の和は7で、既定の配置（上1、前3、右5）と同じ巻き方です。
	 * 上面と前面は、互いに向かい合わず、異なる値を指定してください。
	 *
	 * @param up    上面の値（1〜6）
	 * @param front 前面の値（1〜6）
	 */
	public Dice(final int up, final int front) {
		this();
		for (int i = 0; i < 4 && u() != up; i++) rotateUF();
		for (int i = 0; i < 4 && u() != up; i++) rotateUR();
		for (int i = 0; i < 4 && f() != front; i++) rotateFR();
	}

	/**
	 * 上面の値を返します。
	 */
	public int u() {
		return dice[U];
	}

	/**
	 * 下面の値を返します。
	 */
	public int d() {
		return dice[D];
	}

	/**
	 * 前面の値を返します。
	 */
	public int f() {
		return dice[F];
	}

	/**
	 * 後面の値を返します。
	 */
	public int b() {
		return dice[B];
	}

	/**
	 * 左面の値を返します。
	 */
	public int l() {
		return dice[L];
	}

	/**
	 * 右面の値を返します。
	 */
	public int r() {
		return dice[R];
	}

	/**
	 * 上面を右面へ移す向きに回転します。
	 */
	public void rotateUR() {
		int right = dice[R];
		dice[R] = dice[U];
		dice[U] = dice[L];
		dice[L] = dice[D];
		dice[D] = right;
	}

	/**
	 * 前面を右面へ移す向きに回転します。
	 */
	public void rotateFR() {
		int right = dice[R];
		dice[R] = dice[F];
		dice[F] = dice[L];
		dice[L] = dice[B];
		dice[B] = right;
	}

	/**
	 * 上面を前面へ移す向きに回転します。
	 */
	public void rotateUF() {
		int front = dice[F];
		dice[F] = dice[U];
		dice[U] = dice[B];
		dice[B] = dice[D];
		dice[D] = front;
	}

	/**
	 * 上面を左面へ移す向きに回転します。{@link #rotateUR()} の逆です。
	 */
	public void rotateUL() {
		int left = dice[L];
		dice[L] = dice[U];
		dice[U] = dice[R];
		dice[R] = dice[D];
		dice[D] = left;
	}

	/**
	 * 前面を左面へ移す向きに回転します。{@link #rotateFR()} の逆です。
	 */
	public void rotateFL() {
		int left = dice[L];
		dice[L] = dice[F];
		dice[F] = dice[R];
		dice[R] = dice[B];
		dice[B] = left;
	}

	/**
	 * 上面を後面へ移す向きに回転します。{@link #rotateUF()} の逆です。
	 */
	public void rotateUB() {
		int back = dice[B];
		dice[B] = dice[U];
		dice[U] = dice[F];
		dice[F] = dice[D];
		dice[D] = back;
	}

	/**
	 * 前面を上面へ移す向きに回転します。{@link #rotateUB()} と同じ回転です。
	 */
	public void rotateFU() {
		rotateUB();
	}

	/**
	 * 上から見たグリッド上で、ダイスを方向ベクトル {@code (di, dj)} へ1マス転がします。
	 * {@code di} は行の増加方向（前）、{@code dj} は列の増加方向（右）です。
	 * 列方向を優先し、{@code dj != 0} なら左右、そうでなければ前後へ転がします。
	 * 右は {@link #rotateUR()}、左は {@link #rotateUL()}、前は {@link #rotateUF()}、後は {@link #rotateUB()} と同じです。
	 *
	 * @param di 行方向の成分（正で前、負で後）
	 * @param dj 列方向の成分（正で右、負で左）
	 */
	public void roll(final int di, final int dj) {
		if (dj > 0) rotateUR();
		else if (dj < 0) rotateUL();
		else if (di > 0) rotateUF();
		else if (di < 0) rotateUB();
	}
}
