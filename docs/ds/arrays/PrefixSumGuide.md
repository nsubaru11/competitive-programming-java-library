# PrefixSum / PrefixModSum 利用ガイド

> `IntPrefixSum` / `LongPrefixSum` とその2D・3D版は、構築後に更新しない配列の累積和を保持します。

[← README: Primitive Array Utilities](./README.md) · ソース: [IntPrefixSum.java](../../../src/lib/ds/arrays/IntPrefixSum.java) · [IntPrefixSum2D.java](../../../src/lib/ds/arrays/IntPrefixSum2D.java) · [IntPrefixSum3D.java](../../../src/lib/ds/arrays/IntPrefixSum3D.java) · [LongPrefixSum.java](../../../src/lib/ds/arrays/LongPrefixSum.java) · [LongPrefixSum2D.java](../../../src/lib/ds/arrays/LongPrefixSum2D.java) · [LongPrefixSum3D.java](../../../src/lib/ds/arrays/LongPrefixSum3D.java) · [IntPrefixModSum.java](../../../src/lib/ds/arrays/IntPrefixModSum.java) · [IntPrefixModSum2D.java](../../../src/lib/ds/arrays/IntPrefixModSum2D.java) · [IntPrefixModSum3D.java](../../../src/lib/ds/arrays/IntPrefixModSum3D.java) · [LongPrefixModSum.java](../../../src/lib/ds/arrays/LongPrefixModSum.java) · [LongPrefixModSum2D.java](../../../src/lib/ds/arrays/LongPrefixModSum2D.java) · [LongPrefixModSum3D.java](../../../src/lib/ds/arrays/LongPrefixModSum3D.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

`IntPrefixModSum` / `LongPrefixModSum` とその2D・3D版は、同じ累積和を法 `mod` で保持します。
1Dの閉区間、2Dの閉矩形、3Dの閉直方体の和をいずれも $\mathcal{O}(1)$ で取得できます。

## 特徴

- 値を配置した後、共通の `build` で累積和を計算します。
- 内部に先頭ゼロの境界を設け、1Dは `n + 1`、2Dは `(h + 1)(w + 1)`、3Dは `(d + 1)(h + 1)(w + 1)` 要素で保持します。
- 多次元版も一次元プリミティブ配列へ圧縮します。
- `IntPrefixSum` 系は全次元で累積値を `long[]` で保持し、int列の合計をlongで返します。
- `IntPrefixModSum` 系は剰余値がintに収まるため `int[]` で保持します。
- 多次元MOD版は包除原理の式を1回の走査で計算し、剰余を `[0, mod)` に正規化します。
- 配列と、座標を受け取る初期化関数から構築できます。
- 全体和、原点からの累積和、任意区間の和、元の1要素を取得できます。
- 全ての区間指定を両端を含む閉区間で統一します。

### 型別クラス

| クラス                                                                     | 対象型 | 選ぶ目安                              |
|----------------------------------------------------------------------------|--------|---------------------------------------|
| [`IntPrefixSum`](../../../src/lib/ds/arrays/IntPrefixSum.java)             | `int`  | 1次元の累積和。和は long で返します。 |
| [`IntPrefixSum2D`](../../../src/lib/ds/arrays/IntPrefixSum2D.java)         | `int`  | 2次元の累積和。和は long で返します。 |
| [`IntPrefixSum3D`](../../../src/lib/ds/arrays/IntPrefixSum3D.java)         | `int`  | 3次元の累積和。和は long で返します。 |
| [`LongPrefixSum`](../../../src/lib/ds/arrays/LongPrefixSum.java)           | `long` | 1次元の累積和                         |
| [`LongPrefixSum2D`](../../../src/lib/ds/arrays/LongPrefixSum2D.java)       | `long` | 2次元の累積和                         |
| [`LongPrefixSum3D`](../../../src/lib/ds/arrays/LongPrefixSum3D.java)       | `long` | 3次元の累積和                         |
| [`IntPrefixModSum`](../../../src/lib/ds/arrays/IntPrefixModSum.java)       | `int`  | 1次元の累積和を法 mod で求める場合    |
| [`IntPrefixModSum2D`](../../../src/lib/ds/arrays/IntPrefixModSum2D.java)   | `int`  | 2次元の累積和を法 mod で求める場合    |
| [`IntPrefixModSum3D`](../../../src/lib/ds/arrays/IntPrefixModSum3D.java)   | `int`  | 3次元の累積和を法 mod で求める場合    |
| [`LongPrefixModSum`](../../../src/lib/ds/arrays/LongPrefixModSum.java)     | `long` | 1次元の累積和を法 mod で求める場合    |
| [`LongPrefixModSum2D`](../../../src/lib/ds/arrays/LongPrefixModSum2D.java) | `long` | 2次元の累積和を法 mod で求める場合    |
| [`LongPrefixModSum3D`](../../../src/lib/ds/arrays/LongPrefixModSum3D.java) | `long` | 3次元の累積和を法 mod で求める場合    |

## 依存関係

- `java.util.Objects`
- `java.util.PrimitiveIterator`
- `java.util.function.IntUnaryOperator`
- `java.util.function.IntBinaryOperator`
- `java.util.function.IntToLongFunction`
- [`lib.util.function.IntBinaryToLongFunction`](../../../src/lib/util/function/IntBinaryToLongFunction.java)
- [`lib.util.function.IntTernaryOperator`](../../../src/lib/util/function/IntTernaryOperator.java)
- [`lib.util.function.IntTernaryToLongFunction`](../../../src/lib/util/function/IntTernaryToLongFunction.java)
- [`lib.ds.IntCollection`](../../../src/lib/ds/IntCollection.java) / [`LongCollection`](../../../src/lib/ds/LongCollection.java)
- `java.util.Spliterator` / `Spliterators`
- [`lib.ds.arrays.IntArray`](../../../src/lib/ds/arrays/IntArray.java)
- [`lib.ds.arrays.LongArray`](../../../src/lib/ds/arrays/LongArray.java)

## API

### `IntPrefixSum`

| 種別        | シグネチャ                                   | 戻り値                    | 説明                                                                                     |
|-------------|----------------------------------------------|---------------------------|------------------------------------------------------------------------------------------|
| Constructor | `IntPrefixSum(int n, IntUnaryOperator init)` | —                         | init を添字の昇順に1回ずつ呼び出して構築します。                                         |
| Constructor | `IntPrefixSum(int[] a)`                      | —                         | 指定配列の論理順で構築します。入力は変更しません。                                       |
| Constructor | `IntPrefixSum(IntCollection a)`              | —                         | コレクションの iterator 順で構築します。入力は変更しません。                             |
| Method      | `size()`                                     | `int`                     | 要素数を返します。                                                                       |
| Method      | `get(int i)`                                 | `int`                     | 指定した有効な論理添字の値を返します。                                                   |
| Method      | `sumAll()`                                   | `long`                    | 全要素の和を返します。                                                                   |
| Method      | `sum(int i)`                                 | `long`                    | 閉区間 [0, i] の和を返します。                                                           |
| Method      | `sum(int i, int j)`                          | `long`                    | 閉区間 [i, j] の和を返します。i > j は0。                                                |
| Method      | `iterator()`                                 | `PrimitiveIterator.OfInt` | 論理順に走査する iterator を返します。終端後の取得は NoSuchElementException を投げます。 |
| Method      | `toString()`                                 | `String`                  | 元の要素を半角スペースで区切った文字列として返します。                                   |

継承するメソッド：

- [`IntArray`](./ArrayGuide.md#intarray)：`getFirst`、`getFirstOrDefault`、`getLast`、`getLastOrDefault`、`getOrDefault`、`indexOf`、`lastIndexOf`、`spliterator`
- [`IntCollection`](./ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`toArray`、`toList`
- `Iterable`：`forEach`

### `LongPrefixSum`

| 種別        | シグネチャ                                     | 戻り値                     | 説明                                                                                     |
|-------------|------------------------------------------------|----------------------------|------------------------------------------------------------------------------------------|
| Constructor | `LongPrefixSum(int n, IntToLongFunction init)` | —                          | init を添字の昇順に1回ずつ呼び出して構築します。                                         |
| Constructor | `LongPrefixSum(long[] a)`                      | —                          | 指定配列の論理順で構築します。入力は変更しません。                                       |
| Constructor | `LongPrefixSum(LongCollection a)`              | —                          | コレクションの iterator 順で構築します。入力は変更しません。                             |
| Method      | `size()`                                       | `int`                      | 要素数を返します。                                                                       |
| Method      | `get(int i)`                                   | `long`                     | 指定した有効な論理添字の値を返します。                                                   |
| Method      | `sumAll()`                                     | `long`                     | 全要素の和を返します。                                                                   |
| Method      | `sum(int i)`                                   | `long`                     | 閉区間 [0, i] の和を返します。                                                           |
| Method      | `sum(int i, int j)`                            | `long`                     | 閉区間 [i, j] の和を返します。i > j は0。                                                |
| Method      | `iterator()`                                   | `PrimitiveIterator.OfLong` | 論理順に走査する iterator を返します。終端後の取得は NoSuchElementException を投げます。 |
| Method      | `toString()`                                   | `String`                   | 元の要素を半角スペースで区切った文字列として返します。                                   |

継承するメソッド：

- [`LongArray`](./ArrayGuide.md#longarray)：`getFirst`、`getFirstOrDefault`、`getLast`、`getLastOrDefault`、`getOrDefault`、`indexOf`、`lastIndexOf`、`spliterator`
- [`LongCollection`](./ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`longStream`、`toArray`、`toList`
- `Iterable`：`forEach`

### `IntPrefixSum2D`

| 種別        | シグネチャ                                             | 戻り値                    | 説明                                                                                 |
|-------------|--------------------------------------------------------|---------------------------|--------------------------------------------------------------------------------------|
| Constructor | `IntPrefixSum2D(int h, int w, IntBinaryOperator init)` | —                         | 各座標に init(i, j) を行優先順で適用して構築します。                                 |
| Constructor | `IntPrefixSum2D(int[][] a)`                            | —                         | 指定された配列から構築します。                                                       |
| Method      | `size()`                                               | `int`                     | 全要素数を返します。                                                                 |
| Method      | `inRange(int i, int j)`                                | `boolean`                 | 0 <= i < h かつ 0 <= j < w かを返します。                                            |
| Method      | `get(int i, int j)`                                    | `int`                     | 指定位置の元の値を返します。                                                         |
| Method      | `getOrDefault(int i, int j, int defaultValue)`         | `int`                     | 指定した座標の値を返します。いずれかの座標が範囲外の場合は defaultValue を返します。 |
| Method      | `sumAll()`                                             | `long`                    | 全要素の和を返します。                                                               |
| Method      | `sum(int i, int j)`                                    | `long`                    | 閉矩形[0, i] x [0, j]の和を返します。                                                |
| Method      | `sum(int i1, int j1, int i2, int j2)`                  | `long`                    | 閉矩形[i1, i2] x [j1, j2]の和を返します。空領域は0。                                 |
| Method      | `iterator()`                                           | `PrimitiveIterator.OfInt` | 元の値を行優先順に走査します。                                                       |
| Method      | `spliterator()`                                        | `Spliterator.OfInt`       | iterator と同じ順の ORDERED・SIZED・SUBSIZED を持ちます。                            |
| Method      | `toString()`                                           | `String`                  | 各行を半角スペース区切り、行間を改行した文字列として返します。                       |

継承するメソッド：

- [`IntCollection`](./ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`toArray`、`toList`
- `Iterable`：`forEach`

### `LongPrefixSum2D`

| 種別        | シグネチャ                                                    | 戻り値                     | 説明                                                                                 |
|-------------|---------------------------------------------------------------|----------------------------|--------------------------------------------------------------------------------------|
| Constructor | `LongPrefixSum2D(int h, int w, IntBinaryToLongFunction init)` | —                          | 各座標に init(i, j) を行優先順で適用して構築します。                                 |
| Constructor | `LongPrefixSum2D(long[][] a)`                                 | —                          | 指定された配列から構築します。                                                       |
| Method      | `size()`                                                      | `int`                      | 全要素数を返します。                                                                 |
| Method      | `inRange(int i, int j)`                                       | `boolean`                  | 0 <= i < h かつ 0 <= j < w かを返します。                                            |
| Method      | `get(int i, int j)`                                           | `long`                     | 指定位置の元の値を返します。                                                         |
| Method      | `getOrDefault(int i, int j, long defaultValue)`               | `long`                     | 指定した座標の値を返します。いずれかの座標が範囲外の場合は defaultValue を返します。 |
| Method      | `sumAll()`                                                    | `long`                     | 全要素の和を返します。                                                               |
| Method      | `sum(int i, int j)`                                           | `long`                     | 閉矩形[0, i] x [0, j]の和を返します。                                                |
| Method      | `sum(int i1, int j1, int i2, int j2)`                         | `long`                     | 閉矩形[i1, i2] x [j1, j2]の和を返します。空領域は0。                                 |
| Method      | `iterator()`                                                  | `PrimitiveIterator.OfLong` | 元の値を行優先順に走査します。                                                       |
| Method      | `spliterator()`                                               | `Spliterator.OfLong`       | iterator と同じ順の ORDERED・SIZED・SUBSIZED を持ちます。                            |
| Method      | `toString()`                                                  | `String`                   | 各行を半角スペース区切り、行間を改行した文字列として返します。                       |

継承するメソッド：

- [`LongCollection`](./ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`longStream`、`toArray`、`toList`
- `Iterable`：`forEach`

### `IntPrefixSum3D`

| 種別        | シグネチャ                                                     | 戻り値                    | 説明                                                                                 |
|-------------|----------------------------------------------------------------|---------------------------|--------------------------------------------------------------------------------------|
| Constructor | `IntPrefixSum3D(int d, int h, int w, IntTernaryOperator init)` | —                         | 各座標に init(i, j, k) を (i, j, k) の辞書順で1回ずつ適用して構築します。            |
| Constructor | `IntPrefixSum3D(int[][][] a)`                                  | —                         | 指定された配列から構築します。                                                       |
| Method      | `size()`                                                       | `int`                     | 全要素数を返します。                                                                 |
| Method      | `inRange(int i, int j, int k)`                                 | `boolean`                 | 0 <= i < d かつ 0 <= j < h かつ 0 <= k < w かを返します。                            |
| Method      | `get(int i, int j, int k)`                                     | `int`                     | 指定位置の元の値を返します。                                                         |
| Method      | `getOrDefault(int i, int j, int k, int defaultValue)`          | `int`                     | 指定した座標の値を返します。いずれかの座標が範囲外の場合は defaultValue を返します。 |
| Method      | `sumAll()`                                                     | `long`                    | 全要素の和を返します。                                                               |
| Method      | `sum(int i, int j, int k)`                                     | `long`                    | 閉直方体[0, i] x [0, j] x [0, k]の和を返します。                                     |
| Method      | `sum(int i1, int j1, int k1, int i2, int j2, int k2)`          | `long`                    | 閉直方体[i1, i2] x [j1, j2] x [k1, k2]の和を返します。空領域は0。                    |
| Method      | `iterator()`                                                   | `PrimitiveIterator.OfInt` | 元の値を i, j, k の辞書順に走査します。                                              |
| Method      | `spliterator()`                                                | `Spliterator.OfInt`       | iterator と同じ順の ORDERED・SIZED・SUBSIZED を持ちます。                            |
| Method      | `toString()`                                                   | `String`                  | 最終軸の要素を半角スペースで区切り、各行を改行した文字列として返します。             |

継承するメソッド：

- [`IntCollection`](./ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`toArray`、`toList`
- `Iterable`：`forEach`

### `LongPrefixSum3D`

| 種別        | シグネチャ                                                            | 戻り値                     | 説明                                                                                 |
|-------------|-----------------------------------------------------------------------|----------------------------|--------------------------------------------------------------------------------------|
| Constructor | `LongPrefixSum3D(int d, int h, int w, IntTernaryToLongFunction init)` | —                          | 各座標に init(i, j, k) を (i, j, k) の辞書順で1回ずつ適用して構築します。            |
| Constructor | `LongPrefixSum3D(long[][][] a)`                                       | —                          | 指定された配列から構築します。                                                       |
| Method      | `size()`                                                              | `int`                      | 全要素数を返します。                                                                 |
| Method      | `inRange(int i, int j, int k)`                                        | `boolean`                  | 0 <= i < d かつ 0 <= j < h かつ 0 <= k < w かを返します。                            |
| Method      | `get(int i, int j, int k)`                                            | `long`                     | 指定位置の元の値を返します。                                                         |
| Method      | `getOrDefault(int i, int j, int k, long defaultValue)`                | `long`                     | 指定した座標の値を返します。いずれかの座標が範囲外の場合は defaultValue を返します。 |
| Method      | `sumAll()`                                                            | `long`                     | 全要素の和を返します。                                                               |
| Method      | `sum(int i, int j, int k)`                                            | `long`                     | 閉直方体[0, i] x [0, j] x [0, k]の和を返します。                                     |
| Method      | `sum(int i1, int j1, int k1, int i2, int j2, int k2)`                 | `long`                     | 閉直方体[i1, i2] x [j1, j2] x [k1, k2]の和を返します。空領域は0。                    |
| Method      | `iterator()`                                                          | `PrimitiveIterator.OfLong` | 元の値を i, j, k の辞書順に走査します。                                              |
| Method      | `spliterator()`                                                       | `Spliterator.OfLong`       | iterator と同じ順の ORDERED・SIZED・SUBSIZED を持ちます。                            |
| Method      | `toString()`                                                          | `String`                   | 最終軸の要素を半角スペースで区切り、各行を改行した文字列として返します。             |

継承するメソッド：

- [`LongCollection`](./ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`longStream`、`toArray`、`toList`
- `Iterable`：`forEach`

### `IntPrefixModSum`

| 種別        | シグネチャ                                               | 戻り値                    | 説明                                                                                     |
|-------------|----------------------------------------------------------|---------------------------|------------------------------------------------------------------------------------------|
| Constructor | `IntPrefixModSum(int n, int mod, IntUnaryOperator init)` | —                         | init を添字の昇順に1回ずつ呼び出して構築します。                                         |
| Constructor | `IntPrefixModSum(int[] a, int mod)`                      | —                         | 指定配列の論理順で構築します。入力は変更しません。                                       |
| Constructor | `IntPrefixModSum(IntCollection a, int mod)`              | —                         | コレクションの iterator 順で構築します。入力は変更しません。                             |
| Method      | `size()`                                                 | `int`                     | 要素数を返します。                                                                       |
| Method      | `get(int i)`                                             | `int`                     | 指定した有効な論理添字の値を返します。                                                   |
| Method      | `sumAll()`                                               | `int`                     | 全要素の和を法modで返します。                                                            |
| Method      | `sum(int i)`                                             | `int`                     | 閉区間 [0, i] の和を法modで返します。                                                    |
| Method      | `sum(int i, int j)`                                      | `int`                     | 閉区間 [i, j] の和を法modで返します。i > j は0。                                         |
| Method      | `iterator()`                                             | `PrimitiveIterator.OfInt` | 論理順に走査する iterator を返します。終端後の取得は NoSuchElementException を投げます。 |
| Method      | `toString()`                                             | `String`                  | 元の要素を半角スペースで区切った文字列として返します。                                   |

継承するメソッド：

- [`IntArray`](./ArrayGuide.md#intarray)：`getFirst`、`getFirstOrDefault`、`getLast`、`getLastOrDefault`、`getOrDefault`、`indexOf`、`lastIndexOf`、`spliterator`
- [`IntCollection`](./ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`toArray`、`toList`
- `Iterable`：`forEach`

### `LongPrefixModSum`

| 種別        | シグネチャ                                                  | 戻り値                     | 説明                                                                                     |
|-------------|-------------------------------------------------------------|----------------------------|------------------------------------------------------------------------------------------|
| Constructor | `LongPrefixModSum(int n, long mod, IntToLongFunction init)` | —                          | init を添字の昇順に1回ずつ呼び出して構築します。                                         |
| Constructor | `LongPrefixModSum(long[] a, long mod)`                      | —                          | 指定配列の論理順で構築します。入力は変更しません。                                       |
| Constructor | `LongPrefixModSum(LongCollection a, long mod)`              | —                          | コレクションの iterator 順で構築します。入力は変更しません。                             |
| Method      | `size()`                                                    | `int`                      | 要素数を返します。                                                                       |
| Method      | `get(int i)`                                                | `long`                     | 指定した有効な論理添字の値を返します。                                                   |
| Method      | `sumAll()`                                                  | `long`                     | 全要素の和を法modで返します。                                                            |
| Method      | `sum(int i)`                                                | `long`                     | 閉区間 [0, i] の和を法modで返します。                                                    |
| Method      | `sum(int i, int j)`                                         | `long`                     | 閉区間 [i, j] の和を法modで返します。i > j は0。                                         |
| Method      | `iterator()`                                                | `PrimitiveIterator.OfLong` | 論理順に走査する iterator を返します。終端後の取得は NoSuchElementException を投げます。 |
| Method      | `toString()`                                                | `String`                   | 元の要素を半角スペースで区切った文字列として返します。                                   |

継承するメソッド：

- [`LongArray`](./ArrayGuide.md#longarray)：`getFirst`、`getFirstOrDefault`、`getLast`、`getLastOrDefault`、`getOrDefault`、`indexOf`、`lastIndexOf`、`spliterator`
- [`LongCollection`](./ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`longStream`、`toArray`、`toList`
- `Iterable`：`forEach`

### `IntPrefixModSum2D`

| 種別        | シグネチャ                                                         | 戻り値                    | 説明                                                                                 |
|-------------|--------------------------------------------------------------------|---------------------------|--------------------------------------------------------------------------------------|
| Constructor | `IntPrefixModSum2D(int h, int w, int mod, IntBinaryOperator init)` | —                         | 各座標に init(i, j) を行優先順で適用して構築します。                                 |
| Constructor | `IntPrefixModSum2D(int[][] a, int mod)`                            | —                         | 指定された配列から構築します。                                                       |
| Method      | `size()`                                                           | `int`                     | 全要素数を返します。                                                                 |
| Method      | `inRange(int i, int j)`                                            | `boolean`                 | 0 <= i < h かつ 0 <= j < w かを返します。                                            |
| Method      | `get(int i, int j)`                                                | `int`                     | 指定位置の元の値を返します。                                                         |
| Method      | `getOrDefault(int i, int j, int defaultValue)`                     | `int`                     | 指定した座標の値を返します。いずれかの座標が範囲外の場合は defaultValue を返します。 |
| Method      | `sumAll()`                                                         | `int`                     | 全要素の和を法modで返します。                                                        |
| Method      | `sum(int i, int j)`                                                | `int`                     | 閉矩形[0, i] x [0, j]の和を法modで返します。                                         |
| Method      | `sum(int i1, int j1, int i2, int j2)`                              | `int`                     | 閉矩形[i1, i2] x [j1, j2]の和を法modで返します。空領域は0。                          |
| Method      | `iterator()`                                                       | `PrimitiveIterator.OfInt` | 元の値を行優先順に走査します。                                                       |
| Method      | `spliterator()`                                                    | `Spliterator.OfInt`       | iterator と同じ順の ORDERED・SIZED・SUBSIZED を持ちます。                            |
| Method      | `toString()`                                                       | `String`                  | 各行を半角スペース区切り、行間を改行した文字列として返します。                       |

継承するメソッド：

- [`IntCollection`](./ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`toArray`、`toList`
- `Iterable`：`forEach`

### `LongPrefixModSum2D`

| 種別        | シグネチャ                                                                 | 戻り値                     | 説明                                                                                 |
|-------------|----------------------------------------------------------------------------|----------------------------|--------------------------------------------------------------------------------------|
| Constructor | `LongPrefixModSum2D(int h, int w, long mod, IntBinaryToLongFunction init)` | —                          | 各座標に init(i, j) を行優先順で適用して構築します。                                 |
| Constructor | `LongPrefixModSum2D(long[][] a, long mod)`                                 | —                          | 指定された配列から構築します。                                                       |
| Method      | `size()`                                                                   | `int`                      | 全要素数を返します。                                                                 |
| Method      | `inRange(int i, int j)`                                                    | `boolean`                  | 0 <= i < h かつ 0 <= j < w かを返します。                                            |
| Method      | `get(int i, int j)`                                                        | `long`                     | 指定位置の元の値を返します。                                                         |
| Method      | `getOrDefault(int i, int j, long defaultValue)`                            | `long`                     | 指定した座標の値を返します。いずれかの座標が範囲外の場合は defaultValue を返します。 |
| Method      | `sumAll()`                                                                 | `long`                     | 全要素の和を法modで返します。                                                        |
| Method      | `sum(int i, int j)`                                                        | `long`                     | 閉矩形[0, i] x [0, j]の和を法modで返します。                                         |
| Method      | `sum(int i1, int j1, int i2, int j2)`                                      | `long`                     | 閉矩形[i1, i2] x [j1, j2]の和を法modで返します。空領域は0。                          |
| Method      | `iterator()`                                                               | `PrimitiveIterator.OfLong` | 元の値を行優先順に走査します。                                                       |
| Method      | `spliterator()`                                                            | `Spliterator.OfLong`       | iterator と同じ順の ORDERED・SIZED・SUBSIZED を持ちます。                            |
| Method      | `toString()`                                                               | `String`                   | 各行を半角スペース区切り、行間を改行した文字列として返します。                       |

継承するメソッド：

- [`LongCollection`](./ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`longStream`、`toArray`、`toList`
- `Iterable`：`forEach`

### `IntPrefixModSum3D`

| 種別        | シグネチャ                                                                 | 戻り値                    | 説明                                                                                 |
|-------------|----------------------------------------------------------------------------|---------------------------|--------------------------------------------------------------------------------------|
| Constructor | `IntPrefixModSum3D(int d, int h, int w, int mod, IntTernaryOperator init)` | —                         | 各座標に init(i, j, k) を (i, j, k) の辞書順で1回ずつ適用して構築します。            |
| Constructor | `IntPrefixModSum3D(int[][][] a, int mod)`                                  | —                         | 指定された配列から構築します。                                                       |
| Method      | `size()`                                                                   | `int`                     | 全要素数を返します。                                                                 |
| Method      | `inRange(int i, int j, int k)`                                             | `boolean`                 | 0 <= i < d かつ 0 <= j < h かつ 0 <= k < w かを返します。                            |
| Method      | `get(int i, int j, int k)`                                                 | `int`                     | 指定位置の元の値を返します。                                                         |
| Method      | `getOrDefault(int i, int j, int k, int defaultValue)`                      | `int`                     | 指定した座標の値を返します。いずれかの座標が範囲外の場合は defaultValue を返します。 |
| Method      | `sumAll()`                                                                 | `int`                     | 全要素の和を法modで返します。                                                        |
| Method      | `sum(int i, int j, int k)`                                                 | `int`                     | 閉直方体[0, i] x [0, j] x [0, k]の和を法modで返します。                              |
| Method      | `sum(int i1, int j1, int k1, int i2, int j2, int k2)`                      | `int`                     | 閉直方体[i1, i2] x [j1, j2] x [k1, k2]の和を法modで返します。空領域は0。             |
| Method      | `iterator()`                                                               | `PrimitiveIterator.OfInt` | 元の値を i, j, k の辞書順に走査します。                                              |
| Method      | `spliterator()`                                                            | `Spliterator.OfInt`       | iterator と同じ順の ORDERED・SIZED・SUBSIZED を持ちます。                            |
| Method      | `toString()`                                                               | `String`                  | 最終軸の要素を半角スペースで区切り、各行を改行した文字列として返します。             |

継承するメソッド：

- [`IntCollection`](./ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`toArray`、`toList`
- `Iterable`：`forEach`

### `LongPrefixModSum3D`

| 種別        | シグネチャ                                                                         | 戻り値                     | 説明                                                                                 |
|-------------|------------------------------------------------------------------------------------|----------------------------|--------------------------------------------------------------------------------------|
| Constructor | `LongPrefixModSum3D(int d, int h, int w, long mod, IntTernaryToLongFunction init)` | —                          | 各座標に init(i, j, k) を (i, j, k) の辞書順で1回ずつ適用して構築します。            |
| Constructor | `LongPrefixModSum3D(long[][][] a, long mod)`                                       | —                          | 指定された配列から構築します。                                                       |
| Method      | `size()`                                                                           | `int`                      | 全要素数を返します。                                                                 |
| Method      | `inRange(int i, int j, int k)`                                                     | `boolean`                  | 0 <= i < d かつ 0 <= j < h かつ 0 <= k < w かを返します。                            |
| Method      | `get(int i, int j, int k)`                                                         | `long`                     | 指定位置の元の値を返します。                                                         |
| Method      | `getOrDefault(int i, int j, int k, long defaultValue)`                             | `long`                     | 指定した座標の値を返します。いずれかの座標が範囲外の場合は defaultValue を返します。 |
| Method      | `sumAll()`                                                                         | `long`                     | 全要素の和を法modで返します。                                                        |
| Method      | `sum(int i, int j, int k)`                                                         | `long`                     | 閉直方体[0, i] x [0, j] x [0, k]の和を法modで返します。                              |
| Method      | `sum(int i1, int j1, int k1, int i2, int j2, int k2)`                              | `long`                     | 閉直方体[i1, i2] x [j1, j2] x [k1, k2]の和を法modで返します。空領域は0。             |
| Method      | `iterator()`                                                                       | `PrimitiveIterator.OfLong` | 元の値を i, j, k の辞書順に走査します。                                              |
| Method      | `spliterator()`                                                                    | `Spliterator.OfLong`       | iterator と同じ順の ORDERED・SIZED・SUBSIZED を持ちます。                            |
| Method      | `toString()`                                                                       | `String`                   | 最終軸の要素を半角スペースで区切り、各行を改行した文字列として返します。             |

継承するメソッド：

- [`LongCollection`](./ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`longStream`、`toArray`、`toList`
- `Iterable`：`forEach`

1D版は `public final int size`、2D版は `public final int h, w, size`、3D版は `public final int d, h, w, size` を公開します。MOD版は型に応じた `public final int mod` / `public final long mod` も公開します。

配列化は全次元とも一次元配列を返します。

## 利用例

[IntPrefixSumExample.java](../../../test/example/ds/arrays/IntPrefixSumExample.java) · [LongPrefixSumExample.java](../../../test/example/ds/arrays/LongPrefixSumExample.java) · [IntPrefixSum2DExample.java](../../../test/example/ds/arrays/IntPrefixSum2DExample.java) · [LongPrefixSum2DExample.java](../../../test/example/ds/arrays/LongPrefixSum2DExample.java) · [IntPrefixSum3DExample.java](../../../test/example/ds/arrays/IntPrefixSum3DExample.java) · [LongPrefixSum3DExample.java](../../../test/example/ds/arrays/LongPrefixSum3DExample.java) · [IntPrefixModSumExample.java](../../../test/example/ds/arrays/IntPrefixModSumExample.java) · [LongPrefixModSumExample.java](../../../test/example/ds/arrays/LongPrefixModSumExample.java) · [IntPrefixModSum2DExample.java](../../../test/example/ds/arrays/IntPrefixModSum2DExample.java) · [LongPrefixModSum2DExample.java](../../../test/example/ds/arrays/LongPrefixModSum2DExample.java) · [IntPrefixModSum3DExample.java](../../../test/example/ds/arrays/IntPrefixModSum3DExample.java) · [LongPrefixModSum3DExample.java](../../../test/example/ds/arrays/LongPrefixModSum3DExample.java)

## 制約・注意事項

- 1D版は getOrDefault(int i, int defaultValue) / getOrDefault(int i, long defaultValue) を継承します。2D・3D版は座標ごとに範囲を判定します。範囲外では指定値をそのまま返し、MOD版でも指定値の正規化は行いません。
- 1D版は空配列にも対応します。2D・3D版は各次元の長さが1以上で、配列が矩形または直方体である問題制約を前提とします。
- 閉区間の端点は有効な添字とし、1Dは `0 <= i, j < size`、2D・3Dは各座標が各軸の長さ未満の非負整数とします。端点が範囲外の場合は、空区間でも `IndexOutOfBoundsException` を投げます。`get` も範囲外で `IndexOutOfBoundsException` を投げます。
- 端点が有効で、いずれかの軸で始点が終点を超える区間和は、空区間・空領域として0を返します。この扱いは fenwick の数値版 `sum` と同じです。
- 半開区間 `[l, r)` は閉区間 `[l, r - 1]` へ変換して使用します。`l == r` の空区間は `1 <= l < size` のとき0を返し、`l = 0` や `l = size` では端点が範囲外となるため例外を投げます。
- 通常版は全次元で、累積値と構築・問い合わせの途中の加減算が long の範囲に収まる問題制約で使用します。
- MOD版は `mod > 0`、かつ全ての入力値が `0 <= value < mod` を満たす問題制約で使用します。
- MOD版の全ての `sum` は結果を `[0, mod)` に正規化します。この規則は `getOrDefault` / `getLastOrDefault` が返す指定値には適用しません。
- 1Dの `IntPrefixModSum` は構築・問い合わせの途中の加減算が int の範囲に収まる必要があります。その他のMOD版は途中の加減算が long の範囲に収まる必要があります。
- 全次元の iterator は終端後の取得で `NoSuchElementException` を投げます。
- Long版の2D初期化関数は `IntBinaryToLongFunction` を使い、行・列を `int` で受け取って値を `long` で返します。
- 構築後の更新には対応しません。

## 性能特性

`n` は全要素数、`d`, `h`, `w` は各次元の長さとします。関数の評価時間は別途加算します。

| 操作                                                                                             | 時間計算量 | 補足                                                                                           |
|--------------------------------------------------------------------------------------------------|------------|------------------------------------------------------------------------------------------------|
| 構築                                                                                             | `O(n)`     | 全次元で値を配置した後に `build` で累積します。                                                |
| `get`, `getOrDefault`, `sum`, `size`, 2D・3D版の `inRange`, 1D版の `getLast`, `getLastOrDefault` | `O(1)`     | `get` は1要素分の差分・包除原理の式を直接計算します。MOD版は結果を `[0, mod)` に正規化します。 |
| `toArray`, `toList`, `toString`                                                                  | `O(n)`     | —                                                                                              |
| iterator の生成・1要素取得                                                                       | `O(1)`     | 全要素の走査は `O(n)`                                                                          |

- **空間計算量**: 1Dは `O(n)`、2Dは `O(hw)`、3Dは `O(dhw)`。多次元版も累積値を一次元配列へ圧縮して保持します。

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                                                                                                                                                           |
|--------------------|------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2026-07-15 | 1Dの `IntPrefixSum` / `LongPrefixSum` を追加                                                                                                                                                                                   |
| **バージョン 2.0** | 2026-07-15 | 初期化関数コンストラクタとsupplierによる生成を追加                                                                                                                                                                             |
| **バージョン 3.0** | 2026-07-27 | 先頭ゼロ付きの内部表現と公開 `length`、1DのMOD版、2D・3D版、次元に応じた `toString()` を追加                                                                                                                                   |
| **バージョン 3.1** | 2026-10-23 | 1D版の iterator に終端例外を追加し、空配列の文字列化に対応。メソッドと内部補助処理の定義順を統一                                                                                                                               |
| **バージョン 4.0** | 2026-10-23 | 2D・3D版に getOrDefault を追加。1D版は共通インターフェースから継承。単純なループの書式を統一                                                                                                                                   |
| **バージョン 4.1** | 2026-10-24 | 全12クラスの get と引数付き sum に添字・閉区間の範囲検査を追加                                                                                                                                                                 |
| **バージョン 5.0** | 2026-10-24 | 1D版で配列インターフェースの getLast / getLastOrDefault を継承                                                                                                                                                                 |
| **バージョン 5.1** | 2026-10-25 | 3D版の区間和で局所添字名を i / j / k に統一                                                                                                                                                                                    |
| **バージョン 6.0** | 2026-10-25 | IntPrefixSum の累積値と sum の戻り値を long 化。2D・3D版に配列コンストラクタと型別コレクション実装を追加。2D版の inRange と公開 size を統一                                                                                    |
| **バージョン 6.1** | 2026-10-26 | Long版2Dの初期化関数を IntBinaryToLongFunction に統一。通常版・MOD版の2D・3D get を直接計算へ変更し、座標の重複検査を除去                                                                                                      |
| **バージョン 6.2** | 2026-10-27 | getと1D区間和で配列アクセスと重複する範囲検査を削除。座標変換で必要な内側の軸と区間順序の検査は維持                                                                                                                            |
| **バージョン 6.3** | 2026-10-27 | 全12クラス: 構築処理を build へ集約。IntPrefixSum2D / LongPrefixSum2D: toString に空判定を追加                                                                                                                                 |
| **バージョン 7.0** | 2026-10-27 | IntPrefixSum3D / LongPrefixSum3D / IntPrefixModSum3D / LongPrefixModSum3D: 初期化関数を座標を受け取る IntTernaryOperator / IntTernaryToLongFunction へ変更し、inRange を追加                                                   |
| **バージョン 8.0** | 2026-10-29 | 全12クラス: 全要素の和を返す `sum()` を fenwick と同じ `sumAll()` へ改名                                                                                                                                                       |
| **バージョン 8.1** | 2026-10-29 | 全12クラス: 引数付き `sum` が両端点を検査したうえで、始点が終点を超える区間を空区間として0を返すよう変更し、fenwick と扱いを統一                                                                                               |
| **バージョン 9.0** | 2026-10-29 | 1D版4クラス: 配列インターフェースを受け取るコンストラクタの引数型を IntCollection / LongCollection へ拡張し、iterator で読むよう変更。LongPrefixSum / IntPrefixModSum / LongPrefixModSum: 配列コピー前の常に真となる条件を削除 |
| **バージョン 9.1** | 2026-12-19 | 集計範囲の両端と空区間の扱いを Javadoc に集約                                                                                                                                                                                  |
| **バージョン 9.2** | 2026-12-19 | 区間の端点の説明を共通の命名規約に集約                                                                                                                                                                                         |
