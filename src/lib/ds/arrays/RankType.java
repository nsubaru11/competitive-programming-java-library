package lib.ds.arrays;

/** 座標圧縮の同順位の扱い。例は 1 始まりで、0 始まりなら各順位を 1 減らします。 */
public enum RankType {
	/**
	 * 1, 2, 2, 3形式。
	 */
	DENSE,
	/**
	 * 1, 2, 2, 4形式。
	 */
	COMPETITION,
	/**
	 * 1, 3, 3, 4形式。
	 */
	MODIFIED_COMPETITION
}
