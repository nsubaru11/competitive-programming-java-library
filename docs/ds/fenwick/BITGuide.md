# BIT 利用ガイド

> 汎用・int・long の1次元、2次元、区間加算に対応する Fenwick Tree の仕様をまとめます。

[← README: Binary Indexed Tree](./README.md) · ソース: [BIT.java](../../../src/lib/ds/fenwick/BIT.java) · [IntBIT.java](../../../src/lib/ds/fenwick/IntBIT.java) · [LongBIT.java](../../../src/lib/ds/fenwick/LongBIT.java) · [IntBIT2D.java](../../../src/lib/ds/fenwick/IntBIT2D.java) · [LongBIT2D.java](../../../src/lib/ds/fenwick/LongBIT2D.java) · [IntRangeBIT.java](../../../src/lib/ds/fenwick/IntRangeBIT.java) · [LongRangeBIT.java](../../../src/lib/ds/fenwick/LongRangeBIT.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

点更新と区間集計を行います。数値版は要素の型と集計の型を分け、int版も和を long で返します。
1次元の長さを n、2次元の高さと幅を h、w とします。添字は0始まりとします。汎用 `BIT<T>` の `query` は半開区間、数値版の `sum` と `add(i, j, d)` は両端を含む閉区間を扱います。閉区間の引数は `i, j`、半開区間の引数は `l, r` とします。

## 特徴

- `BIT<T>` は演算・逆演算・単位元を指定します。
- `IntBIT` / `LongBIT` は点更新・区間和・累積和境界探索を提供します。
- `IntBIT2D` / `LongBIT2D` は点更新・矩形和を提供します。
- `IntRangeBIT` / `LongRangeBIT` は区間加算・区間和を提供します。
- `set` は全クラスで更新前の値を返します。数値版は全要素の和を保持します。
- 構築・`fill`・`setAll` は値を配置した後、共通の `build` で木を O(n) で構築します。Range版の `build` は配置した値から差分を求めます。
- 長さ・配列・コレクション・コピーから構築できます。関数による初期化は構築後に `setAll` を呼びます。

### 型別クラス

| クラス                                                          | 対象型 | 選ぶ目安                                               |
|-----------------------------------------------------------------|--------|--------------------------------------------------------|
| [`BIT<T>`](../../../src/lib/ds/fenwick/BIT.java)                | `T`    | 加算以外の可換な演算や、逆演算を持つ任意の型を扱う場合 |
| [`IntBIT`](../../../src/lib/ds/fenwick/IntBIT.java)             | `int`  | 要素が int に収まり、和を long で求める点更新・区間和  |
| [`LongBIT`](../../../src/lib/ds/fenwick/LongBIT.java)           | `long` | 要素が long の点更新・区間和                           |
| [`IntBIT2D`](../../../src/lib/ds/fenwick/IntBIT2D.java)         | `int`  | 2次元の点更新・矩形和                                  |
| [`LongBIT2D`](../../../src/lib/ds/fenwick/LongBIT2D.java)       | `long` | 要素が long の2次元の点更新・矩形和                    |
| [`IntRangeBIT`](../../../src/lib/ds/fenwick/IntRangeBIT.java)   | `int`  | 区間加算と区間和を併用する場合                         |
| [`LongRangeBIT`](../../../src/lib/ds/fenwick/LongRangeBIT.java) | `long` | 要素が long の区間加算・区間和                         |

## 依存関係

- Java標準ライブラリ: `java.util.*`、`java.util.function.*`
- 数値版: [IntCollection](../../../src/lib/ds/IntCollection.java) / [LongCollection](../../../src/lib/ds/LongCollection.java)
- LongBIT2D: [IntBinaryToLongFunction](../../../src/lib/util/function/IntBinaryToLongFunction.java)

## API

### `BIT<T>`

[ソース](../../../src/lib/ds/fenwick/BIT.java)

公開フィールドは `final int size` と `final T identity` です。

| 種別        | シグネチャ                                                                                          | 戻り値        | 説明                                                                       |
|-------------|-----------------------------------------------------------------------------------------------------|---------------|----------------------------------------------------------------------------|
| Constructor | `BIT(int n, BinaryOperator<T> operator, BinaryOperator<T> inverse, T identity)`                     | —             | 全要素を単位元で初期化します。                                             |
| Constructor | `BIT(T[] a, BinaryOperator<T> operator, BinaryOperator<T> inverse, T identity)`                     | —             | 配列の要素を添字順に保持して構築します。                                   |
| Constructor | `BIT(Collection<? extends T> a, BinaryOperator<T> operator, BinaryOperator<T> inverse, T identity)` | —             | コレクションの iterator 順に要素を保持して構築します。                     |
| Constructor | `BIT(BIT<T> other)`                                                                                 | —             | 内部配列を複製し、演算・逆演算・単位元を共有します。                       |
| Method      | `size()`                                                                                            | `int`         | 要素数を返します。                                                         |
| Method      | `isEmpty()`                                                                                         | `boolean`     | 要素数が0かを返します。                                                    |
| Method      | `get(int i)`                                                                                        | `T`           | 指定位置の値を返します。                                                   |
| Method      | `set(int i, T v)`                                                                                   | `T`           | 指定値へ更新し、更新前の値を返します。逆演算が必要です。                   |
| Method      | `add(int i, T v)`                                                                                   | `T`           | 現在値を operator(現在値, v) へ更新し、更新後の値を返します。              |
| Method      | `apply(int i, T x, BinaryOperator<T> f)`                                                            | `T`           | 指定位置を f(現在値, x) へ更新し、更新後の値を返します。逆演算が必要です。 |
| Method      | `fill(T v)`                                                                                         | `BIT<T>`      | 全要素を指定値で再構築します。                                             |
| Method      | `setAll(IntFunction<T> init)`                                                                       | `BIT<T>`      | 添字順に初期値関数を評価して再構築します。                                 |
| Method      | `query(int r)`                                                                                      | `T`           | [0, r) の集計結果を返します。r = 0 は単位元。                              |
| Method      | `query(int l, int r)`                                                                               | `T`           | [l, r) の集計結果を返します。l >= r は単位元。逆演算が必要です。           |
| Method      | `queryAll()`                                                                                        | `T`           | 全要素の集計結果を返します。                                               |
| Method      | `iterator()`                                                                                        | `Iterator<T>` | 添字順に走査します。                                                       |
| Method      | `toString()`                                                                                        | `String`      | 要素を空白区切りで返します。空の場合は空文字列。                           |

継承するメソッド：

- `Iterable`：`forEach`、`spliterator`

### `IntBIT`

[ソース](../../../src/lib/ds/fenwick/IntBIT.java)

公開フィールドは `final int size` です。

| 種別        | シグネチャ                                 | 戻り値                    | 説明                                                                      |
|-------------|--------------------------------------------|---------------------------|---------------------------------------------------------------------------|
| Constructor | `IntBIT(int n)`                            | —                         | 全要素を0で初期化します。                                                 |
| Constructor | `IntBIT(int[] a)`                          | —                         | 配列の要素を添字順に保持して構築します。                                  |
| Constructor | `IntBIT(IntCollection a)`                  | —                         | iterator の順に要素を保持して構築します。                                 |
| Constructor | `IntBIT(IntBIT other)`                     | —                         | 内部配列を共有しない独立したコピーを構築します。                          |
| Method      | `size()`                                   | `int`                     | 全要素数を返します。                                                      |
| Method      | `get(int i)`                               | `int`                     | 指定位置の値を返します。                                                  |
| Method      | `set(int i, int v)`                        | `int`                     | 指定値へ更新し、更新前の値を返します。                                    |
| Method      | `add(int i, int d)`                        | `int`                     | 指定位置へ加算し、更新後の値を返します。                                  |
| Method      | `multiply(int i, int m)`                   | `int`                     | 指定位置を m 倍し、更新後の値を返します。                                 |
| Method      | `affine(int i, int m, int d)`              | `int`                     | 指定位置を 現在値 * m + d へ更新し、更新後の値を返します。                |
| Method      | `apply(int i, int x, IntBinaryOperator f)` | `int`                     | 指定位置を f(現在値, x) へ更新し、更新後の値を返します。                  |
| Method      | `fill(int v)`                              | `IntBIT`                  | 全要素を指定値で再構築します。                                            |
| Method      | `setAll(IntUnaryOperator init)`            | `IntBIT`                  | 添字順に初期値関数を評価して再構築します。                                |
| Method      | `sum(int i)`                               | `long`                    | [0, i] の和を返します。                                                   |
| Method      | `sum(int i, int j)`                        | `long`                    | [i, j] の和を返します。i > j は0。                                        |
| Method      | `sumAll()`                                 | `long`                    | 全要素の和を返します。                                                    |
| Method      | `lowerBound(long w)`                       | `int`                     | 累積和が w 以上となる最小の添字。w <= 0 は0、該当位置がなければ size。    |
| Method      | `upperBound(long w)`                       | `int`                     | 累積和が w より大きくなる最小の添字。w < 0 は0、該当位置がなければ size。 |
| Method      | `toArray()`                                | `int[]`                   | iterator と同じ順序の独立した配列を返します。                             |
| Method      | `forEachInt(IntConsumer action)`           | `void`                    | iterator と同じ順序で各要素に action を適用します。                       |
| Method      | `iterator()`                               | `PrimitiveIterator.OfInt` | 添字順に走査します。                                                      |
| Method      | `toString()`                               | `String`                  | 要素を空白区切りで返します。空の場合は空文字列。                          |

継承するメソッド：

- [`IntCollection`](../arrays/ArrayGuide.md#intcollection)：`contains`、`intStream`、`isEmpty`、`spliterator`、`toList`
- `Iterable`：`forEach`

### `LongBIT`

[ソース](../../../src/lib/ds/fenwick/LongBIT.java)

公開フィールドは `final int size` です。

| 種別        | シグネチャ                                   | 戻り値                     | 説明                                                                      |
|-------------|----------------------------------------------|----------------------------|---------------------------------------------------------------------------|
| Constructor | `LongBIT(int n)`                             | —                          | 全要素を0で初期化します。                                                 |
| Constructor | `LongBIT(long[] a)`                          | —                          | 配列の要素を添字順に保持して構築します。                                  |
| Constructor | `LongBIT(LongCollection a)`                  | —                          | iterator の順に要素を保持して構築します。                                 |
| Constructor | `LongBIT(LongBIT other)`                     | —                          | 内部配列を共有しない独立したコピーを構築します。                          |
| Method      | `size()`                                     | `int`                      | 全要素数を返します。                                                      |
| Method      | `get(int i)`                                 | `long`                     | 指定位置の値を返します。                                                  |
| Method      | `set(int i, long v)`                         | `long`                     | 指定値へ更新し、更新前の値を返します。                                    |
| Method      | `add(int i, long d)`                         | `long`                     | 指定位置へ加算し、更新後の値を返します。                                  |
| Method      | `multiply(int i, long m)`                    | `long`                     | 指定位置を m 倍し、更新後の値を返します。                                 |
| Method      | `affine(int i, long m, long d)`              | `long`                     | 指定位置を 現在値 * m + d へ更新し、更新後の値を返します。                |
| Method      | `apply(int i, long x, LongBinaryOperator f)` | `long`                     | 指定位置を f(現在値, x) へ更新し、更新後の値を返します。                  |
| Method      | `fill(long v)`                               | `LongBIT`                  | 全要素を指定値で再構築します。                                            |
| Method      | `setAll(IntToLongFunction init)`             | `LongBIT`                  | 添字順に初期値関数を評価して再構築します。                                |
| Method      | `sum(int i)`                                 | `long`                     | [0, i] の和を返します。                                                   |
| Method      | `sum(int i, int j)`                          | `long`                     | [i, j] の和を返します。i > j は0。                                        |
| Method      | `sumAll()`                                   | `long`                     | 全要素の和を返します。                                                    |
| Method      | `lowerBound(long w)`                         | `int`                      | 累積和が w 以上となる最小の添字。w <= 0 は0、該当位置がなければ size。    |
| Method      | `upperBound(long w)`                         | `int`                      | 累積和が w より大きくなる最小の添字。w < 0 は0、該当位置がなければ size。 |
| Method      | `toArray()`                                  | `long[]`                   | iterator と同じ順序の独立した配列を返します。                             |
| Method      | `forEachLong(LongConsumer action)`           | `void`                     | iterator と同じ順序で各要素に action を適用します。                       |
| Method      | `iterator()`                                 | `PrimitiveIterator.OfLong` | 添字順に走査します。                                                      |
| Method      | `toString()`                                 | `String`                   | 要素を空白区切りで返します。空の場合は空文字列。                          |

継承するメソッド：

- [`LongCollection`](../arrays/ArrayGuide.md#longcollection)：`contains`、`isEmpty`、`longStream`、`spliterator`、`toList`
- `Iterable`：`forEach`

### `IntBIT2D`

[ソース](../../../src/lib/ds/fenwick/IntBIT2D.java)

公開フィールドは `final int h, w, size` です。size は h * w を表します。

| 種別        | シグネチャ                                        | 戻り値                    | 説明                                                                      |
|-------------|---------------------------------------------------|---------------------------|---------------------------------------------------------------------------|
| Constructor | `IntBIT2D(int h, int w)`                          | —                         | 全要素を0で初期化します。                                                 |
| Constructor | `IntBIT2D(int[][] a)`                             | —                         | 長方形の2次元配列を行優先順に保持して構築します。                         |
| Constructor | `IntBIT2D(IntBIT2D other)`                        | —                         | 内部配列を共有しない独立したコピーを構築します。                          |
| Method      | `size()`                                          | `int`                     | 全要素数を返します。                                                      |
| Method      | `get(int i, int j)`                               | `int`                     | 指定位置の値を返します。                                                  |
| Method      | `set(int i, int j, int v)`                        | `int`                     | 指定値へ更新し、更新前の値を返します。                                    |
| Method      | `add(int i, int j, int d)`                        | `int`                     | 指定位置へ加算し、更新後の値を返します。                                  |
| Method      | `multiply(int i, int j, int m)`                   | `int`                     | 指定位置を m 倍し、更新後の値を返します。                                 |
| Method      | `affine(int i, int j, int m, int d)`              | `int`                     | 指定位置を 現在値 * m + d へ更新し、更新後の値を返します。                |
| Method      | `apply(int i, int j, int x, IntBinaryOperator f)` | `int`                     | 指定位置を f(現在値, x) へ更新し、更新後の値を返します。                  |
| Method      | `fill(int v)`                                     | `IntBIT2D`                | 全要素を指定値で再構築します。                                            |
| Method      | `setAll(IntBinaryOperator init)`                  | `IntBIT2D`                | 行優先順に初期値関数を評価して再構築します。                              |
| Method      | `sum(int i, int j)`                               | `long`                    | [0, i] × [0, j] の和を返します。                                          |
| Method      | `sum(int i1, int j1, int i2, int j2)`             | `long`                    | [i1, i2] × [j1, j2] の和を返します。いずれかの始点が終点を超える場合は0。 |
| Method      | `sumAll()`                                        | `long`                    | 全要素の和を返します。                                                    |
| Method      | `toArray()`                                       | `int[]`                   | iterator と同じ順序の独立した配列を返します。                             |
| Method      | `toArray2D()`                                     | `int[][]`                 | 元の形状の独立した2次元配列を返します。                                   |
| Method      | `forEachInt(IntConsumer action)`                  | `void`                    | iterator と同じ順序で各要素に action を適用します。                       |
| Method      | `iterator()`                                      | `PrimitiveIterator.OfInt` | 行優先順に走査します。                                                    |
| Method      | `toString()`                                      | `String`                  | 各行を空白区切りとし、行間を改行で区切ります。空の場合は空文字列。        |

継承するメソッド：

- [`IntCollection`](../arrays/ArrayGuide.md#intcollection)：`contains`、`intStream`、`isEmpty`、`spliterator`、`toList`
- `Iterable`：`forEach`

### `LongBIT2D`

[ソース](../../../src/lib/ds/fenwick/LongBIT2D.java)

公開フィールドは `final int h, w, size` です。size は h * w を表します。

| 種別        | シグネチャ                                          | 戻り値                     | 説明                                                                      |
|-------------|-----------------------------------------------------|----------------------------|---------------------------------------------------------------------------|
| Constructor | `LongBIT2D(int h, int w)`                           | —                          | 全要素を0で初期化します。                                                 |
| Constructor | `LongBIT2D(long[][] a)`                             | —                          | 長方形の2次元配列を行優先順に保持して構築します。                         |
| Constructor | `LongBIT2D(LongBIT2D other)`                        | —                          | 内部配列を共有しない独立したコピーを構築します。                          |
| Method      | `size()`                                            | `int`                      | 全要素数を返します。                                                      |
| Method      | `get(int i, int j)`                                 | `long`                     | 指定位置の値を返します。                                                  |
| Method      | `set(int i, int j, long v)`                         | `long`                     | 指定値へ更新し、更新前の値を返します。                                    |
| Method      | `add(int i, int j, long d)`                         | `long`                     | 指定位置へ加算し、更新後の値を返します。                                  |
| Method      | `multiply(int i, int j, long m)`                    | `long`                     | 指定位置を m 倍し、更新後の値を返します。                                 |
| Method      | `affine(int i, int j, long m, long d)`              | `long`                     | 指定位置を 現在値 * m + d へ更新し、更新後の値を返します。                |
| Method      | `apply(int i, int j, long x, LongBinaryOperator f)` | `long`                     | 指定位置を f(現在値, x) へ更新し、更新後の値を返します。                  |
| Method      | `fill(long v)`                                      | `LongBIT2D`                | 全要素を指定値で再構築します。                                            |
| Method      | `setAll(IntBinaryToLongFunction init)`              | `LongBIT2D`                | 行優先順に初期値関数を評価して再構築します。                              |
| Method      | `sum(int i, int j)`                                 | `long`                     | [0, i] × [0, j] の和を返します。                                          |
| Method      | `sum(int i1, int j1, int i2, int j2)`               | `long`                     | [i1, i2] × [j1, j2] の和を返します。いずれかの始点が終点を超える場合は0。 |
| Method      | `sumAll()`                                          | `long`                     | 全要素の和を返します。                                                    |
| Method      | `toArray()`                                         | `long[]`                   | iterator と同じ順序の独立した配列を返します。                             |
| Method      | `toArray2D()`                                       | `long[][]`                 | 元の形状の独立した2次元配列を返します。                                   |
| Method      | `forEachLong(LongConsumer action)`                  | `void`                     | iterator と同じ順序で各要素に action を適用します。                       |
| Method      | `iterator()`                                        | `PrimitiveIterator.OfLong` | 行優先順に走査します。                                                    |
| Method      | `toString()`                                        | `String`                   | 各行を空白区切りとし、行間を改行で区切ります。空の場合は空文字列。        |

継承するメソッド：

- [`LongCollection`](../arrays/ArrayGuide.md#longcollection)：`contains`、`isEmpty`、`longStream`、`spliterator`、`toList`
- `Iterable`：`forEach`

### `IntRangeBIT`

[ソース](../../../src/lib/ds/fenwick/IntRangeBIT.java)

公開フィールドは `final int size` です。

| 種別        | シグネチャ                                 | 戻り値                    | 説明                                                       |
|-------------|--------------------------------------------|---------------------------|------------------------------------------------------------|
| Constructor | `IntRangeBIT(int n)`                       | —                         | 全要素を0で初期化します。                                  |
| Constructor | `IntRangeBIT(int[] a)`                     | —                         | 配列の要素を添字順に保持して構築します。                   |
| Constructor | `IntRangeBIT(IntCollection a)`             | —                         | iterator の順に要素を保持して構築します。                  |
| Constructor | `IntRangeBIT(IntRangeBIT other)`           | —                         | 内部配列を共有しない独立したコピーを構築します。           |
| Method      | `size()`                                   | `int`                     | 全要素数を返します。                                       |
| Method      | `get(int i)`                               | `int`                     | 指定位置の値を返します。                                   |
| Method      | `set(int i, int v)`                        | `int`                     | 指定値へ更新し、更新前の値を返します。                     |
| Method      | `add(int i, int d)`                        | `int`                     | 指定位置へ加算し、更新後の値を返します。                   |
| Method      | `add(int i, int j, int d)`                 | `void`                    | [i, j] へ加算します。i > j は何もしません。                |
| Method      | `multiply(int i, int m)`                   | `int`                     | 指定位置を m 倍し、更新後の値を返します。                  |
| Method      | `affine(int i, int m, int d)`              | `int`                     | 指定位置を 現在値 * m + d へ更新し、更新後の値を返します。 |
| Method      | `apply(int i, int x, IntBinaryOperator f)` | `int`                     | 指定位置を f(現在値, x) へ更新し、更新後の値を返します。   |
| Method      | `fill(int v)`                              | `IntRangeBIT`             | 全要素を指定値で再構築します。                             |
| Method      | `setAll(IntUnaryOperator init)`            | `IntRangeBIT`             | 添字順に初期値関数を評価して再構築します。                 |
| Method      | `sum(int i)`                               | `long`                    | [0, i] の和を返します。                                    |
| Method      | `sum(int i, int j)`                        | `long`                    | [i, j] の和を返します。i > j は0。                         |
| Method      | `sumAll()`                                 | `long`                    | 全要素の和を返します。                                     |
| Method      | `iterator()`                               | `PrimitiveIterator.OfInt` | 添字順に走査します。                                       |
| Method      | `toString()`                               | `String`                  | 要素を空白区切りで返します。空の場合は空文字列。           |

継承するメソッド：

- [`IntCollection`](../arrays/ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`spliterator`、`toArray`、`toList`
- `Iterable`：`forEach`

### `LongRangeBIT`

[ソース](../../../src/lib/ds/fenwick/LongRangeBIT.java)

公開フィールドは `final int size` です。

| 種別        | シグネチャ                                   | 戻り値                     | 説明                                                       |
|-------------|----------------------------------------------|----------------------------|------------------------------------------------------------|
| Constructor | `LongRangeBIT(int n)`                        | —                          | 全要素を0で初期化します。                                  |
| Constructor | `LongRangeBIT(long[] a)`                     | —                          | 配列の要素を添字順に保持して構築します。                   |
| Constructor | `LongRangeBIT(LongCollection a)`             | —                          | iterator の順に要素を保持して構築します。                  |
| Constructor | `LongRangeBIT(LongRangeBIT other)`           | —                          | 内部配列を共有しない独立したコピーを構築します。           |
| Method      | `size()`                                     | `int`                      | 全要素数を返します。                                       |
| Method      | `get(int i)`                                 | `long`                     | 指定位置の値を返します。                                   |
| Method      | `set(int i, long v)`                         | `long`                     | 指定値へ更新し、更新前の値を返します。                     |
| Method      | `add(int i, long d)`                         | `long`                     | 指定位置へ加算し、更新後の値を返します。                   |
| Method      | `add(int i, int j, long d)`                  | `void`                     | [i, j] へ加算します。i > j は何もしません。                |
| Method      | `multiply(int i, long m)`                    | `long`                     | 指定位置を m 倍し、更新後の値を返します。                  |
| Method      | `affine(int i, long m, long d)`              | `long`                     | 指定位置を 現在値 * m + d へ更新し、更新後の値を返します。 |
| Method      | `apply(int i, long x, LongBinaryOperator f)` | `long`                     | 指定位置を f(現在値, x) へ更新し、更新後の値を返します。   |
| Method      | `fill(long v)`                               | `LongRangeBIT`             | 全要素を指定値で再構築します。                             |
| Method      | `setAll(IntToLongFunction init)`             | `LongRangeBIT`             | 添字順に初期値関数を評価して再構築します。                 |
| Method      | `sum(int i)`                                 | `long`                     | [0, i] の和を返します。                                    |
| Method      | `sum(int i, int j)`                          | `long`                     | [i, j] の和を返します。i > j は0。                         |
| Method      | `sumAll()`                                   | `long`                     | 全要素の和を返します。                                     |
| Method      | `iterator()`                                 | `PrimitiveIterator.OfLong` | 添字順に走査します。                                       |
| Method      | `toString()`                                 | `String`                   | 要素を空白区切りで返します。空の場合は空文字列。           |

継承するメソッド：

- [`LongCollection`](../arrays/ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`longStream`、`spliterator`、`toArray`、`toList`
- `Iterable`：`forEach`

## 利用例

[BITExample.java](../../../test/example/ds/fenwick/BITExample.java) · [IntBITExample.java](../../../test/example/ds/fenwick/IntBITExample.java) · [LongBITExample.java](../../../test/example/ds/fenwick/LongBITExample.java) · [IntBIT2DExample.java](../../../test/example/ds/fenwick/IntBIT2DExample.java) · [LongBIT2DExample.java](../../../test/example/ds/fenwick/LongBIT2DExample.java) · [IntRangeBITExample.java](../../../test/example/ds/fenwick/IntRangeBITExample.java) · [LongRangeBITExample.java](../../../test/example/ds/fenwick/LongRangeBITExample.java)

## 制約・注意事項

- 点の添字は0始まりで、1次元は `[0, size)`、2次元は `[0, h) × [0, w)` とします。配列アクセスで検出できない添字は明示的に検査し、範囲外では `IndexOutOfBoundsException` を投げます。
- 数値版の閉区間の端点は有効な添字とし、1次元は `0 <= i, j < size`、2次元は `0 <= i < h` かつ `0 <= j < w` とします。端点が範囲外の場合は、空区間でも `IndexOutOfBoundsException` を投げます。汎用 `BIT<T>.query(r)` の終端は `0 <= r <= size` とし、r = 0 は空区間を表します。
- 数値版の区間取得と区間加算は端点が有効で始点が終点を超える場合、汎用 `BIT<T>.query(l, r)` は `l >= r` の場合に空区間として扱います。それ以外は区間全体が有効範囲内にあることを検査します。更新に必要な検査は状態変更前に行います。
- 係数を指定するアフィン更新は `affine`、関数を指定する更新は `apply` とします。汎用 `BIT<T>` では operator による合成を `add`、関数の適用を `apply` とします。
- int版は、各操作後の各要素が int の範囲内に収まることを前提とします。要素の型を拡張するものではなく、更新差分・添字との積・集計値を long で計算します。要素値のオーバーフロー検査は行いません。
- long版は各要素と計算途中の値が long の範囲内に収まることを前提とします。int版も内部の集計値と計算途中の値は long の範囲内とします。
- 累積和の境界探索は全要素が非負の場合に使います。戻り値は添字または size であり、ビット反転した挿入位置ではありません。
- `BIT<T>` の operator は結合則・可換性・単位元を満たす演算を前提とします。set と区間 query には operator に対応する逆演算 inverse が必要です。
- 初期値関数・更新関数・走査コールバックの中で同じインスタンスを変更しません。走査中の変更検出は保証しません。
- iterator の終端後の取得は NoSuchElementException を投げます。

## 性能特性

区間の境界検査後は内部の累積和処理を呼び、同じ座標を再検査しません。

関数の評価時間は別途加算します。2次元の総要素数は n = h * w とします。

| 操作                   | 汎用・1次元の点BIT              | 2次元BIT       | RangeBIT   |
|------------------------|---------------------------------|----------------|------------|
| 構築・fill・setAll     | O(n)                            | O(hw)          | O(n)       |
| get                    | O(1)                            | O(1)           | O(log n)   |
| set・点更新            | O(log n)                        | O(log h log w) | O(log n)   |
| 区間加算               | —                               | —              | O(log n)   |
| 区間集計               | O(log n)                        | O(log h log w) | O(log n)   |
| sumAll                 | O(1)、汎用 queryAll は O(log n) | O(1)           | O(1)       |
| lowerBound・upperBound | 数値版のみ O(log n)             | —              | —          |
| size・iterator生成     | O(1)                            | O(1)           | O(1)       |
| 全要素の走査・文字列化 | O(n)                            | O(hw)          | O(n log n) |
| 数値版の配列化         | O(n)                            | O(hw)          | O(n log n) |
| 本体の使用領域         | O(n)                            | O(hw)          | O(n)       |

配列化・文字列化の追加領域は O(n)、更新・問い合わせは O(1)。
点BITは元の値を保持し、数値版の走査・配列化ではこの配列を直接使います。
1次元の数値版は構築時に保持した headBit を lowerBound / upperBound の両方で使います。
Range版は差分と添字で重み付けした差分を2本のBITに保持するため、1要素の取得にも O(log n) かかります。

- **空間計算量**: 1次元・Range版は O(n)、2次元は O(hw)

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                                                                                                                                                                                                                            |
|--------------------|------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2026-02-17 | 初版作成                                                                                                                                                                                                                                                                                        |
| **バージョン 1.1** | 2026-08-10 | 数値型BITのsumAllをO(1)化                                                                                                                                                                                                                                                                       |
| **バージョン 2.0** | 2026-10-27 | int版の集計値と更新差分をlong化。setの戻り値を更新前の値へ統一。公開sizeと走査・配列化を整理し、LongBIT2Dの初期化関数をIntBinaryToLongFunctionへ統一。境界探索でheadBitを共用し、二重ループの書式を統一。汎用BIT.queryを半開区間へ変更                                                          |
| **バージョン 2.1** | 2026-10-27 | 必要な添字・区間検査を追加し、内部の累積和計算と更新処理を分離。係数指定のapplyをaffineへ改名。変数名・メソッド順を統一し、LongRangeBIT.setの重複処理を除去。内部の累積計算をprefixQuery / prefixSumへ改名                                                                                      |
| **バージョン 2.2** | 2026-10-27 | 全クラス: 木の構築を build へ集約し、要素数の引数名を n、閉区間の引数名を i / j に統一。IntBIT2D / LongBIT2D: toString の末尾改行を除去。IntRangeBIT / LongRangeBIT: fill を差分1点の加算へ簡略化                                                                                               |
| **バージョン 3.0** | 2026-10-27 | 全クラス: 配列とコピーからのコンストラクタを追加。BIT<T>: isEmpty を追加。1次元の数値版: IntCollection / LongCollection からのコンストラクタを追加。数値版: toString の初期容量を指定。IntRangeBIT / LongRangeBIT: build で配置した値から差分を求める形へ変更し、fill・setAll・構築の処理を統一 |
| **バージョン 4.0** | 2026-10-28 | 全クラス: 初期値関数を受け取るコンストラクタを削除し、関数による初期化を setAll に一本化。fill・setAll が自身を返すように変更                                                                                                                                                                   |
| **バージョン 4.1** | 2026-10-29 | BIT<T>: 演算と逆演算のフィールド名・コンストラクタ引数名を op・inv から operator・inverse へ変更。IntBIT2D / LongBIT2D: 内部のループ変数名を ci・cj へ変更                                                                                                                                      |
| **バージョン 5.0** | 2026-10-29 | IntRangeBIT / LongRangeBIT: 単一点の add・multiply・affine・apply が更新後の値を返すように変更                                                                                                                                                                                                  |
| **バージョン 5.1** | 2026-10-29 | 数値版: 閉区間の両端点を有効な添字として検査し、`sum(i)` の i = -1 を範囲外として扱うよう変更。端点が有効で始点が終点を超える区間は引き続き空区間とします。                                                                                                                                     |
| **バージョン 6.0** | 2026-10-29 | BIT<T>: operator で合成する `apply(i, v)` を `add(i, v)` へ改名し、f(現在値, x) へ更新する `apply(i, x, f)` と Collection からのコンストラクタを追加                                                                                                                                            |
| **バージョン 6.1** | 2026-12-19 | 閉区間と半開区間の使い分け、累積和の探索条件を Javadoc に集約                                                                                                                                                                                                                                   |
| **バージョン 6.2** | 2026-12-19 | 区間の端点の説明を共通の命名規約に集約                                                                                                                                                                                                                                                          |
