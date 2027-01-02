# BinarySearch 利用ガイド

> `BinarySearch`クラスは柔軟な二分探索アルゴリズムを提供するユーティリティクラスです。

[← README: Binary Search](./README.md) · ソース: [BinarySearch.java](../../../src/lib/search/BinarySearch.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

整数 (int)および長整数 (long)の範囲に対して、カスタム比較ロジックを使用した二分探索を実行できます。
このクラスは以下の探索方式と、一致する値の個数の取得をサポートしている：

- 包含判定（Contains）：条件にちょうど一致する値があるかを判定
- 下限探索（Lower Bound）：条件を満たす最小の値を探索
- 上限探索（Upper Bound）：条件を満たす最大の値を探索
- 個数（Count）：条件にちょうど一致する値の個数を取得

## 特徴

- 静的メソッドのみを持つユーティリティクラスであり、インスタンス化を防ぐためにコンストラクタは`private`に設定されています。
- `CompareFunction` インターフェースで比較方法を指定できます。
- `CompareFunction` は `int compare(long i)` のシグネチャを採用します。
- 整数型 (int)と長整数型 (long)の両方の範囲に対応します。
- 探索に失敗した場合は挿入位置の情報を含んだ値を返します（`~挿入位置`、すなわち `-(挿入位置 + 1)`）。
- 探索には単純で効率的な二分探索を使います。
- 競技プログラミングでの使用に最適化されており、高速な実行が可能です。

## 依存関係

- `CompareFunction` - 二分探索の比較ロジックを定義する関数型インターフェース

## API

### 包含判定（Contains）

- `contains(long l, long r, CompareFunction comparator)` - 整数範囲での包含判定（`int` の範囲は引数が拡張されるため同じメソッドで扱う）

### 下限探索（Lower Bound）

- `lowerBound(int l, int r, CompareFunction comparator)` - 整数範囲での下限探索
- `lowerBound(long l, long r, CompareFunction comparator)` - 長整数範囲での下限探索

### 上限探索（Upper Bound）

- `upperBound(int l, int r, CompareFunction comparator)` - 整数範囲での上限探索
- `upperBound(long l, long r, CompareFunction comparator)` - 長整数範囲での上限探索

### 個数（Count）

- `count(int l, int r, CompareFunction comparator)` - 整数範囲で、比較結果が 0 になる値の個数
- `count(long l, long r, CompareFunction comparator)` - 長整数範囲で、比較結果が 0 になる値の個数

### メソッド詳細

#### 包含判定（Contains）

`public static boolean contains(long l, long r, CompareFunction comparator)`

- **引数**：
    - `l` - 探索範囲の下限値（この値を含む）
    - `r` - 探索範囲の上限値（この値を含まない）
    - `comparator` - 比較ロジックを提供する関数インターフェース

- **戻り値**：`[l, r)` に比較結果が 0 になる値があれば `true`
- **例外**：明示的な専用例外はありません（`comparator == null` の場合は実行時に `NullPointerException` が発生する）。
- **使用例**：条件にちょうど一致する値が存在するかを調べる場合に使用します。`int` の引数も受け取れます。

#### 下限探索（Lower Bound）

`public static int lowerBound(int l, int r, CompareFunction comparator)`

- **引数**：
    - `l` - 探索範囲の下限値（この値を含む）
    - `r` - 探索範囲の上限値（この値を含まない）
    - `comparator` - 比較ロジックを提供する関数インターフェース

- **戻り値**：条件を満たす最小の整数。見つからない場合は`~挿入位置`
- **例外**：明示的な専用例外はありません（`comparator == null` の場合は実行時に `NullPointerException` が発生する）。
- **使用例**：条件を満たす最小の値を探索する場合に使用します。

`public static long lowerBound(long l, long r, CompareFunction comparator)`

- **引数**：
    - `l` - 探索範囲の下限値（この値を含む）
    - `r` - 探索範囲の上限値（この値を含まない）
    - `comparator` - 比較ロジックを提供する関数インターフェース

- **戻り値**：条件を満たす最小の長整数。見つからない場合は`~挿入位置`
- **例外**：明示的な専用例外はありません（`comparator == null` の場合は実行時に `NullPointerException` が発生する）。
- **使用例**：大きな数値範囲で条件を満たす最小の値を探索する場合に使用します。

#### 上限探索（Upper Bound）

`public static int upperBound(int l, int r, CompareFunction comparator)`

- **引数**：
    - `l` - 探索範囲の下限値（この値を含む）
    - `r` - 探索範囲の上限値（この値を含まない）
    - `comparator` - 比較ロジックを提供する関数インターフェース

- **戻り値**：条件を満たす最大の整数。見つからない場合は`~挿入位置`
- **例外**：明示的な専用例外はありません（`comparator == null` の場合は実行時に `NullPointerException` が発生する）。
- **使用例**：条件を満たす最大の値を探索する場合に使用します。

`public static long upperBound(long l, long r, CompareFunction comparator)`

- **引数**：
    - `l` - 探索範囲の下限値（この値を含む）
    - `r` - 探索範囲の上限値（この値を含まない）
    - `comparator` - 比較ロジックを提供する関数インターフェース

- **戻り値**：条件を満たす最大の長整数。見つからない場合は`~挿入位置`
- **例外**：明示的な専用例外はありません（`comparator == null` の場合は実行時に `NullPointerException` が発生する）。
- **使用例**：大きな数値範囲で条件を満たす最大の値を探索する場合に使用します。

#### 個数（Count）

`public static int count(int l, int r, CompareFunction comparator)`

- **引数**：
    - `l` - 探索範囲の下限値（この値を含む）
    - `r` - 探索範囲の上限値（この値を含まない）
    - `comparator` - 比較ロジックを提供する関数インターフェース

- **戻り値**：`[l, r)` のうち、比較結果が 0 になる整数の個数。1 つもなければ 0
- **例外**：明示的な専用例外はありません（`comparator == null` の場合は実行時に `NullPointerException` が発生する）。
- **使用例**：条件にちょうど一致する値が何個あるかを求める場合に使用します。上限探索と下限探索の結果の差に 1 を足す計算を、見つからない場合の判定を含めて行います。

`public static long count(long l, long r, CompareFunction comparator)`

- **引数**：
    - `l` - 探索範囲の下限値（この値を含む）
    - `r` - 探索範囲の上限値（この値を含まない）
    - `comparator` - 比較ロジックを提供する関数インターフェース

- **戻り値**：`[l, r)` のうち、比較結果が 0 になる長整数の個数。1 つもなければ 0
- **例外**：明示的な専用例外はありません（`comparator == null` の場合は実行時に `NullPointerException` が発生する）。
- **使用例**：大きな数値範囲で、条件にちょうど一致する値の個数を求める場合に使用します。

## 利用例

[BinarySearchExample.java](../../../test/example/search/BinarySearchExample.java)

## 制約・注意事項

- `CompareFunction`が適切に実装されていないと、正しい結果が得られない場合があります。
- 比較関数は以下のルールに従うこと：
    - 正の値: 対象の値が条件を超過する場合
    - 0: 対象の値が条件にちょうど一致する場合
    - 負の値: 対象の値が条件より小さい場合

- 比較関数は添字について単調（負、0、正の順）であること。`contains` と `count` も同じ前提です。
- 範囲の指定は左閉右開区間（`[l, r)`）で行われます。
- `l == r` の空区間は有効です（`contains` は `false`、`count` は 0、探索は探索失敗になる）。
- 範囲は添字ではなく値の区間であり、`l` が負でも構いません。そのため `Objects.checkFromToIndex` のような範囲検査は行わず、`l > r` でも専用例外は送出されません。
- 探索に失敗した場合の戻り値は`~挿入位置`（`-(挿入位置 + 1)`）となります。挿入位置を取得するには`~戻り値`の計算が必要です。
- `l` が負の範囲では、探索失敗時の戻り値 `~挿入位置` が 0 以上になることがあり、見つかった場合の値と区別できません。`contains` と `count` はこの影響を受けません。
- 比較関数内で例外が発生した場合、その例外はそのまま伝播されます。

## 性能特性

- 時間計算量: $\mathcal{O}(\log N)$（Nは探索範囲のサイズ）
- 空間計算量: $\mathcal{O}(1)$（追加のメモリ使用は定数時間）
- `contains` は比較結果が 0 になる値が見つかった時点で終了します。
- `count` は上限探索と下限探索に加えて比較関数を 1 回呼ぶため、比較関数の呼び出しは約 2 倍になります。
- 最適化: 競技プログラミングでの使用を考慮して最適化されており、高速な実行が可能です。

## 実装履歴

| バージョン番号     | 年月日     | 詳細                                                                                                                                                                                                                                  |
|--------------------|------------|---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2025-04-06 | すべての基本機能を実装（通常探索、上限探索、下限探索）                                                                                                                                                                                |
| **バージョン 1.1** | 2025-04-17 | 例外処理を強化し、nullチェックを追加。比較関数内の例外を適切にハンドル                                                                                                                                                                |
| **バージョン 2.0** | 2025-06-30 | 内部実装を最適化し、各探索タイプ（通常、上限、下限）に特化したメソッドを提供することでパフォーマンスを向上。SearchTypeの列挙型を削除し、コードをよりシンプルかつ効率的に改善                                                          |
| **バージョン 2.1** | 2025-10-13 | 全メソッド引数、ローカル変数に`final`を追加し、不変性を向上                                                                                                                                                                           |
| **バージョン 2.2** | 2026-01-06 | `validateRange` の境界判定を `l > r` のみ不正とし、空区間を有効化。ドキュメントを更新                                                                                                                                                 |
| **バージョン 3.0** | 2026-04-17 | `CompareFunction` の戻り値型を `int` に統一し、`validateRange` と `BSException` の記載を削除して現行実装へ整合                                                                                                                        |
| **バージョン 3.1** | 2026-05-10 | `lowerBound`, `upperBound` の内部メソッドにおいて、バグを修正                                                                                                                                                                         |
| **バージョン 4.0** | 2026-11-17 | `normalSearch` を廃止して `contains` を追加。`lowerBoundSearch` / `upperBoundSearch` を `lowerBound` / `upperBound` に改名。比較結果が 0 になる添字の個数 `count` を追加。メソッドの並び順と `CompareFunction.compare` の引数名を整理 |
| **バージョン 4.1** | 2026-12-19 | 比較関数の条件と負の添字での注意点を Javadoc に集約                                                                                                                                                                                   |
| **バージョン 4.2** | 2026-12-19 | 内部の閉区間を `i, j` に統一                                                                                                                                                                                                          |
