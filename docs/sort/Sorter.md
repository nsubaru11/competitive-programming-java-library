# Sorter 利用ガイド

> [`Sorter`](../../src/lib/sort/Sorter.java) は、整列と、整列に関する操作をまとめる static utility クラスです。現在実装しているのは、昇順ソート、降順ソート、整列済みの判定、転倒数です。

[← README: Sort](./README.md) · ソース: [Sorter.java](../../src/lib/sort/Sorter.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

単一配列の整列、複数の配列を連動させる整列、添字順、重複の除去、転倒数などを扱います。一部のメソッドは未実装です。

## 特徴

- 昇順ソートは `int[]` / `long[]` の全体と半開区間に対応する。`int[]` は値の幅に応じて [`CountingSort`](./CountingSort.md) と [`RadixSort`](./RadixSort.md) を使い分ける
- `char[]` の昇順ソートは、要素数が32以下なら [`InsertionSort`](./InsertionSort.md)、それより多ければ計数ソートを使う
- 降順ソートは `char[]` / `int[]` / `long[]` に対応
- 連動ソートは、2つの配列と、行を連動させる `int[][]` / `long[][]` に対応する。0行目、1行目の順に比べる辞書順で並べ、各行の同じ位置の値を一緒に動かす。`int` の2行は基数ソート、それ以外はマージソートを使う
- 整列済みの判定は `char[]` / `int[]` / `long[]` / `IntArray` / `LongArray` に対応
- 転倒数は `int[]` / `long[]` に対応し、入力配列を変更しない

## 依存関係

- `java.util.Arrays`
- [`lib.util.ArrayUtils`](../ds/arrays/ArrayUtilsGuide.md)
- [`lib.ds.arrays.IntArray`](../../src/lib/ds/arrays/IntArray.java)
- [`lib.ds.arrays.LongArray`](../../src/lib/ds/arrays/LongArray.java)
- [`lib.sort.CountingSort`](./CountingSort.md)
- [`lib.sort.InsertionSort`](./InsertionSort.md)
- [`lib.sort.MergeSort`](./MergeSort.md)
- [`lib.sort.RadixSort`](./RadixSort.md)

## API

### 実装済み

| 種別   | シグネチャ                                                                          | 戻り値    | 説明                                    |
|--------|-------------------------------------------------------------------------------------|-----------|-----------------------------------------|
| Method | `sort(char[] a)` / `sort(char[] a, int l, int r)`                                   | `void`    | char 配列版                             |
| Method | `sort(int[] a)` / `sort(int[] a, int l, int r)`                                     | `void`    | 全体・半開区間を昇順にする              |
| Method | `sort(long[] a)` / `sort(long[] a, int l, int r)`                                   | `void`    | long 配列版                             |
| Method | `sort(int[] x, int[] y)`                                                            | `void`    | 2配列の列を辞書順にする（基数ソート）   |
| Method | `sort(long[] x, long[] y)`                                                          | `void`    | 2配列の列を辞書順にする（マージソート） |
| Method | `sort(int[][] a)` / `sort(long[][] a)`                                              | `void`    | 全行の列を辞書順にする                  |
| Method | `descendingSort(char[] a)` / `descendingSort(int[] a)` / `descendingSort(long[] a)` | `void`    | 配列を降順に並べ替える                  |
| Method | `isSorted(char[] a)` / `isSorted(int[] a)` / `isSorted(long[] a)`                   | `boolean` | 広義昇順かを判定する                    |
| Method | `isSorted(IntArray a)` / `isSorted(LongArray a)`                                    | `boolean` | 配列インターフェース版                  |
| Method | `inversionCount(int[] a)` / `inversionCount(long[] a)`                              | `long`    | 転倒数                                  |

### 未実装

呼び出すと `UnsupportedOperationException` を投げます。

| 種別   | シグネチャ                                                         | 戻り値             | 説明                         |
|--------|--------------------------------------------------------------------|--------------------|------------------------------|
| Method | `argsort(int[] a)` / `argsort(long[] a)`                           | `int[]`            | 値が昇順になる安定な添字順   |
| Method | `permute(int[] a, int[] order)` / `permute(long[] a, int[] order)` | `int[]` / `long[]` | 添字順に並べ替えた新しい配列 |
| Method | `sortedDistinct(int[] a)` / `sortedDistinct(long[] a)`             | `int[]` / `long[]` | 昇順で重複のない新しい配列   |
| Method | `minSwapCount(int[] a)` / `minSwapCount(long[] a)`                 | `int`              | 任意の2要素の交換の最小回数  |

## 利用例

[SorterExample.java](../../test/example/sort/SorterExample.java)

## 制約・注意事項

- `sort` と `descendingSort` は入力配列を直接変更します。`descendingSort` は昇順ソート後に反転します。
- 連動ソートは、各配列（各行）の長さが等しいものとします。`int[][]`・`long[][]` は `a[k][i]` の列 i を1組として扱います。
- `isSorted` は入力配列を変更しません。
- `inversionCount` は入力配列を変更しません。配列をコピーし、マージソートしながら数えます。

## 性能特性

`n` は配列の長さです。

| 操作             | 時間計算量              | 補足                                                                                     |
|------------------|-------------------------|------------------------------------------------------------------------------------------|
| `sort`           | $\mathcal{O}(n)$        | 小さい配列は `Arrays.sort`（`char[]` は `InsertionSort`）、追加メモリは $\mathcal{O}(n)$ |
| 連動の `sort`    | $\mathcal{O}(n \log n)$ | `int` の2行は $\mathcal{O}(n)$。追加メモリは $\mathcal{O}(n)$                            |
| `descendingSort` | $\mathcal{O}(n \log n)$ | 整列と反転。大きい `char[]`・`int[]`・`long[]` は $\mathcal{O}(n)$                       |
| `isSorted`       | $\mathcal{O}(n)$        | 追加メモリは $\mathcal{O}(1)$                                                            |
| `inversionCount` | $\mathcal{O}(n \log n)$ | 追加メモリは $\mathcal{O}(n)$                                                            |

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                    |
|--------------------|------------|-----------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2026-12-06 | `ArrayUtils` から `descendingSort`・`isSorted` を移し、`Sorter` を新規追加              |
| **バージョン 2.0** | 2026-12-10 | `inversionCount` を実装                                                                 |
| **バージョン 3.0** | 2026-12-11 | `sort` の `int[]` / `long[]` の版を実装し、`int[]` は計数ソートと基数ソートを使い分ける |
| **バージョン 4.0** | 2026-12-11 | `sort` の `char[]` 版を追加                                                             |
| **バージョン 5.0** | 2026-12-17 | 連動ソート（2配列と `int[][]`・`long[][]`）を実装                                       |
