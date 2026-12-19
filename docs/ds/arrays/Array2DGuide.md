# IntArray2D / LongArray2D / CharArray2D 利用ガイド

> 座標変換で回転・転置・反転を行うプリミティブ2次元配列。

[← README: Primitive Array Utilities](./README.md) · ソース: [IntArray2D.java](../../../src/lib/ds/arrays/IntArray2D.java) · [LongArray2D.java](../../../src/lib/ds/arrays/LongArray2D.java) · [CharArray2D.java](../../../src/lib/ds/arrays/CharArray2D.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

要素を一次元配列に保持し、論理座標 `(i, j)` を `base + i * di + j * dj` で物理位置へ変換します。
変換操作はデータを移動せず、論理寸法と座標変換の状態だけを変更します。

## 特徴

- 長方形の回転・転置・左右反転・上下反転を定数時間で合成できます。
- 寸法・初期値・配列から構築でき、座標関数による初期化は構築後に `setAll` を呼びます。コピーコンストラクタは向きも保持します。
- int / long / char の3種類を提供します。char版には数値演算用の `add` / `multiply` / `affine` は含めません。
- `set` は旧値、`add` / `multiply` / `affine` / `apply` は更新後の値を返します。
- `setAll` は現在の論理座標に従い全要素を更新します。
- iterator、配列化、Stream は現在の論理状態の行優先順に対応します。

### 型別クラス

| クラス                                                       | 対象型 | 選ぶ目安                             |
|--------------------------------------------------------------|--------|--------------------------------------|
| [`IntArray2D`](../../../src/lib/ds/arrays/IntArray2D.java)   | `int`  | int値のグリッドを回転・反転する場合  |
| [`LongArray2D`](../../../src/lib/ds/arrays/LongArray2D.java) | `long` | long値のグリッドを回転・反転する場合 |
| [`CharArray2D`](../../../src/lib/ds/arrays/CharArray2D.java) | `char` | 文字グリッドを回転・反転する場合     |

## 依存関係

- `java.util` の配列操作・添字検査・例外・プリミティブ iterator / spliterator
- `IntCollection` / `LongCollection`
- `IntBinaryOperator` / `LongBinaryOperator`、Long 版の座標初期化用の `lib.util.function.IntBinaryToLongFunction`
- 継承 API が使う `java.util.function` と `java.util.stream`

## API

3クラスとも `public final int size` を公開し、総要素数を保持します。`h()` / `w()` は回転・転置後の論理寸法を返します。

### `IntArray2D`

| 種別        | シグネチャ                                        | 戻り値                    | 説明                                                                                                       |
|-------------|---------------------------------------------------|---------------------------|------------------------------------------------------------------------------------------------------------|
| Constructor | `IntArray2D(int h, int w)`                        | —                         | 高さ h、幅 w の0初期化配列を構築します。                                                                   |
| Constructor | `IntArray2D(int h, int w, int v)`                 | —                         | 全要素を v で初期化します。                                                                                |
| Constructor | `IntArray2D(int h, int w, int[] a)`               | —                         | 配列の先頭 h * w 要素を行優先順でコピーします。配列長は要素数以上とします。                                |
| Constructor | `IntArray2D(int[][] a)`                           | —                         | 少なくとも1行を持つ長方形配列を行優先順でコピーします。各行の長さは等しいこと。                            |
| Constructor | `IntArray2D(IntArray2D other)`                    | —                         | 論理寸法・向き・全要素を保持する独立したコピーを構築します。                                               |
| Method      | `size()`                                          | `int`                     | 現在の要素数を返します。                                                                                   |
| Method      | `h()`                                             | `int`                     | 現在の論理状態の高さを返します。                                                                           |
| Method      | `w()`                                             | `int`                     | 現在の論理状態の幅を返します。                                                                             |
| Method      | `inRange(int i, int j)`                           | `boolean`                 | 0 <= i < h() かつ 0 <= j < w() かを返します。                                                              |
| Method      | `get(int i, int j)`                               | `int`                     | 指定した論理位置の値を返します。                                                                           |
| Method      | `getOrDefault(int i, int j, int defaultValue)`    | `int`                     | 指定した論理位置の値を返します。範囲外の場合は defaultValue を返します。                                   |
| Method      | `set(int i, int j, int v)`                        | `int`                     | 指定した論理位置を v に更新し、更新前の値を返します。                                                      |
| Method      | `add(int i, int j, int d)`                        | `int`                     | 指定した論理位置に d を加算し、更新後の値を返します。                                                      |
| Method      | `multiply(int i, int j, int m)`                   | `int`                     | 指定した論理位置を m 倍し、更新後の値を返します。                                                          |
| Method      | `affine(int i, int j, int m, int d)`              | `int`                     | 指定した論理位置を 現在値 * m + d に更新し、更新後の値を返します。                                         |
| Method      | `apply(int i, int j, int x, IntBinaryOperator f)` | `int`                     | 指定した論理位置を f(現在値, x) に更新し、更新後の値を返します。                                           |
| Method      | `fill(int v)`                                     | `IntArray2D`              | 全要素を v に更新します。論理寸法と向きは維持します。                                                      |
| Method      | `setAll(IntBinaryOperator init)`                  | `IntArray2D`              | 現在の論理座標に init を行優先順で適用して全要素を更新します。向きは維持します。                           |
| Method      | `rotateLeft()`                                    | `IntArray2D`              | 反時計回りに90度論理回転します。                                                                           |
| Method      | `rotateLeft(int distance)`                        | `IntArray2D`              | 反時計回りに90度単位で distance 回論理回転します。負数は逆方向を表します。                                 |
| Method      | `rotateRight()`                                   | `IntArray2D`              | 時計回りに90度論理回転します。                                                                             |
| Method      | `rotateRight(int distance)`                       | `IntArray2D`              | 時計回りに90度単位で distance 回論理回転します。負数は逆方向を表します。                                   |
| Method      | `transpose()`                                     | `IntArray2D`              | 論理状態を転置し、高さと幅を入れ替えます。                                                                 |
| Method      | `flipHorizontal()`                                | `IntArray2D`              | 論理状態を左右反転します。                                                                                 |
| Method      | `flipVertical()`                                  | `IntArray2D`              | 論理状態を上下反転します。                                                                                 |
| Method      | `toArray2D()`                                     | `int[][]`                 | 現在の論理状態を行優先順で独立した2次元配列へコピーします。                                                |
| Method      | `iterator()`                                      | `PrimitiveIterator.OfInt` | 現在の論理状態の行優先順に走査する iterator を返します。終端後の取得は NoSuchElementException を投げます。 |
| Method      | `spliterator()`                                   | `Spliterator.OfInt`       | 行優先順の ORDERED・SIZED・SUBSIZED を持つ spliterator を返します。                                        |
| Method      | `toString()`                                      | `String`                  | 論理状態の各行を半角スペース区切り、行間を改行した文字列として返します。要素がなければ空文字列を返します。 |

継承するメソッド：

- [`IntCollection`](./ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`toArray`、`toList`
- `Iterable`：`forEach`

### `LongArray2D`

| 種別        | シグネチャ                                          | 戻り値                     | 説明                                                                                                       |
|-------------|-----------------------------------------------------|----------------------------|------------------------------------------------------------------------------------------------------------|
| Constructor | `LongArray2D(int h, int w)`                         | —                          | 高さ h、幅 w の0初期化配列を構築します。                                                                   |
| Constructor | `LongArray2D(int h, int w, long v)`                 | —                          | 全要素を v で初期化します。                                                                                |
| Constructor | `LongArray2D(int h, int w, long[] a)`               | —                          | 配列の先頭 h * w 要素を行優先順でコピーします。配列長は要素数以上とします。                                |
| Constructor | `LongArray2D(long[][] a)`                           | —                          | 少なくとも1行を持つ長方形配列を行優先順でコピーします。各行の長さは等しいこと。                            |
| Constructor | `LongArray2D(LongArray2D other)`                    | —                          | 論理寸法・向き・全要素を保持する独立したコピーを構築します。                                               |
| Method      | `size()`                                            | `int`                      | 現在の要素数を返します。                                                                                   |
| Method      | `h()`                                               | `int`                      | 現在の論理状態の高さを返します。                                                                           |
| Method      | `w()`                                               | `int`                      | 現在の論理状態の幅を返します。                                                                             |
| Method      | `inRange(int i, int j)`                             | `boolean`                  | 0 <= i < h() かつ 0 <= j < w() かを返します。                                                              |
| Method      | `get(int i, int j)`                                 | `long`                     | 指定した論理位置の値を返します。                                                                           |
| Method      | `getOrDefault(int i, int j, long defaultValue)`     | `long`                     | 指定した論理位置の値を返します。範囲外の場合は defaultValue を返します。                                   |
| Method      | `set(int i, int j, long v)`                         | `long`                     | 指定した論理位置を v に更新し、更新前の値を返します。                                                      |
| Method      | `add(int i, int j, long d)`                         | `long`                     | 指定した論理位置に d を加算し、更新後の値を返します。                                                      |
| Method      | `multiply(int i, int j, long m)`                    | `long`                     | 指定した論理位置を m 倍し、更新後の値を返します。                                                          |
| Method      | `affine(int i, int j, long m, long d)`              | `long`                     | 指定した論理位置を 現在値 * m + d に更新し、更新後の値を返します。                                         |
| Method      | `apply(int i, int j, long x, LongBinaryOperator f)` | `long`                     | 指定した論理位置を f(現在値, x) に更新し、更新後の値を返します。                                           |
| Method      | `fill(long v)`                                      | `LongArray2D`              | 全要素を v に更新します。論理寸法と向きは維持します。                                                      |
| Method      | `setAll(IntBinaryToLongFunction init)`              | `LongArray2D`              | 現在の論理座標に init を行優先順で適用して全要素を更新します。向きは維持します。                           |
| Method      | `rotateLeft()`                                      | `LongArray2D`              | 反時計回りに90度論理回転します。                                                                           |
| Method      | `rotateLeft(int distance)`                          | `LongArray2D`              | 反時計回りに90度単位で distance 回論理回転します。負数は逆方向を表します。                                 |
| Method      | `rotateRight()`                                     | `LongArray2D`              | 時計回りに90度論理回転します。                                                                             |
| Method      | `rotateRight(int distance)`                         | `LongArray2D`              | 時計回りに90度単位で distance 回論理回転します。負数は逆方向を表します。                                   |
| Method      | `transpose()`                                       | `LongArray2D`              | 論理状態を転置し、高さと幅を入れ替えます。                                                                 |
| Method      | `flipHorizontal()`                                  | `LongArray2D`              | 論理状態を左右反転します。                                                                                 |
| Method      | `flipVertical()`                                    | `LongArray2D`              | 論理状態を上下反転します。                                                                                 |
| Method      | `toArray2D()`                                       | `long[][]`                 | 現在の論理状態を行優先順で独立した2次元配列へコピーします。                                                |
| Method      | `iterator()`                                        | `PrimitiveIterator.OfLong` | 現在の論理状態の行優先順に走査する iterator を返します。終端後の取得は NoSuchElementException を投げます。 |
| Method      | `spliterator()`                                     | `Spliterator.OfLong`       | 行優先順の ORDERED・SIZED・SUBSIZED を持つ spliterator を返します。                                        |
| Method      | `toString()`                                        | `String`                   | 論理状態の各行を半角スペース区切り、行間を改行した文字列として返します。要素がなければ空文字列を返します。 |

継承するメソッド：

- [`LongCollection`](./ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`longStream`、`toArray`、`toList`
- `Iterable`：`forEach`

### `CharArray2D`

| 種別        | シグネチャ                                         | 戻り値                    | 説明                                                                                                             |
|-------------|----------------------------------------------------|---------------------------|------------------------------------------------------------------------------------------------------------------|
| Constructor | `CharArray2D(int h, int w)`                        | —                         | 高さ h、幅 w の0初期化配列を構築します。                                                                         |
| Constructor | `CharArray2D(int h, int w, char v)`                | —                         | 高さ h、幅 w の全要素を v で初期化します。                                                                       |
| Constructor | `CharArray2D(int h, int w, char[] a)`              | —                         | 配列の先頭 h * w 文字を行優先順でコピーします。配列長は要素数以上とします。                                      |
| Constructor | `CharArray2D(char[][] a)`                          | —                         | 少なくとも1行を持つ長方形配列を行優先順でコピーします。各行の長さは等しいこと。                                  |
| Constructor | `CharArray2D(String[] s)`                          | —                         | 各文字列を1行として行優先順でコピーします。幅は先頭行の長さとし、各文字列の長さはそれ以上とします。              |
| Constructor | `CharArray2D(CharArray2D other)`                   | —                         | 論理寸法・向き・全要素を保持する独立したコピーを構築します。                                                     |
| Method      | `size()`                                           | `int`                     | 現在の要素数を返します。                                                                                         |
| Method      | `h()`                                              | `int`                     | 現在の論理状態の高さを返します。                                                                                 |
| Method      | `w()`                                              | `int`                     | 現在の論理状態の幅を返します。                                                                                   |
| Method      | `inRange(int i, int j)`                            | `boolean`                 | 0 <= i < h() かつ 0 <= j < w() かを返します。                                                                    |
| Method      | `get(int i, int j)`                                | `char`                    | 指定した論理位置の値を返します。                                                                                 |
| Method      | `getOrDefault(int i, int j, char defaultValue)`    | `char`                    | 指定した論理位置の値を返します。範囲外の場合は defaultValue を返します。                                         |
| Method      | `set(int i, int j, char v)`                        | `char`                    | 指定した論理位置を v に更新し、更新前の値を返します。                                                            |
| Method      | `apply(int i, int j, char x, IntBinaryOperator f)` | `char`                    | 指定した論理位置を (char) f(現在値, x) に更新し、更新後の値を返します。                                          |
| Method      | `fill(char v)`                                     | `CharArray2D`             | 全要素を v に更新します。論理寸法と向きは維持します。                                                            |
| Method      | `setAll(IntBinaryOperator init)`                   | `CharArray2D`             | 現在の論理座標に init を行優先順で適用して全要素を更新します。関数の結果は char に変換します。向きは維持します。 |
| Method      | `rotateLeft()`                                     | `CharArray2D`             | 反時計回りに90度論理回転します。                                                                                 |
| Method      | `rotateLeft(int distance)`                         | `CharArray2D`             | 反時計回りに90度単位で distance 回論理回転します。負数は逆方向を表します。                                       |
| Method      | `rotateRight()`                                    | `CharArray2D`             | 時計回りに90度論理回転します。                                                                                   |
| Method      | `rotateRight(int distance)`                        | `CharArray2D`             | 時計回りに90度単位で distance 回論理回転します。負数は逆方向を表します。                                         |
| Method      | `transpose()`                                      | `CharArray2D`             | 論理状態を転置し、高さと幅を入れ替えます。                                                                       |
| Method      | `flipHorizontal()`                                 | `CharArray2D`             | 論理状態を左右反転します。                                                                                       |
| Method      | `flipVertical()`                                   | `CharArray2D`             | 論理状態を上下反転します。                                                                                       |
| Method      | `toArray2D()`                                      | `char[][]`                | 現在の論理状態を行優先順で独立した2次元配列へコピーします。                                                      |
| Method      | `iterator()`                                       | `PrimitiveIterator.OfInt` | 現在の論理状態の行優先順に走査する iterator を返します。終端後の取得は NoSuchElementException を投げます。       |
| Method      | `spliterator()`                                    | `Spliterator.OfInt`       | 行優先順の ORDERED・SIZED・SUBSIZED を持つ spliterator を返します。                                              |
| Method      | `toString()`                                       | `String`                  | 各行の文字を区切りなしで連結し、行間を改行した文字列を返します。                                                 |

継承するメソッド：

- [`IntCollection`](./ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`toArray`、`toList`
- `Iterable`：`forEach`

`CharArray2D` の `toArray()` は文字を int に拡張した一次元配列を返します。

## 利用例

[IntArray2DExample.java](../../../test/example/ds/arrays/IntArray2DExample.java) · [LongArray2DExample.java](../../../test/example/ds/arrays/LongArray2DExample.java) · [CharArray2DExample.java](../../../test/example/ds/arrays/CharArray2DExample.java)

## 制約・注意事項

- 寸法は非負で、`h * w` が int の範囲内かつ配列として確保可能であること。寸法の検査は行いません。
- 2次元配列からの構築は少なくとも1行を持つ長方形配列を前提とし、幅を先頭行から決めます。一次元配列からの構築は配列長が `h * w` 以上であること。
- 座標は0始まりの `(行, 列)`。現在の論理寸法の `[0, h()) × [0, w())` を有効範囲とします。
- `get` / `set` / `add` / `multiply` / `affine` / `apply` は範囲外で `IndexOutOfBoundsException` を投げます。`getOrDefault` は指定値を返します。
- `set` は更新前の値を返します。他の要素更新演算は更新後の値を返します。算術演算は int / long の演算規則に従います。
- 回転数は90度単位で、負数は逆方向を表します。回転・転置・反転はこのインスタンスを変更して自身を返します。
- `fill` / `setAll` は論理寸法と向きを維持します。`setAll` は現在の論理座標で関数を評価します。
- `apply` / `setAll` の関数内、および iterator / spliterator / Stream とそれらを使う一括処理の実行中は、回転・転置・反転を行いません。これらの操作は座標から配列位置への対応や論理寸法を変更します。`apply` は関数評価前の配列位置へ書き込み、`setAll` と走査は処理中の論理状態を参照するため、途中で変更すると対象位置が一致しなくなります。変更検出は保証しません。
- コピーコンストラクタは内部配列を共有しません。`toArray` / `toArray2D` も独立した配列を返します。
- `CharArray2D` は UTF-16 のコード単位を扱います。`apply` / `setAll` と初期化関数の結果は char に変換します。文字列化では行内に区切りを入れません。
- `equals` / `hashCode` は `Object` の実装を継承します。内容比較は行いません。

## 性能特性

`h`, `w` は現在の論理寸法、`n = h * w` は要素数とします。

| 操作                                               | 時間計算量 | 補足                |
|----------------------------------------------------|------------|---------------------|
| 配列確保・初期値指定・一次元配列・コピーによる構築 | `O(n)`     | 追加領域 `O(n)`     |
| 2次元配列・座標関数による構築                      | `O(h + n)` | 追加領域 `O(n)`     |
| 要素の取得・更新、寸法取得、範囲判定               | `O(1)`     | 追加領域 `O(1)`     |
| 回転（回数指定を含む）・転置・反転                 | `O(1)`     | 追加領域 `O(1)`     |
| `fill`, `contains`, 全要素の走査                   | `O(n)`     | 追加領域 `O(1)`     |
| `setAll`                                           | `O(h + n)` | 追加領域 `O(1)`     |
| `toArray`, `toList`, `toString`                    | `O(n)`     | 追加領域 `O(n)`     |
| `toArray2D`                                        | `O(h + n)` | 追加領域 `O(h + n)` |
| iterator / spliterator / Stream の生成             | `O(1)`     | 追加領域 `O(1)`     |

関数の評価時間は別途加算します。iterator の1要素取得は `O(1)`。本体の使用領域は `O(n)`。変換後の配列化では論理順の添字計算を行います。寸法が正なら `O(h + n)` は `O(n)` です。

- **空間計算量**: 本体は `O(n)`

`rotateLeft()` / `rotateRight()` はそれぞれ1回の座標変換で90度回転します。回数指定では4で剰余を取り、対応する回転を最大3回行います。

## 実装履歴

| バージョン          | 日付       | 対象クラス・変更内容                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
|---------------------|------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0**  | 2025-11-19 | 一次元圧縮格納、`get` / `set`、90度回転、正方行列の転置、iterator を備える2次元配列として初回実装                                                                                                                                                                                                                                                                                                                                                                                                                  |
| **バージョン 2.0**  | 2026-06-11 | 配列ライブラリの名称・構成変更に合わせて再編                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| **バージョン 3.0**  | 2026-07-10 | import可能な `lib.ds` パッケージ構成へ移行                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| **バージョン 4.0**  | 2026-07-12 | `lib.ds.arrays` パッケージへ移動し、配列データ構造群として再編                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| **バージョン 5.0**  | 2026-07-27 | `h()` / `w()`、公開 `length`、論理状態を行単位で出力する `toString()` を追加                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| **バージョン 5.1**  | 2026-10-22 | `LongArray2D` の初期値関数を `(int, int) -> long` に特化した `IntBinaryToLongFunction` へ変更                                                                                                                                                                                                                                                                                                                                                                                                                      |
| **バージョン 6.0**  | 2026-10-22 | 寸法・配列・関数による構築、`fill`、論理配列へのコピー、回転数指定、長方形の転置と変換操作の合成に対応                                                                                                                                                                                                                                                                                                                                                                                                             |
| **バージョン 7.0**  | 2026-10-23 | 座標変換を `base` / `di` / `dj` による添字計算へ変更。`flipHorizontal` / `flipVertical`、`inRange`、`getOrDefault`、`add`、`multiply`、`affine`、`apply` を追加。`lRotate` / `rRotate` を `rotateLeft` / `rotateRight` へ改名。`IntCollection` / `LongCollection` を実装し、`iterator()` を論理順へ変更。`toFlatArray()` を `toArray()` に置換し、`length` を `size` に変更。範囲外座標で `IndexOutOfBoundsException` を投げるよう変更。`set` の戻り値を更新後の値に変更。空の配列の `toString()` を空文字列に変更 |
| **バージョン 8.0**  | 2026-10-23 | 初期値・コピーによる構築と論理座標による setAll を追加。set を旧値返却へ変更。変換操作を自身の返却に対応させ、ORDERED の spliterator を追加                                                                                                                                                                                                                                                                                                                                                                        |
| **バージョン 9.0**  | 2026-10-23 | CharArray2D を追加。文字列化の容量に改行分を含め、論理座標による setAll と数値版に揃えたメソッド順を採用                                                                                                                                                                                                                                                                                                                                                                                                           |
| **バージョン 9.1**  | 2026-10-23 | 物理添字と返却用配列の名前、二重ループの書式を統一                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| **バージョン 9.2**  | 2026-10-25 | 3クラスの右回転を直接の座標変換へ変更し、左右の回数指定処理を統一                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| **バージョン 9.3**  | 2026-10-27 | 初期値引数名をvに統一し、Int版の未使用Math importを削除                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| **バージョン 9.4**  | 2026-10-27 | LongArray2D: int[] / int[][] のコンストラクタを削除。3クラス: 座標関数による構築を setAll へ委譲し、toString の行区切りの処理を統一                                                                                                                                                                                                                                                                                                                                                                                |
| **バージョン 10.0** | 2026-10-27 | CharArray2D: 文字列配列からのコンストラクタを追加                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| **バージョン 11.0** | 2026-10-28 | 3クラス: 座標関数を受け取るコンストラクタを削除し、関数による初期化を setAll に一本化。fill・setAll が自身を返すように変更                                                                                                                                                                                                                                                                                                                                                                                         |
| **バージョン 11.1** | 2026-12-19 | 向きと座標、コピー順と更新時の戻り値を Javadoc に集約                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
