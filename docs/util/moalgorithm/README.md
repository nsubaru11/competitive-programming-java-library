# MoAlgorithm

## 概要

静的な区間クエリをオフラインで処理する Mo's Algorithm を提供します。クエリは登録順の番号を保持し、ジグザグ順序で区間を伸縮させます。

## クラス一覧

| クラス        | 用途                                                                 | Guide | ソース                                                | 利用例                                                        | テスト                                                                                                   |
|---------------|----------------------------------------------------------------------|-------|-------------------------------------------------------|---------------------------------------------------------------|----------------------------------------------------------------------------------------------------------|
| `MoAlgorithm` | 静的な区間クエリをオフラインで処理する Mo's Algorithm を提供します。 | —     | [MoAlgorithm](../../../src/lib/util/MoAlgorithm.java) | [Example](../../../test/example/util/MoAlgorithmExample.java) | [Unit](../../../test/unit/util/MoAlgorithmTest.java) · [Judge1](../../../test/judge/util/mo/Judge1.java) |

## 実装クラス

### [MoAlgorithm](../../../src/lib/util/MoAlgorithm.java)

- **区間表現**：`lr[0][i] = l`, `lr[1][i] = r` とする 0-indexed 半開区間 `[l, r)`
- **callback**：左・右それぞれの追加と削除を渡す 4 方向版と、共通の `add` / `remove` を渡す短縮版を提供
- **回答**：`query` callback はクエリ番号を受け取ります。回答配列やクエリ固有の情報は呼び出し側が番号で管理します。
- **順序**：左端のブロック番号、ブロックの偶奇で反転する右端の順序による snake order
- **ブロック幅**：既定値は `max(1, N / sqrt(2Q / 3))` で計算し、必要なら `blockSize` を明示できます。
- **ソート**：`long` パッキングと `Sorter.sort` を使います。`N < 2^20`, `Q <= 2^20` を前提とします。

## API

| 呼び出し                                                                   | 説明                                   |
|----------------------------------------------------------------------------|----------------------------------------|
| `run(n, lr, addLeft, addRight, removeLeft, removeRight, query)`            | 既定ブロック幅・4方向callback版        |
| `run(n, lr, blockSize, addLeft, addRight, removeLeft, removeRight, query)` | ブロック幅を指定する4方向callback版    |
| `run(n, lr, add, remove, query)`                                           | 既定ブロック幅・左右共通callback版     |
| `run(n, lr, blockSize, add, remove, query)`                                | ブロック幅を指定する左右共通callback版 |

`lr` は `lr[0][i] = l`, `lr[1][i] = r` の2行配列です。`blockSize` は1以上を指定してください。callbackの処理コストが左右で異なる場合や、クエリ分布が偏る場合は、既定値の前後を測定して調整します。

## 使用例

[MoAlgorithmExample.java](../../../test/example/util/MoAlgorithmExample.java)

1-indexed 閉区間 `[L, R]` を読む場合は、`l = L - 1`, `r = R` としてから渡してください。MoAlgorithm 自体は常に `[l, r)` を受け取ります。

## 時間計算量

ブロック幅を `W` とすると、callback 呼び出し回数は `O(QW + N^2 / W)`、クエリソートを含めた全体は `O(Q log Q + QW + N^2 / W)` です。
各 callback の計算量を掛け合わせて評価してください。

既定値は `W = max(1, N / sqrt(2Q / 3))` です。4方向callback版では、左右の操作コストが異なる場合にこの近似が最適とは限らないため、明示的な`blockSize`を比較してください。

## 注意事項

- `lr` は 2 行 `Q` 列の配列です。`int[Q][2]` ではありません。
- 空区間 `[l, l)` を扱えます。
- `blockSize` を指定する版では1以上が必要です。0以下では実行時に正しく処理できません。
- `addLeft` / `addRight`、`removeLeft` / `removeRight` の処理が異なる問題では 4 方向版を使用してください。
- 区間和など結合可能な集計や、静的問題専用の高速データ構造がある場合は、Mo より適した手法があることがあります。

## 更新履歴

| 年月日     | 詳細                                                                         |
|------------|------------------------------------------------------------------------------|
| 2026-08-10 | `blockSize`を指定できる4方向callback版・共通callback版のオーバーロードを追加 |
| 2026-12-11 | クエリの整列を `Sorter.sort` に変更                                          |
| 2026-12-19 | クエリとコールバックの共通仕様をクラスの Javadoc に集約                      |

## 利用例・テスト

- [MoAlgorithmExample.java](../../../test/example/util/MoAlgorithmExample.java)
