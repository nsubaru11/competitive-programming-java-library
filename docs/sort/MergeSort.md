# MergeSort 利用ガイド

> [`MergeSort`](../../src/lib/sort/MergeSort.java) は、再帰を使わないマージソートと、マージソートによる転倒数の計算をまとめた static utility クラスです。

[← README: Sort](./README.md) · ソース: [MergeSort.java](../../src/lib/sort/MergeSort.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

16要素ごとのブロックを挿入ソートで整列し、ブロックの幅を2倍にしながら隣り合う2つを併合します。併合の前に、左のブロックの最後が右のブロックの先頭以下なら、整列済みとして飛ばします。`sortAndCount` は、併合で右の要素を先に取るたびに、左に残っている要素の個数を足します。以下、`n` は並べ替える要素数です。

## 特徴

- 安定ソートです。
- 最悪の場合も $\mathcal{O}(n \log n)$ です。
- 整列済みの入力では $\mathcal{O}(n)$ です。

## 依存関係

- `java.util.Arrays`
- `java.util.Objects`
- [`lib.util.function.IntComparator`・`LongComparator`](../util/function/README.md)
- [`lib.sort.InsertionSort`](./InsertionSort.md)

## API

| 種別   | シグネチャ                                                                            | 戻り値 | 説明                                                                |
|--------|---------------------------------------------------------------------------------------|--------|---------------------------------------------------------------------|
| Method | `sort(int[] a)` / `sort(long[] a)`                                                    | `void` | 昇順に並べ替える                                                    |
| Method | `sort(int[] a, int l, int r)` / `sort(long[] a, int l, int r)`                        | `void` | 上の半開区間 `[l, r)` 版                                            |
| Method | `sort(int[] a, IntComparator c)` / `sort(int[] a, int l, int r, IntComparator c)`     | `void` | 比較関数が負を返す側を先にして並べ替える                            |
| Method | `sort(long[] a, LongComparator c)` / `sort(long[] a, int l, int r, LongComparator c)` | `void` | 上の long 版                                                        |
| Method | `sortLinked(int[][] a)` / `sortLinked(long[][] a)`                                    | `void` | `a[k][i]` の位置 i を、a[0]、a[1]、… の順に比べる辞書順で並べ替える |
| Method | `sortLinked(int[][] a, int l, int r)` / `sortLinked(long[][] a, int l, int r)`        | `void` | 上の半開区間 `[l, r)` 版                                            |
| Method | `inversionCount(int[] a)` / `inversionCount(long[] a)`                                | `long` | 転倒数を返す（配列は変更しない）                                    |
| Method | `inversionCount(int[] a, int l, int r)` / `inversionCount(long[] a, int l, int r)`    | `long` | 上の半開区間 `[l, r)` 版                                            |
| Method | `sortAndCount(int[] a)` / `sortAndCount(long[] a)`                                    | `long` | 昇順に並べ替え、並べ替え前の転倒数を返す                            |
| Method | `sortAndCount(int[] a, int l, int r)` / `sortAndCount(long[] a, int l, int r)`        | `long` | 上の半開区間 `[l, r)` 版                                            |

## 利用例

[MergeSortExample.java](../../test/example/sort/MergeSortExample.java)

## 制約・注意事項

- `sort` と `sortAndCount` は、入力配列を直接変更します。
- `inversionCount` は、区間をコピーするので入力配列を変更しません。
- 対応する型は `int[]` と `long[]` です。比較関数を受け取る `sort` は `int[]`（`IntComparator`）と `long[]`（`LongComparator`）に対応します。比較関数が同順位とした要素は、元の順序のままです。
- `sortLinked` は、複数の配列を連動させる `int[][]`・`long[][]` の版です。各配列の長さが等しく、1本以上あるものとします。全配列の同じ位置の値を一緒に動かし、a[0] から順に比べて、最初に値が違った配列で大小を決めます。
- `sortLinked` の作業用の配列は、配列の本数 × 左側の連の最大の長さです。
- 範囲は半開区間 `[l, r)` です。範囲外を指定すると `IndexOutOfBoundsException` を投げます。
- 転倒数は、`i < j && a[i] > a[j]` を満たす組の個数です。
- 転倒数だけが必要な場合は、通常は入口の [`Sorter`](./Sorter.md) の `inversionCount` を使います。
- 作業用の配列を、呼び出しごとに確保します。

## 性能特性

| 操作                   | 最良             | 平均                    | 最悪                    |
|------------------------|------------------|-------------------------|-------------------------|
| `sort`・`sortAndCount` | $\mathcal{O}(n)$ | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n \log n)$ |
| `inversionCount`       | $\mathcal{O}(n)$ | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n \log n)$ |

- **空間計算量**: $\mathcal{O}(n)$

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                                                     |
|--------------------|------------|--------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2025-04-07 | 新規追加                                                                                                                 |
| **バージョン 2.0** | 2026-12-10 | `mergeSort` を `sort` に改名してボトムアップ方式に変更し、`long[]` 版、範囲指定、`inversionCount`、`sortAndCount` を追加 |
| **バージョン 3.0** | 2026-12-17 | `sort` に、複数の行を辞書順で連動させる `int[][]`・`long[][]` の版を追加                                                 |
| **バージョン 3.1** | 2026-12-18 | `Math`・`Arrays` を static import にし、Javadoc をクラスに集約                                                           |
| **バージョン 4.0** | 2026-12-19 | 連動版を `sortLinked` に改名し、`IntComparator` を受け取る `sort(int[])` を追加                                          |
| **バージョン 4.1** | 2026-12-19 | `LongComparator` を受け取る `sort(long[])` を追加                                                                        |
| **バージョン 4.2** | 2026-12-19 | 区間の端点の説明を共通の命名規約に集約                                                                                   |
