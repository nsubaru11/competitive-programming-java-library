# IntMutableArray / LongMutableArray 利用ガイド

> [`IntMutableArray`](../../../src/lib/ds/arrays/IntMutableArray.java) と [`LongMutableArray`](../../../src/lib/ds/arrays/LongMutableArray.java) は、`IntArray` / `LongArray` に添字更新を追加するインターフェースです。

[← README: Primitive Array Utilities](./README.md) · ソース: [IntMutableArray.java](../../../src/lib/ds/arrays/IntMutableArray.java) · [LongMutableArray.java](../../../src/lib/ds/arrays/LongMutableArray.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

具体的な格納形式に依存せず、論理添字による要素更新と一括更新を行います。要素数を変える操作は含みません。

## 特徴

- 読み取り API と更新 API を型レベルで分離します。
- `set` は更新前の値を返すため、別途 `get` せず差分処理が可能です。
- 加算・乗算・アフィン更新・二項関数による更新、要素交換・区間反転に対応します。
- `fill` と `setAll` を共通の既定メソッドとして提供します。
- `CircularArray` と `ArrayDeque` を同じ更新可能配列として扱えます。
- `int` / `long` のプリミティブ特化によりボクシングを回避します。

### 型別クラス

| クラス                                                                 | 対象型 | 選ぶ目安                                       |
|------------------------------------------------------------------------|--------|------------------------------------------------|
| [`IntMutableArray`](../../../src/lib/ds/arrays/IntMutableArray.java)   | `int`  | int値の配列を更新可能な引数として受け取る場合  |
| [`LongMutableArray`](../../../src/lib/ds/arrays/LongMutableArray.java) | `long` | long値の配列を更新可能な引数として受け取る場合 |

## 依存関係

- `java.util.Objects`
- [`lib.ds.arrays.IntArray`](../../../src/lib/ds/arrays/IntArray.java)
- [`lib.ds.arrays.LongArray`](../../../src/lib/ds/arrays/LongArray.java)
- `java.util.function.IntUnaryOperator`
- `java.util.function.IntToLongFunction`
- `java.util.function.IntBinaryOperator` / `LongBinaryOperator`

## API

### `IntMutableArray`

| 種別   | シグネチャ                                 | 戻り値            | 説明                                                                                   |
|--------|--------------------------------------------|-------------------|----------------------------------------------------------------------------------------|
| Method | `set(int i, int v)`                        | `int`             | 指定位置を更新し、更新前の値を返します。                                               |
| Method | `add(int i, int d)`                        | `int`             | 指定位置に d を加算し、更新後の値を返します。                                          |
| Method | `multiply(int i, int m)`                   | `int`             | 指定位置を m 倍し、更新後の値を返します。                                              |
| Method | `affine(int i, int m, int d)`              | `int`             | 現在値 * m + d に更新し、更新後の値を返します。                                        |
| Method | `apply(int i, int x, IntBinaryOperator f)` | `int`             | f(現在値, x) に更新し、更新後の値を返します。                                          |
| Method | `fill(int v)`                              | `IntMutableArray` | 全要素を指定値で更新します。要素数は変えません。                                       |
| Method | `setAll(IntUnaryOperator init)`            | `IntMutableArray` | 各論理添字に対して生成した値で全要素を更新します。init は添字の昇順に1回ずつ呼びます。 |
| Method | `swap(int i, int j)`                       | `IntMutableArray` | 指定した2要素を交換し、自身を返します。                                                |
| Method | `reverse()`                                | `IntMutableArray` | 全要素の順序を反転し、自身を返します。                                                 |
| Method | `reverse(int l, int r)`                    | `IntMutableArray` | 半開区間 [l, r) 内の順序を反転し、自身を返します。                                     |

継承するメソッド：

- [`IntArray`](./ArrayGuide.md#intarray)：`get`、`getFirst`、`getFirstOrDefault`、`getLast`、`getLastOrDefault`、`getOrDefault`、`indexOf`、`lastIndexOf`、`spliterator`
- [`IntCollection`](./ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`iterator`、`size`、`toArray`、`toList`
- `Iterable`：`forEach`

### `LongMutableArray`

| 種別   | シグネチャ                                   | 戻り値             | 説明                                                                                   |
|--------|----------------------------------------------|--------------------|----------------------------------------------------------------------------------------|
| Method | `set(int i, long v)`                         | `long`             | 指定位置を更新し、更新前の値を返します。                                               |
| Method | `add(int i, long d)`                         | `long`             | 指定位置に d を加算し、更新後の値を返します。                                          |
| Method | `multiply(int i, long m)`                    | `long`             | 指定位置を m 倍し、更新後の値を返します。                                              |
| Method | `affine(int i, long m, long d)`              | `long`             | 現在値 * m + d に更新し、更新後の値を返します。                                        |
| Method | `apply(int i, long x, LongBinaryOperator f)` | `long`             | f(現在値, x) に更新し、更新後の値を返します。                                          |
| Method | `fill(long v)`                               | `LongMutableArray` | 全要素を指定値で更新します。要素数は変えません。                                       |
| Method | `setAll(IntToLongFunction init)`             | `LongMutableArray` | 各論理添字に対して生成した値で全要素を更新します。init は添字の昇順に1回ずつ呼びます。 |
| Method | `swap(int i, int j)`                         | `LongMutableArray` | 指定した2要素を交換し、自身を返します。                                                |
| Method | `reverse()`                                  | `LongMutableArray` | 全要素の順序を反転し、自身を返します。                                                 |
| Method | `reverse(int l, int r)`                      | `LongMutableArray` | 半開区間 [l, r) 内の順序を反転し、自身を返します。                                     |

継承するメソッド：

- [`LongArray`](./ArrayGuide.md#longarray)：`get`、`getFirst`、`getFirstOrDefault`、`getLast`、`getLastOrDefault`、`getOrDefault`、`indexOf`、`lastIndexOf`、`spliterator`
- [`LongCollection`](./ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`iterator`、`longStream`、`size`、`toArray`、`toList`
- `Iterable`：`forEach`

## 利用例

準備中

## 制約・注意事項

- 単一要素の更新・交換に渡す有効な論理添字は `[0, size())` とします。範囲外の動作は実装に依存します。
- `apply` / `setAll` の関数内から対象配列を変更しないでください。値の書き込みは呼び出し元のメソッドが行います。具体クラスが持つ要素追加・削除・回転・一括更新も関数内では呼び出しません。
- `reverse(l, r)` は `Objects.checkFromToIndex` で `0 <= l <= r <= size()` を更新前に検査します。範囲外または区間の逆転は `IndexOutOfBoundsException` を投げ、`l == r` の空区間は許可します。
- 既定の `affine` / `apply` は値を1回読み、計算結果を書き込んで返します。
- 既定の `fill` / `setAll` は各添字へ `set` を呼びます。具体クラスは必要に応じて一括更新をオーバーライドします。
- `CircularArray` の添字は現在の回転状態を反映します。
- `ArrayDeque` の添字は `[0, size())` とします。詳細は [ArrayDequeGuide](./ArrayDequeGuide.md) を参照してください。
- 配列長の変更操作はこのインターフェースには含まれません。

## 性能特性

`n` は要素数とします。`get` / `set` が `O(1)` の実装を前提とし、関数の評価時間は別途加算します。

| 操作                                                | 時間計算量 | 補足                                                                   |
|-----------------------------------------------------|------------|------------------------------------------------------------------------|
| `set`, `add`, `multiply`, `affine`, `apply`, `swap` | `O(1)`     | 現在の実装クラスの場合                                                 |
| `fill`, `setAll`, `reverse()`                       | `O(n)`     | 既定実装は各添字へ `set` を呼びます。                                  |
| `reverse(l, r)`                                     | `O(r - l)` | 両端から異なる位置の要素だけを交換し、奇数長の中央要素には触れません。 |

- **空間計算量**: 各操作の追加領域は `O(1)`

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                                   |
|--------------------|------------|--------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2026-07-15 | `IntArray` / `LongArray` から更新操作を分離するインターフェースとして初回実装                          |
| **バージョン 2.0** | 2026-07-15 | 全要素を更新する既定メソッド `fill` / `setAll` を追加                                                  |
| **バージョン 3.0** | 2026-10-25 | 要素演算・swap・reverse を既定メソッドへ追加。affine / apply の再取得を除去し、Int / Long の処理を統一 |
| **バージョン 3.1** | 2026-10-26 | Int / Long の reverse の停止条件を変更し、奇数長での中央要素の自己交換を除去                           |
| **バージョン 3.2** | 2026-10-27 | reverseの入口で半開区間を検査し、不正な範囲の黙認と交換途中の失敗を防止                                |
| **バージョン 3.3** | 2026-10-27 | IntMutableArray / LongMutableArray: reverse の区間引数名を半開区間の規約に合わせて l / r へ変更        |
| **バージョン 4.0** | 2026-10-28 | IntMutableArray / LongMutableArray: fill・setAll の既定実装が自身を返すように変更                      |
| **バージョン 5.0** | 2026-10-29 | IntMutableArray / LongMutableArray: swap・reverse の既定実装が自身を返すように変更                     |
| **バージョン 5.1** | 2026-12-19 | 更新時の戻り値と演算の引数順を Javadoc に集約                                                          |
| **バージョン 5.2** | 2026-12-19 | 区間の端点の説明を共通の命名規約に集約                                                                 |
