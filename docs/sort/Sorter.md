# Sorter 利用ガイド

> [`Sorter`](../../src/lib/sort/Sorter.java) は、整列と、整列に関する操作をまとめる static utility クラスです。現在実装しているのは、昇順ソート、降順ソート、連動ソート、添字順、重複の除去、整列済みの判定、転倒数、最小交換回数です。

[← README: Sort](./README.md) · ソース: [Sorter.java](../../src/lib/sort/Sorter.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

単一配列の整列、複数の配列を連動させる整列、添字順、重複の除去、転倒数、最小交換回数などを扱います。

## 特徴

- 昇順ソートは `int[]` / `long[]` の全体と半開区間に対応する。`int[]` は値の幅に応じて [`CountingSort`](./CountingSort.md) と [`RadixSort`](./RadixSort.md) を使い分ける
- `char[]` の昇順ソートは、要素数が32以下なら [`InsertionSort`](./InsertionSort.md)、それより多ければ計数ソートを使う
- 降順ソートは `char[]` / `int[]` / `long[]` に対応
- 連動ソート（`sortLinked`）は、2つの配列と、複数の配列をまとめた `int[][]` / `long[][]` に対応する。`a[k][i]` の位置 i を1組として、`a[0]`、`a[1]`、… の順に比べる辞書順で並べ、全配列の同じ位置の値を一緒に動かす。2本の `int[]` は基数ソート、それ以外はマージソートを使う
- `int[]` / `long[]` の `sort` は、比較関数（`IntComparator` / `LongComparator`）を受け取る版も持つ。マージソートなので安定で、同順位は元の順序のままになる。比較関数なしの版より遅いが、標準ライブラリで `Integer[]` と `Comparator` を使う書き方より速い
- 連動ソートは、比較関数（`IntComparator`）を受け取る版も持つ。並べ替え前の位置 i と j を渡し、負を返した側を先にする。比較関数なしの版より遅いが、添字を `Integer[]` に詰めて整列する書き方よりは速い
- `argsort` は `int[]` / `long[]` に対応し、昇順になる添字の配列を返す。同じ値は添字の昇順で、入力配列を変更しない。`int[]` は値と添字を1つの `long` にまとめて整列する。`long[]` は値の幅が小さければ同様にまとめ、大きければ添字をマージソートで整列する
- `permute` は `res[i] = a[order[i]]` となる新しい配列を返し、`argsort` の結果と組み合わせて整列済みの配列を作れる
- `sortedDistinct` は、昇順で重複のない新しい配列を返す
- `minSwapCount` は、任意の2要素の交換で昇順にする最小回数を返す。要素がすべて異なるものとし、`argsort` の結果の巡回を数えて `n - (巡回の個数)` を求める。入力配列は変更しない
- 整列済みの判定は `char[]` / `int[]` / `long[]` / `IntArray` / `LongArray` に対応
- 転倒数は `int[]` / `long[]` に対応し、入力配列を変更しない

## 依存関係

- `java.util.Arrays`
- [`lib.util.function.IntComparator`・`LongComparator`](../util/function/README.md)
- [`lib.util.ArrayUtils`](../ds/arrays/ArrayUtilsGuide.md)
- [`lib.ds.arrays.IntArray`](../../src/lib/ds/arrays/IntArray.java)
- [`lib.ds.arrays.LongArray`](../../src/lib/ds/arrays/LongArray.java)
- [`lib.sort.CountingSort`](./CountingSort.md)
- [`lib.sort.InsertionSort`](./InsertionSort.md)
- [`lib.sort.MergeSort`](./MergeSort.md)
- [`lib.sort.RadixSort`](./RadixSort.md)

## API

### 実装済み

| 種別   | シグネチャ                                                                                          | 戻り値             | 説明                                          |
|--------|-----------------------------------------------------------------------------------------------------|--------------------|-----------------------------------------------|
| Method | `sort(char[] a)` / `sort(char[] a, int l, int r)`                                                   | `void`             | char 配列版                                   |
| Method | `sort(int[] a)` / `sort(int[] a, int l, int r)`                                                     | `void`             | 全体・半開区間を昇順にする                    |
| Method | `sort(int[] a, IntComparator c)` / `sort(int[] a, int l, int r, IntComparator c)`                   | `void`             | 比較関数の順に並べ替える（安定）              |
| Method | `sort(long[] a)` / `sort(long[] a, int l, int r)`                                                   | `void`             | long 配列版                                   |
| Method | `sortLinked(int[] x, int[] y)`                                                                      | `void`             | 2配列の位置の組を辞書順にする（基数ソート）   |
| Method | `sortLinked(long[] x, long[] y)`                                                                    | `void`             | 2配列の位置の組を辞書順にする（マージソート） |
| Method | `sortLinked(int[][] a)` / `sortLinked(long[][] a)`                                                  | `void`             | 全配列の位置の組を辞書順にする                |
| Method | `sortLinked(int[] x, int[] y, IntComparator c)` / `sortLinked(long[] x, long[] y, IntComparator c)` | `void`             | 2配列を、位置を比べる比較関数の順にする       |
| Method | `sortLinked(int[][] a, IntComparator c)` / `sortLinked(long[][] a, IntComparator c)`                | `void`             | 全配列を、位置を比べる比較関数の順にする      |
| Method | `descendingSort(char[] a)` / `descendingSort(int[] a)` / `descendingSort(long[] a)`                 | `void`             | 配列を降順に並べ替える                        |
| Method | `isSorted(char[] a)` / `isSorted(int[] a)` / `isSorted(long[] a)`                                   | `boolean`          | 広義昇順かを判定する                          |
| Method | `isSorted(IntArray a)` / `isSorted(LongArray a)`                                                    | `boolean`          | 配列インターフェース版                        |
| Method | `argsort(int[] a)` / `argsort(long[] a)`                                                            | `int[]`            | 値が昇順になる安定な添字順                    |
| Method | `permute(int[] a, int[] order)` / `permute(long[] a, int[] order)`                                  | `int[]` / `long[]` | 添字順に並べ替えた新しい配列                  |
| Method | `sortedDistinct(int[] a)` / `sortedDistinct(long[] a)`                                              | `int[]` / `long[]` | 昇順で重複のない新しい配列                    |
| Method | `minSwapCount(int[] a)` / `minSwapCount(long[] a)`                                                  | `int`              | 任意の2要素の交換の最小回数                   |
| Method | `inversionCount(int[] a)` / `inversionCount(long[] a)`                                              | `long`             | 転倒数                                        |

## 利用例

[SorterExample.java](../../test/example/sort/SorterExample.java)

## 制約・注意事項

- `sort` と `descendingSort` は入力配列を直接変更します。`descendingSort` は昇順ソート後に反転します。
- 連動ソートは、各配列の長さが等しいものとします。`int[][]`・`long[][]` は `a[k][i]` の位置 i を1組として扱い、`a[0]` から順に比べて、最初に値が違った配列で大小を決めます。
- 連動ソートの比較関数には、並べ替え前の位置を渡します。比較の間は配列を変更せず、同順位の位置は元の順序のままです。位置の整列にマージソートを使うので、追加メモリは $\mathcal{O}(n)$ です。
- `minSwapCount` は、要素がすべて異なるものとします。重複があると、最小の回数になりません。入力配列は変更しません。
- `argsort` と `permute` は入力配列を変更しません。`permute` の `a` と `order` は長さが等しいものとします。
- `isSorted` は入力配列を変更しません。
- `inversionCount` は入力配列を変更しません。配列をコピーし、マージソートしながら数えます。

## 性能特性

`n` は配列の長さです。

| 操作             | 時間計算量              | 補足                                                                                                                             |
|------------------|-------------------------|----------------------------------------------------------------------------------------------------------------------------------|
| `sort`           | $\mathcal{O}(n)$        | 小さい配列は `Arrays.sort`（`char[]` は `InsertionSort`）、追加メモリは $\mathcal{O}(n)$。比較関数付きは $\mathcal{O}(n \log n)$ |
| `sortLinked`     | $\mathcal{O}(n \log n)$ | 2本の `int[]` は $\mathcal{O}(n)$。比較関数付きは比較の回数が $\mathcal{O}(n \log n)$。追加メモリは $\mathcal{O}(n)$             |
| `descendingSort` | $\mathcal{O}(n \log n)$ | 整列と反転。大きい `char[]`・`int[]`・`long[]` は $\mathcal{O}(n)$                                                               |
| `argsort`        | $\mathcal{O}(n \log n)$ | `int[]` と、値の幅が小さい `long[]` は $\mathcal{O}(n)$。追加メモリは $\mathcal{O}(n)$                                           |
| `permute`        | $\mathcal{O}(n)$        | 追加メモリは $\mathcal{O}(n)$                                                                                                    |
| `sortedDistinct` | $\mathcal{O}(n)$        | 整列してから重複を詰める。追加メモリは $\mathcal{O}(n)$                                                                          |
| `minSwapCount`   | $\mathcal{O}(n \log n)$ | `argsort` で整列してから巡回を数える。`int[]` と、値の幅が小さい `long[]` は $\mathcal{O}(n)$。追加メモリは $\mathcal{O}(n)$     |
| `isSorted`       | $\mathcal{O}(n)$        | 追加メモリは $\mathcal{O}(1)$                                                                                                    |
| `inversionCount` | $\mathcal{O}(n \log n)$ | 追加メモリは $\mathcal{O}(n)$                                                                                                    |

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                                                          |
|--------------------|------------|-------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2026-12-06 | `ArrayUtils` から `descendingSort`・`isSorted` を移し、`Sorter` を新規追加                                                    |
| **バージョン 2.0** | 2026-12-10 | `inversionCount` を実装                                                                                                       |
| **バージョン 3.0** | 2026-12-11 | `sort` の `int[]` / `long[]` の版を実装し、`int[]` は計数ソートと基数ソートを使い分ける                                       |
| **バージョン 4.0** | 2026-12-11 | `sort` の `char[]` 版を追加                                                                                                   |
| **バージョン 5.0** | 2026-12-17 | 連動ソート（2配列と `int[][]`・`long[][]`）を実装                                                                             |
| **バージョン 5.1** | 2026-12-18 | 整列済みの先頭の確認を `RadixSort` に任せ、`char[]` は `CountingSort.sort` を呼ぶ形にした。Javadoc をクラスに集約             |
| **バージョン 6.0** | 2026-12-19 | 連動ソートを `sortLinked` に改名し、`sort(int[][])`・`sort(long[][])` を削除。位置を比べる `IntComparator` を受け取る版を追加 |
| **バージョン 6.1** | 2026-12-19 | `sort` に、`IntComparator` / `LongComparator` を受け取る `int[]` / `long[]` の版を追加                                        |
| **バージョン 6.2** | 2026-12-19 | `int[]` を `Arrays.sort` に任せる大きさを、1024個以下から64個以下に変更                                                       |
| **バージョン 6.3** | 2026-12-19 | 未実装の操作の説明をガイドに集約                                                                                              |
| **バージョン 6.4** | 2026-12-19 | 区間の端点の説明を共通の命名規約に集約                                                                                        |
| **バージョン 7.0** | 2026-12-20 | `argsort` を実装。`permute`・`sortedDistinct` を実装済みとして記載                                                            |
| **バージョン 8.0** | 2026-12-21 | `minSwapCount` を実装し、未実装の操作がなくなった                                                                             |
