# ArrayBinarySearch 利用ガイド

> `ArrayBinarySearch` は、昇順ソート済みの配列に対して下限探索、上限探索、包含判定、出現数の取得、値が範囲に入る要素数の取得を行うユーティリティクラスです。

[← README: Binary Search](./README.md) · ソース: [ArrayBinarySearch.java](../../../src/lib/search/ArrayBinarySearch.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

プリミティブ配列、`Comparable` 配列、`IntArray`、`LongArray` に対応し、配列全体または半開区間 `[l, r)` を探索できます。

## 特徴

- `lowerBound` は目標値と一致する左端のインデックスを返却
- `upperBound` は目標値と一致する右端のインデックスを返却
- 一致する値がない場合は `-(挿入位置 + 1)` を返却
- `contains` は目標値の有無、`count(a, v)` は目標値の出現数を返却
- `count(a, l, r)` は値が `[l, r)` に入る要素数を返却（`l`, `r` は添字ではなく値）
- `int[]`, `long[]`, `double[]`, `Comparable[]`, `IntArray`, `LongArray` に対応
- 範囲指定オーバーロードは半開区間 `[l, r)` を探索し、区間を `Objects.checkFromToIndex` で検査

## 依存関係

- `java.util.Arrays`
- `java.util.Objects`
- [`lib.ds.arrays.IntArray`](../../../src/lib/ds/arrays/IntArray.java)
- [`lib.ds.arrays.LongArray`](../../../src/lib/ds/arrays/LongArray.java)

## API

各メソッドには配列全体を対象とする形式と、`l`, `r` を受け取って `[l, r)` を対象とする形式があります。
ただし `count(a, l, r)`（引数が配列と 2 つの値）は例外で、`l`, `r` は添字ではなく、数える値の範囲 `[l, r)` を表します。

### 1. `int[]`

| メソッド                                   | 戻り値    | 説明                                 |
|--------------------------------------------|-----------|--------------------------------------|
| `contains(int[] a, int v)`                 | `boolean` | 目標値が含まれるか                   |
| `contains(int[] a, int l, int r, int v)`   | `boolean` | 範囲指定版                           |
| `lowerBound(int[] a, int v)`               | `int`     | 一致する左端、なければ挿入位置の補数 |
| `lowerBound(int[] a, int l, int r, int v)` | `int`     | 範囲指定版                           |
| `upperBound(int[] a, int v)`               | `int`     | 一致する右端、なければ挿入位置の補数 |
| `upperBound(int[] a, int l, int r, int v)` | `int`     | 範囲指定版                           |
| `count(int[] a, int v)`                    | `int`     | 目標値の出現数                       |
| `count(int[] a, int l, int r)`             | `int`     | 値が [l, r) に入る要素数             |
| `count(int[] a, int l, int r, int v)`      | `int`     | 範囲指定版                           |

### 2. `long[]`

| メソッド                                     | 戻り値    | 説明                                 |
|----------------------------------------------|-----------|--------------------------------------|
| `contains(long[] a, long v)`                 | `boolean` | 目標値が含まれるか                   |
| `contains(long[] a, int l, int r, long v)`   | `boolean` | 範囲指定版                           |
| `lowerBound(long[] a, long v)`               | `int`     | 一致する左端、なければ挿入位置の補数 |
| `lowerBound(long[] a, int l, int r, long v)` | `int`     | 範囲指定版                           |
| `upperBound(long[] a, long v)`               | `int`     | 一致する右端、なければ挿入位置の補数 |
| `upperBound(long[] a, int l, int r, long v)` | `int`     | 範囲指定版                           |
| `count(long[] a, long v)`                    | `int`     | 目標値の出現数                       |
| `count(long[] a, long l, long r)`            | `int`     | 値が [l, r) に入る要素数             |
| `count(long[] a, int l, int r, long v)`      | `int`     | 範囲指定版                           |

### 3. `double[]`

| メソッド                                         | 戻り値    | 説明                                 |
|--------------------------------------------------|-----------|--------------------------------------|
| `contains(double[] a, double v)`                 | `boolean` | 目標値が含まれるか                   |
| `contains(double[] a, int l, int r, double v)`   | `boolean` | 範囲指定版                           |
| `lowerBound(double[] a, double v)`               | `int`     | 一致する左端、なければ挿入位置の補数 |
| `lowerBound(double[] a, int l, int r, double v)` | `int`     | 範囲指定版                           |
| `upperBound(double[] a, double v)`               | `int`     | 一致する右端、なければ挿入位置の補数 |
| `upperBound(double[] a, int l, int r, double v)` | `int`     | 範囲指定版                           |
| `count(double[] a, double v)`                    | `int`     | 目標値の出現数                       |
| `count(double[] a, double l, double r)`          | `int`     | 値が [l, r) に入る要素数             |
| `count(double[] a, int l, int r, double v)`      | `int`     | 範囲指定版                           |

### 4. `Comparable[]`

| メソッド                               | 戻り値    | 説明                                 |
|----------------------------------------|-----------|--------------------------------------|
| `contains(T[] a, T v)`                 | `boolean` | 目標値が含まれるか                   |
| `contains(T[] a, int l, int r, T v)`   | `boolean` | 範囲指定版                           |
| `lowerBound(T[] a, T v)`               | `int`     | 一致する左端、なければ挿入位置の補数 |
| `lowerBound(T[] a, int l, int r, T v)` | `int`     | 範囲指定版                           |
| `upperBound(T[] a, T v)`               | `int`     | 一致する右端、なければ挿入位置の補数 |
| `upperBound(T[] a, int l, int r, T v)` | `int`     | 範囲指定版                           |
| `count(T[] a, T v)`                    | `int`     | 目標値の出現数                       |
| `count(T[] a, T l, T r)`               | `int`     | 値が [l, r) に入る要素数             |
| `count(T[] a, int l, int r, T v)`      | `int`     | 範囲指定版                           |

各 `T` は `Comparable<? super T>` を実装している必要があります。

### 5. `IntArray`

| メソッド                                      | 戻り値    | 説明                                 |
|-----------------------------------------------|-----------|--------------------------------------|
| `contains(IntArray a, int v)`                 | `boolean` | 目標値が含まれるか                   |
| `contains(IntArray a, int l, int r, int v)`   | `boolean` | 範囲指定版                           |
| `lowerBound(IntArray a, int v)`               | `int`     | 一致する左端、なければ挿入位置の補数 |
| `lowerBound(IntArray a, int l, int r, int v)` | `int`     | 範囲指定版                           |
| `upperBound(IntArray a, int v)`               | `int`     | 一致する右端、なければ挿入位置の補数 |
| `upperBound(IntArray a, int l, int r, int v)` | `int`     | 範囲指定版                           |
| `count(IntArray a, int v)`                    | `int`     | 目標値の出現数                       |
| `count(IntArray a, int l, int r)`             | `int`     | 値が [l, r) に入る要素数             |
| `count(IntArray a, int l, int r, int v)`      | `int`     | 範囲指定版                           |

### 6. `LongArray`

| メソッド                                        | 戻り値    | 説明                                 |
|-------------------------------------------------|-----------|--------------------------------------|
| `contains(LongArray a, long v)`                 | `boolean` | 目標値が含まれるか                   |
| `contains(LongArray a, int l, int r, long v)`   | `boolean` | 範囲指定版                           |
| `lowerBound(LongArray a, long v)`               | `int`     | 一致する左端、なければ挿入位置の補数 |
| `lowerBound(LongArray a, int l, int r, long v)` | `int`     | 範囲指定版                           |
| `upperBound(LongArray a, long v)`               | `int`     | 一致する右端、なければ挿入位置の補数 |
| `upperBound(LongArray a, int l, int r, long v)` | `int`     | 範囲指定版                           |
| `count(LongArray a, long v)`                    | `int`     | 目標値の出現数                       |
| `count(LongArray a, long l, long r)`            | `int`     | 値が [l, r) に入る要素数             |
| `count(LongArray a, int l, int r, long v)`      | `int`     | 範囲指定版                           |

## 利用例

[ArrayBinarySearchExample.java](../../../test/example/search/ArrayBinarySearchExample.java)

## 制約・注意事項

- 探索対象は昇順にソート済みであることを前提とします。
- 範囲指定版は半開区間 `[l, r)` を対象とします。
- `lowerBound` / `upperBound` で値が見つからない場合、戻り値の補数 `~result` が挿入位置です。
- `contains` / `count` は値が見つからない場合、それぞれ `false` / `0` を返します。
- `count(a, l, r)` の `l`, `r` は値であり、`l <= r` とします。`l`, `r` が配列に存在しなくても構いません。`double` では `NaN` を扱いません。
- 範囲指定版 `count(a, l, r, v)` の `l`, `r` は添字です。引数の個数と型で区別します。
- 区間指定版は `Objects.checkFromToIndex` で区間を検査し、`[0, 配列の長さ)` に収まらないか `l > r` なら `IndexOutOfBoundsException` を投げます。
- 区間以外の引数（昇順であること、`null` でないこと）は検証しません。

## 性能特性

- `lowerBound`, `upperBound`, `contains`: 時間 $\mathcal{O}(\log n)$、追加メモリ $\mathcal{O}(1)$
- `count`（出現数、値範囲とも）: 時間 $\mathcal{O}(\log n)$、追加メモリ $\mathcal{O}(1)$。$n$ は探索対象の要素数。値範囲版は下限探索を 2 回行います。

## 実装履歴

| バージョン番号     | 年月日     | 詳細                                                                                                                                                                                                                                               |
|--------------------|------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2025-03-29 | 通常の二分探索、下限探索、上限探索を初回実装                                                                                                                                                                                                       |
| **バージョン 1.1** | 2025-04-06 | `int[]`, `long[]`, `double[]`, `Comparable[]` に対応                                                                                                                                                                                               |
| **バージョン 1.2** | 2025-04-17 | 例外処理とnullチェックを追加                                                                                                                                                                                                                       |
| **バージョン 2.0** | 2025-06-30 | 各探索方式に特化した実装へ再構成し、`SearchType` を削除                                                                                                                                                                                            |
| **バージョン 2.1** | 2025-10-13 | 引数とローカル変数へ `final` を追加                                                                                                                                                                                                                |
| **バージョン 2.2** | 2026-01-06 | 空区間を有効化                                                                                                                                                                                                                                     |
| **バージョン 3.0** | 2026-04-17 | `BSException` と明示的な範囲検証を削除し、下限・上限探索の意味を明確化                                                                                                                                                                             |
| **バージョン 4.0** | 2026-07-31 | `normalSearch` を廃止し、`contains` の配列版を `Arrays.binarySearch` へ委譲。`IntArray` / `LongArray` の全探索APIを追加                                                                                                                            |
| **バージョン 5.0** | 2026-11-17 | 値が `[l, r)` に入る要素数 `count(a, l, r)` を全型に追加。`lowerBoundSearch` / `upperBoundSearch` を `lowerBound` / `upperBound` に改名。区間指定版に `Objects.checkFromToIndex` による範囲検査を追加。引数名と並び順を `ds.arrays` に合わせて整理 |
| **バージョン 5.1** | 2026-12-19 | 一致位置と挿入位置、値域を指定する `count` の扱いを Javadoc に集約                                                                                                                                                                                 |
| **バージョン 5.2** | 2026-12-19 | 内部の閉区間を `i, j` に統一                                                                                                                                                                                                                       |
