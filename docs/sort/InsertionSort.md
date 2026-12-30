# InsertionSort 利用ガイド

> [`InsertionSort`](../../src/lib/sort/InsertionSort.java) は、挿入ソートと、並べ替えながら転倒数を数える `sortAndCount` をまとめた static utility クラスです。

[← README: Sort](./README.md) · ソース: [InsertionSort.java](../../src/lib/sort/InsertionSort.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

先頭から順に、要素を整列済みの部分の正しい位置へ挿入します。`sortAndCount` は、挿入のために後ろへずらした要素の総数を数えます。この総数は、転倒数と一致します。以下、`n` は並べ替える要素数です。

## 特徴

- 安定ソートです。
- 小さい配列と、ほぼ整列済みの配列では高速です。

## 依存関係

- `java.util.Objects`
- [`lib.util.function.IntComparator`](../../src/lib/util/function/IntComparator.java)
- [`lib.util.function.LongComparator`](../../src/lib/util/function/LongComparator.java)

## API

| 種別   | シグネチャ                                                                                      | 戻り値 | 説明                                               |
|--------|-------------------------------------------------------------------------------------------------|--------|----------------------------------------------------|
| Method | `sort(char[] a)` / `sort(int[] a)` / `sort(long[] a)`                                           | `void` | 昇順に並べ替える                                   |
| Method | `sort(char[] a, int l, int r)` / `sort(int[] a, int l, int r)` / `sort(long[] a, int l, int r)` | `void` | 上の半開区間 `[l, r)` 版                           |
| Method | `sortLinked(int[][] a)` / `sortLinked(long[][] a)`                                              | `void` | 位置の組を辞書順に並べ替える（全配列を連動させる） |
| Method | `sortLinked(int[][] a, int l, int r)` / `sortLinked(long[][] a, int l, int r)`                  | `void` | 上の半開区間 `[l, r)` 版                           |
| Method | `sortAndCount(int[] a)` / `sortAndCount(long[] a)`                                              | `long` | 昇順に並べ替え、並べ替え前の転倒数を返す           |
| Method | `sortAndCount(int[] a, int l, int r)` / `sortAndCount(long[] a, int l, int r)`                  | `long` | 上の半開区間 `[l, r)` 版                           |

## 利用例

[InsertionSortExample.java](../../test/example/sort/InsertionSortExample.java)

## 制約・注意事項

- `sort` と `sortAndCount` は、入力配列を直接変更します。入力配列を変えずに転倒数だけが要るときは、[`MergeSort`](./MergeSort.md) の `inversionCount` を使ってください。
- `sort` は `char[]`・`int[]`・`long[]` に、`sortAndCount` は `int[]`・`long[]` に対応します。複数の配列を連動させる `sortLinked` は `int[][]`・`long[][]` に対応します（各配列の長さは等しいものとします）。
- 範囲は半開区間 `[l, r)` です。範囲外を指定すると `IndexOutOfBoundsException` を投げます。
- 転倒数は、`i < j && a[i] > a[j]` を満たす組の個数です。
- 要素数が多く、整列されていない配列には [`MergeSort`](./MergeSort.md) を使ってください。

## 性能特性

| 操作                   | 最良             | 平均               | 最悪               |
|------------------------|------------------|--------------------|--------------------|
| `sort`・`sortAndCount` | $\mathcal{O}(n)$ | $\mathcal{O}(n^2)$ | $\mathcal{O}(n^2)$ |

- **空間計算量**: $\mathcal{O}(1)$

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                               |
|--------------------|------------|----------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2025-04-07 | 新規追加                                                                                           |
| **バージョン 2.0** | 2026-12-10 | `insertionSort` を `sort` に改名し、`long[]` 版、範囲指定、`inversionCount`、`sortAndCount` を追加 |
| **バージョン 3.0** | 2026-12-11 | `sort` に `char[]` 版を追加                                                                        |
| **バージョン 4.0** | 2026-12-17 | `sort` に、複数の行を辞書順で連動させる `int[][]`・`long[][]` の版を追加                           |
| **バージョン 5.0** | 2026-12-18 | `inversionCount` を削除（`MergeSort.inversionCount` を使う）。変数名と Javadoc を整理              |
| **バージョン 6.0** | 2026-12-19 | 連動版を `sortLinked` に改名                                                                       |
| **バージョン 6.1** | 2026-12-19 | 区間の端点の説明を共通の命名規約に集約                                                             |
