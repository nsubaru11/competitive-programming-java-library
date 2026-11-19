# Binary Search

## 概要

二分探索は、ソートされた配列や特定の条件を満たす値の範囲を効率的に検索するアルゴリズムです。
このライブラリでは、汎用的な二分探索の実装を提供しています。

## クラス一覧

| クラス              | 用途                                                                           | Guide                                                 | ソース                                                              | 利用例                                                                | テスト                                                       |
|---------------------|--------------------------------------------------------------------------------|-------------------------------------------------------|---------------------------------------------------------------------|-----------------------------------------------------------------------|--------------------------------------------------------------|
| `ArrayBinarySearch` | ソート済み配列に対する効率的な二分探索を提供                                   | [ArrayBinarySearchGuide](./ArrayBinarySearchGuide.md) | [ArrayBinarySearch](../../../src/lib/search/ArrayBinarySearch.java) | [Example](../../../test/example/search/ArrayBinarySearchExample.java) | [Unit](../../../test/unit/search/ArrayBinarySearchTest.java) |
| `BinarySearch`      | 整数範囲内で特定の条件を満たす値を効率的に検索するための汎用的な二分探索クラス | [BinarySearchGuide](./BinarySearchGuide.md)           | [BinarySearch](../../../src/lib/search/BinarySearch.java)           | [Example](../../../test/example/search/BinarySearchExample.java)      | [Unit](../../../test/unit/search/BinarySearchTest.java)      |

## 実装クラス

### [BinarySearch](../../../src/lib/search/BinarySearch.java)

- **用途**: 整数範囲内で特定の条件を満たす値を効率的に検索するための汎用的な二分探索クラス
- **特徴**:
    - ユーザー定義の比較関数を使用して柔軟な探索が可能
    - 整数型 (int) と長整数型 (long) の両方をサポート
    - 包含判定 `contains`、下限探索 `lowerBound`、上限探索 `upperBound` と、一致する値の個数を求める `count` を提供
    - 比較関数 `CompareFunction` は `int compare(long i)` を採用
    - 高速化のため、専用例外クラスを省略した軽量実装

### [ArrayBinarySearch](../../../src/lib/search/ArrayBinarySearch.java)

- **用途**: ソート済み配列に対する効率的な二分探索を提供
- **特徴**:
    - 複数のデータ型 (`int[]`, `long[]`, `double[]`, `Comparable<T>[]`, `IntArray`, `LongArray`) に対応
    - 探索範囲の指定が可能
    - `contains` による包含判定と `count` による出現数取得、値が `[l, r)` に入る要素数の取得に対応
    - 重複値がある場合、`lowerBound` は一致する左端インデックス、`upperBound` は一致する右端インデックスを返却

## 注意事項

- 見つからなかった場合は、`-(挿入位置 + 1)` の形式で挿入位置を返します。
- 比較関数は、現在のインデックスと目標の関係に応じて次の値を返します。
    - 負の値: 現在のインデックスが目標より小さい場合
    - 0: 現在のインデックスが目標と一致する場合
    - 正の値: 現在のインデックスが目標より大きい場合
- ここでいう上限探索[UpperBound]（下限探索[LowerBound]）というのは、特定の条件を満たしている区間の最大値（最小値）を、取得するというものです。
- `BinarySearch` は引数を検証しません。範囲が添字ではなく値の区間であり、`l` が負でもよいためです。
- `ArrayBinarySearch` の区間指定版は、`Objects.checkFromToIndex` で区間だけを検査します。独自の `validateRange` と専用 `BSException` は、どちらのクラスも提供していません。

## 更新履歴

- **v3.0 (2026-04-17)**: `origin/main` との差分を反映。`BinarySearch` の `CompareFunction` を `int` 戻り値へ統一し、
  `validateRange`/`BSException` 依存を削除。`ArrayBinarySearch` も同様に軽量化された現在実装に合わせて説明を更新し、重複値時の lower/upper の意味を明記。
- **v4.0 (2026-07-31)**: `ArrayBinarySearch.normalSearch` を廃止し、配列版の包含判定を `Arrays.binarySearch` へ委譲。
  `IntArray` / `LongArray` の下限・上限探索、包含判定、カウントを追加。
- **v5.0 (2026-11-17)**: `ArrayBinarySearch` に、値が `[l, r)` に入る要素数 `count(a, l, r)` を全型で追加。
  `ArrayBinarySearch` の区間指定版に `Objects.checkFromToIndex` による範囲検査を追加。
  `BinarySearch` の `normalSearch` を廃止して `contains` を追加し、比較結果が 0 になる添字の個数 `count` を追加。
  両クラスの `lowerBoundSearch` / `upperBoundSearch` を `lowerBound` / `upperBound` に改名。
