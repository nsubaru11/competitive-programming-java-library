# Triple Map 利用ガイド

> int の3つ組 (a, b, c) をキーとするハッシュマップ `IntTripleIntMap`・`IntTripleLongMap` の仕様をまとめます。

[← README: HashMap](./README.md) · ソース: [IntTripleIntMap.java](../../../src/lib/ds/map/IntTripleIntMap.java) · [IntTripleLongMap.java](../../../src/lib/ds/map/IntTripleLongMap.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

キー (a, b, c) を1つの long へパックし、[整数型マップ](./MapGuide.md) の `LongIntMap`・`LongLongMap` へ委譲するハッシュマップです。各成分に 2^20 = 1,048,576 を加えた下位21bitを、a を bit 42〜62、b を bit 21〜41、c を bit 0〜20 に置いた long へパックします。復元時は同じ値を減算します。
各成分は -2^20 = -1,048,576 以上 2^20 - 1 = 1,048,575 以下とします。
戻り値・既定値・走査順の仕様は委譲先と同じです。要素数を n、委譲先の容量を c とします。

## 特徴

- (a, b, c) を引数で直接受け取り、呼び出し側でパックしません。
- 走査系メソッドと `computeIfAbsent` の関数はキーを成分へ復元して受け取ります。
- `keys`・`entries` は委譲先の内部配列を直接走査し、戻り値の配列だけを確保します。
- コピーコンストラクタで内部配列を共有しない複製を作れます。

### 型別クラス

| クラス                                                              | 値型   | 委譲先        | 選ぶ目安                             |
|---------------------------------------------------------------------|--------|---------------|--------------------------------------|
| [`IntTripleIntMap`](../../../src/lib/ds/map/IntTripleIntMap.java)   | `int`  | `LongIntMap`  | 3次元の状態に int 値を対応させる場合 |
| [`IntTripleLongMap`](../../../src/lib/ds/map/IntTripleLongMap.java) | `long` | `LongLongMap` | 値に long が必要な場合               |

## 依存関係

- [LongIntMap](../../../src/lib/ds/map/LongIntMap.java)、[LongLongMap](../../../src/lib/ds/map/LongLongMap.java)
- Java標準ライブラリ: `java.util.function` の `IntBinaryOperator`・`LongBinaryOperator`・`IntConsumer`・`LongConsumer`
- `lib.util.function`: [IntTernaryConsumer](../../../src/lib/util/function/IntTernaryConsumer.java)、[IntQuaternaryConsumer](../../../src/lib/util/function/IntQuaternaryConsumer.java)、[IntTernaryLongConsumer](../../../src/lib/util/function/IntTernaryLongConsumer.java)、[IntTernaryOperator](../../../src/lib/util/function/IntTernaryOperator.java)、[IntTernaryToLongFunction](../../../src/lib/util/function/IntTernaryToLongFunction.java)

## API

### `IntTripleIntMap`

[ソース](../../../src/lib/ds/map/IntTripleIntMap.java)

| 種別        | シグネチャ                                                                                | 戻り値    | 説明                                                                                      |
|-------------|-------------------------------------------------------------------------------------------|-----------|-------------------------------------------------------------------------------------------|
| Constructor | `IntTripleIntMap()`                                                                       | —         | 想定要素数1024、defaultValue 0 で構築します。                                             |
| Constructor | `IntTripleIntMap(int expectedSize)`                                                       | —         | 想定要素数 expectedSize、defaultValue 0 で構築します。                                    |
| Constructor | `IntTripleIntMap(int expectedSize, int defaultValue)`                                     | —         | 想定要素数 expectedSize と defaultValue を指定して構築します。                            |
| Constructor | `IntTripleIntMap(IntTripleIntMap other)`                                                  | —         | 既定値・エントリ・容量を引き継ぐ独立したコピーを構築します。                              |
| Method      | `size()`                                                                                  | `int`     | 要素数を返します。                                                                        |
| Method      | `isEmpty()`                                                                               | `boolean` | 要素数が0かを返します。                                                                   |
| Method      | `getDefaultValue()`                                                                       | `int`     | defaultValue を返します。                                                                 |
| Method      | `setDefaultValue(int defaultValue)`                                                       | `void`    | defaultValue を変更します。既存のエントリは変更しません。                                 |
| Method      | `containsKey(int a, int b, int c)`                                                        | `boolean` | キー (a, b, c) が存在するかを返します。                                                   |
| Method      | `get(int a, int b, int c)`                                                                | `int`     | キー (a, b, c) の値を返します。未存在なら defaultValue を返し、挿入しません。             |
| Method      | `getOrDefault(int a, int b, int c, int defaultValue)`                                     | `int`     | キー (a, b, c) の値を返します。未存在なら引数の defaultValue を返します。                 |
| Method      | `put(int a, int b, int c, int value)`                                                     | `int`     | value を格納し、以前の値を返します。未存在なら value を挿入して defaultValue を返します。 |
| Method      | `putIfAbsent(int a, int b, int c, int value)`                                             | `int`     | 存在すれば何もせず既存値を返します。未存在なら value を挿入して defaultValue を返します。 |
| Method      | `computeIfAbsent(int a, int b, int c, IntTernaryOperator f)`                              | `int`     | 未存在なら f(a, b, c) を挿入して返します。存在すれば f を呼ばずに既存値を返します。       |
| Method      | `remove(int a, int b, int c)`                                                             | `int`     | キー (a, b, c) を削除し、削除した値を返します。未存在なら defaultValue を返します。       |
| Method      | `increment(int a, int b, int c)`                                                          | `int`     | 1を加えた値を格納して返します。未存在なら defaultValue + 1 を挿入します。                 |
| Method      | `decrement(int a, int b, int c)`                                                          | `int`     | 1を引いた値を格納して返します。未存在なら defaultValue - 1 を挿入します。                 |
| Method      | `add(int a, int b, int c, int delta)`                                                     | `int`     | delta を加えた値を格納して返します。未存在なら defaultValue + delta を挿入します。        |
| Method      | `addOrDefault(int a, int b, int c, int delta, int absentValue)`                           | `int`     | 存在すれば delta を加え、未存在なら absentValue を挿入します。格納した値を返します。      |
| Method      | `mergeMin(int a, int b, int c, int value)`                                                | `int`     | 存在すれば min(既存値, value)、未存在なら value を格納し、格納した値を返します。          |
| Method      | `mergeMax(int a, int b, int c, int value)`                                                | `int`     | 存在すれば max(既存値, value)、未存在なら value を格納し、格納した値を返します。          |
| Method      | `merge(int a, int b, int c, int value, IntBinaryOperator f)`                              | `int`     | 存在すれば f(既存値, value)、未存在なら value を格納し、格納した値を返します。            |
| Method      | `clear()`                                                                                 | `void`    | 全エントリを O(1) で削除します。容量は変えません。                                        |
| Method      | `keys()`                                                                                  | `int[][]` | `[3][size]` 形式でキーを返します。`res[j][i]` は i 番目のキーの第 j 成分（0始まり）です。 |
| Method      | `values()`                                                                                | `int[]`   | 値を走査順に並べた配列を返します。                                                        |
| Method      | `entries()`                                                                               | `int[][]` | `[4][size]` 形式でエントリを返します。res[0..2] がキーの各成分、res[3] が値です。         |
| Method      | `forEach(IntQuaternaryConsumer action)`                                                   | `void`    | 全エントリを (a, b, c, value) で走査します。                                              |
| Method      | `forEachKey(IntTernaryConsumer action)`                                                   | `void`    | 全キーを (a, b, c) で走査します。                                                         |
| Method      | `forEachValue(IntConsumer action)`                                                        | `void`    | 全値を走査します。                                                                        |
| Method      | `reduce(long identity, EntryToLongAccumulator accumulator)`                               | `long`    | identity から accumulator(累積値, a, b, c, value) を走査順に適用した結果を返します。      |
| Method      | `reduceKeys(long identity, KeysToLongAccumulator accumulator)`                            | `long`    | identity から accumulator(累積値, a, b, c) を走査順に適用した結果を返します。             |
| Method      | `reduceValues(long identity, LongBinaryOperator accumulator)`                             | `long`    | identity から accumulator(累積値, value) を走査順に適用した結果を返します。               |
| Interface   | `KeysToLongAccumulator.apply(long accumulator, int key1, int key2, int key3)`             | `long`    | キーの集約関数。reduceKeys が受け取ります。                                               |
| Interface   | `EntryToLongAccumulator.apply(long accumulator, int key1, int key2, int key3, int value)` | `long`    | エントリの集約関数。reduce が受け取ります。                                               |

### `IntTripleLongMap`

[ソース](../../../src/lib/ds/map/IntTripleLongMap.java)

`IntTripleIntMap` の値を `long` に、値の関数型を `LongBinaryOperator`・`IntTernaryToLongFunction`・`IntTernaryLongConsumer`・`LongConsumer` に置き換えた API を持ちます。委譲先は `LongLongMap` です。

| 種別        | シグネチャ                                                                                 | 戻り値     | 説明                                                                                      |
|-------------|--------------------------------------------------------------------------------------------|------------|-------------------------------------------------------------------------------------------|
| Constructor | `IntTripleLongMap()`                                                                       | —          | 想定要素数1024、defaultValue 0 で構築します。                                             |
| Constructor | `IntTripleLongMap(int expectedSize)`                                                       | —          | 想定要素数 expectedSize、defaultValue 0 で構築します。                                    |
| Constructor | `IntTripleLongMap(int expectedSize, long defaultValue)`                                    | —          | 想定要素数 expectedSize と defaultValue を指定して構築します。                            |
| Constructor | `IntTripleLongMap(IntTripleLongMap other)`                                                 | —          | 既定値・エントリ・容量を引き継ぐ独立したコピーを構築します。                              |
| Method      | `size()`                                                                                   | `int`      | 要素数を返します。                                                                        |
| Method      | `isEmpty()`                                                                                | `boolean`  | 要素数が0かを返します。                                                                   |
| Method      | `getDefaultValue()`                                                                        | `long`     | defaultValue を返します。                                                                 |
| Method      | `setDefaultValue(long defaultValue)`                                                       | `void`     | defaultValue を変更します。既存のエントリは変更しません。                                 |
| Method      | `containsKey(int a, int b, int c)`                                                         | `boolean`  | キー (a, b, c) が存在するかを返します。                                                   |
| Method      | `get(int a, int b, int c)`                                                                 | `long`     | キー (a, b, c) の値を返します。未存在なら defaultValue を返し、挿入しません。             |
| Method      | `getOrDefault(int a, int b, int c, long defaultValue)`                                     | `long`     | キー (a, b, c) の値を返します。未存在なら引数の defaultValue を返します。                 |
| Method      | `put(int a, int b, int c, long value)`                                                     | `long`     | value を格納し、以前の値を返します。未存在なら value を挿入して defaultValue を返します。 |
| Method      | `putIfAbsent(int a, int b, int c, long value)`                                             | `long`     | 存在すれば何もせず既存値を返します。未存在なら value を挿入して defaultValue を返します。 |
| Method      | `computeIfAbsent(int a, int b, int c, IntTernaryToLongFunction f)`                         | `long`     | 未存在なら f(a, b, c) を挿入して返します。存在すれば f を呼ばずに既存値を返します。       |
| Method      | `remove(int a, int b, int c)`                                                              | `long`     | キー (a, b, c) を削除し、削除した値を返します。未存在なら defaultValue を返します。       |
| Method      | `increment(int a, int b, int c)`                                                           | `long`     | 1を加えた値を格納して返します。未存在なら defaultValue + 1 を挿入します。                 |
| Method      | `decrement(int a, int b, int c)`                                                           | `long`     | 1を引いた値を格納して返します。未存在なら defaultValue - 1 を挿入します。                 |
| Method      | `add(int a, int b, int c, long delta)`                                                     | `long`     | delta を加えた値を格納して返します。未存在なら defaultValue + delta を挿入します。        |
| Method      | `addOrDefault(int a, int b, int c, long delta, long absentValue)`                          | `long`     | 存在すれば delta を加え、未存在なら absentValue を挿入します。格納した値を返します。      |
| Method      | `mergeMin(int a, int b, int c, long value)`                                                | `long`     | 存在すれば min(既存値, value)、未存在なら value を格納し、格納した値を返します。          |
| Method      | `mergeMax(int a, int b, int c, long value)`                                                | `long`     | 存在すれば max(既存値, value)、未存在なら value を格納し、格納した値を返します。          |
| Method      | `merge(int a, int b, int c, long value, LongBinaryOperator f)`                             | `long`     | 存在すれば f(既存値, value)、未存在なら value を格納し、格納した値を返します。            |
| Method      | `clear()`                                                                                  | `void`     | 全エントリを O(1) で削除します。容量は変えません。                                        |
| Method      | `keys()`                                                                                   | `int[][]`  | `[3][size]` 形式でキーを返します。`res[j][i]` は i 番目のキーの第 j 成分（0始まり）です。 |
| Method      | `values()`                                                                                 | `long[]`   | 値を走査順に並べた配列を返します。                                                        |
| Method      | `entries()`                                                                                | `long[][]` | `[4][size]` 形式でエントリを返します。res[0..2] がキーの各成分、res[3] が値です。         |
| Method      | `forEach(IntTernaryLongConsumer action)`                                                   | `void`     | 全エントリを (a, b, c, value) で走査します。                                              |
| Method      | `forEachKey(IntTernaryConsumer action)`                                                    | `void`     | 全キーを (a, b, c) で走査します。                                                         |
| Method      | `forEachValue(LongConsumer action)`                                                        | `void`     | 全値を走査します。                                                                        |
| Method      | `reduce(long identity, EntryToLongAccumulator accumulator)`                                | `long`     | identity から accumulator(累積値, a, b, c, value) を走査順に適用した結果を返します。      |
| Method      | `reduceKeys(long identity, KeysToLongAccumulator accumulator)`                             | `long`     | identity から accumulator(累積値, a, b, c) を走査順に適用した結果を返します。             |
| Method      | `reduceValues(long identity, LongBinaryOperator accumulator)`                              | `long`     | identity から accumulator(累積値, value) を走査順に適用した結果を返します。               |
| Interface   | `KeysToLongAccumulator.apply(long accumulator, int key1, int key2, int key3)`              | `long`     | キーの集約関数。reduceKeys が受け取ります。                                               |
| Interface   | `EntryToLongAccumulator.apply(long accumulator, int key1, int key2, int key3, long value)` | `long`     | エントリの集約関数。reduce が受け取ります。                                               |

## 利用例

[IntTripleIntMapExample.java](../../../test/example/ds/map/IntTripleIntMapExample.java) · [IntTripleLongMapExample.java](../../../test/example/ds/map/IntTripleLongMapExample.java)

## 制約・注意事項

- 各成分は -2^20 = -1,048,576 以上 2^20 - 1 = 1,048,575 以下とします。範囲外の成分は検査せず、オフセット変換後の下位21bitだけが残るため、別のキーと衝突します。
- キーの成分の順序は区別します。(a, b, c) と (c, b, a) は別のキーです。
- `expectedSize`・`defaultValue`・戻り値・`computeIfAbsent` の再探索・走査順などの委譲先と共通の仕様は [整数型マップの制約・注意事項](./MapGuide.md#制約注意事項) に従います。

## 性能特性

| 操作              | 時間計算量   | 補足                                                                                                                     |
|-------------------|--------------|--------------------------------------------------------------------------------------------------------------------------|
| 全操作            | 委譲先と同じ | パックとアンパックの定数コストを加えます。委譲先の計算量は [整数型マップの性能特性](./MapGuide.md#性能特性) にあります。 |
| `computeIfAbsent` | 委譲先と同じ | キー成分を捕捉するラムダを呼び出しごとに生成します。                                                                     |
| `keys`・`entries` | O(c)         | 委譲先の内部配列を直接走査し、戻り値の配列だけを確保します。                                                             |

- **空間計算量**: O(c)。委譲先と同じです。

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                                                                                                                                                         |
|--------------------|------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2026-04-27 | Triple 系2クラスを初回実装                                                                                                                                                                                                   |
| **バージョン 2.0** | 2026-05-10 | `reduce`・`reduceKeys`・`reduceValues` と対応する Accumulator を追加し、`final` 修飾子の付与やキー分解コードの統一など実装を調整                                                                                             |
| **バージョン 3.0** | 2026-08-02 | 委譲先を `LongIntMap`・`LongLongMap` に変更し、未存在キーの `get` が0を返す仕様に対応                                                                                                                                        |
| **バージョン 4.0** | 2026-08-03 | 符号付き21bitのオフセットパック、変更可能な `defaultValue`、抽出時の中間配列削除に対応                                                                                                                                       |
| **バージョン 5.0** | 2026-08-08 | `computeIfAbsent`、`mergeMin`、`mergeMax` を追加。走査・通常変換は汎用 function 型、reduce は用途固有の Accumulator 型へ整理                                                                                                 |
| **バージョン 6.0** | 2026-10-28 | `put`・`putIfAbsent`・`remove` が操作前の値（未存在なら `defaultValue`）を返すよう変更し、`remove` の戻り値を `boolean` から値の型へ変更。コピーコンストラクタを追加。`pack` のオフセット加算を int 演算へ整理（結果は不変） |
| **バージョン 6.1** | 2026-10-29 | 全クラス: `merge`・`computeIfAbsent` の関数の引数名を op から f へ変更                                                                                                                                                       |
| **バージョン 6.2** | 2026-12-19 | キーの範囲と配列の各行の意味を Javadoc に集約                                                                                                                                                                                |
