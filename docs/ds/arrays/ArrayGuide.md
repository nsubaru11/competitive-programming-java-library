# IntArray / LongArray 利用ガイド

> [`IntArray`](../../../src/lib/ds/arrays/IntArray.java) と [`LongArray`](../../../src/lib/ds/arrays/LongArray.java) は、添字アクセス可能なプリミティブ配列の読み取り用インターフェースです。

[← README: Primitive Array Utilities](./README.md) · ソース: [IntArray.java](../../../src/lib/ds/arrays/IntArray.java) · [LongArray.java](../../../src/lib/ds/arrays/LongArray.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

アルゴリズム側が具体的な格納形式に依存せず、複数の配列実装を同じ API で扱うために使用します。

## 特徴

- `int` / `long` をプリミティブのまま取得できます。
- `getFirst` / `getLast` による先頭・末尾取得と、範囲外・空の場合に指定値を返す取得に対応します。
- `indexOf` / `lastIndexOf` で指定値の論理添字を線形探索します。
- `PrimitiveIterator` とプリミティブ Stream に対応します。
- `ORDERED`, `SIZED`, `SUBSIZED` の特性を持つ `Spliterator` を提供します。
- `PrefixSum`, `CircularArray`, `ArrayDeque`, `CompressedArray` の共通引数として利用できます。
- 読み取り専用 API のため、アルゴリズムが不要な更新操作へ依存しません。

### 型別クラス

| クラス                                                      | 対象型 | 選ぶ目安                                 |
|-------------------------------------------------------------|--------|------------------------------------------|
| [`IntArray`](../../../src/lib/ds/arrays/IntArray.java)      | `int`  | int値の配列を読み取り専用で受け取る場合  |
| [`LongArray`](../../../src/lib/ds/arrays/LongArray.java)    | `long` | long値の配列を読み取り専用で受け取る場合 |
| [`IntCollection`](../../../src/lib/ds/IntCollection.java)   | `int`  | 添字を持たない int 値の走査・配列化      |
| [`LongCollection`](../../../src/lib/ds/LongCollection.java) | `long` | 添字を持たない long 値の走査・配列化     |

## 依存関係

- `java.util.NoSuchElementException`
- `java.util.PrimitiveIterator`
- `java.util.Spliterator`
- `java.util.Spliterators`
- [`lib.ds.IntCollection`](../../../src/lib/ds/IntCollection.java)
- [`lib.ds.LongCollection`](../../../src/lib/ds/LongCollection.java)

## API

### `IntArray`

| 種別   | シグネチャ                              | 戻り値              | 説明                                                                             |
|--------|-----------------------------------------|---------------------|----------------------------------------------------------------------------------|
| Method | `get(int i)`                            | `int`               | 指定位置の値を返します。範囲外の添字に対する動作は実装に依存します。             |
| Method | `getOrDefault(int i, int defaultValue)` | `int`               | 指定した論理位置の値を返します。範囲外の場合は defaultValue を返します。         |
| Method | `getFirst()`                            | `int`               | 現在の論理順の先頭の値を返します。空の場合は NoSuchElementException を投げます。 |
| Method | `getFirstOrDefault(int defaultValue)`   | `int`               | 先頭の値を返します。空の場合は defaultValue を返します。                         |
| Method | `getLast()`                             | `int`               | 現在の論理順の末尾の値を返します。空の場合は NoSuchElementException を投げます。 |
| Method | `getLastOrDefault(int defaultValue)`    | `int`               | 現在の論理順の末尾の値を返します。空の場合は defaultValue をそのまま返します。   |
| Method | `indexOf(int v)`                        | `int`               | 指定値の最初の論理添字を返します。存在しなければ -1。                            |
| Method | `lastIndexOf(int v)`                    | `int`               | 指定値の最後の論理添字を返します。存在しなければ -1。                            |
| Method | `spliterator()`                         | `Spliterator.OfInt` | 論理添字の昇順に走査する ORDERED・SIZED・SUBSIZED の spliterator を返します。    |

継承するメソッド：

- [`IntCollection`](#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`iterator`、`size`、`toArray`、`toList`
- `Iterable`：`forEach`

### `LongArray`

| 種別   | シグネチャ                               | 戻り値               | 説明                                                                             |
|--------|------------------------------------------|----------------------|----------------------------------------------------------------------------------|
| Method | `get(int i)`                             | `long`               | 指定位置の値を返します。範囲外の添字に対する動作は実装に依存します。             |
| Method | `getOrDefault(int i, long defaultValue)` | `long`               | 指定した論理位置の値を返します。範囲外の場合は defaultValue を返します。         |
| Method | `getFirst()`                             | `long`               | 現在の論理順の先頭の値を返します。空の場合は NoSuchElementException を投げます。 |
| Method | `getFirstOrDefault(long defaultValue)`   | `long`               | 先頭の値を返します。空の場合は defaultValue を返します。                         |
| Method | `getLast()`                              | `long`               | 現在の論理順の末尾の値を返します。空の場合は NoSuchElementException を投げます。 |
| Method | `getLastOrDefault(long defaultValue)`    | `long`               | 現在の論理順の末尾の値を返します。空の場合は defaultValue をそのまま返します。   |
| Method | `indexOf(long v)`                        | `int`                | 指定値の最初の論理添字を返します。存在しなければ -1。                            |
| Method | `lastIndexOf(long v)`                    | `int`                | 指定値の最後の論理添字を返します。存在しなければ -1。                            |
| Method | `spliterator()`                          | `Spliterator.OfLong` | 論理添字の昇順に走査する ORDERED・SIZED・SUBSIZED の spliterator を返します。    |

継承するメソッド：

- [`LongCollection`](#longcollection)：`contains`、`forEachLong`、`isEmpty`、`iterator`、`longStream`、`size`、`toArray`、`toList`
- `Iterable`：`forEach`

### 継承元のコレクション API

`IntCollection` / `LongCollection` 自体は添字を持たず、走査順は実装に依存します。配列インターフェースでは論理添字の昇順とします。

### `IntCollection`

| 種別   | シグネチャ                       | 戻り値                    | 説明                                                                           |
|--------|----------------------------------|---------------------------|--------------------------------------------------------------------------------|
| Method | `size()`                         | `int`                     | 要素数を返します。                                                             |
| Method | `iterator()`                     | `PrimitiveIterator.OfInt` | プリミティブ値を走査する iterator を返します。走査順は実装に依存します。       |
| Method | `isEmpty()`                      | `boolean`                 | 要素数が0かを返します。                                                        |
| Method | `contains(int v)`                | `boolean`                 | 指定値を含むかを線形探索で判定します。                                         |
| Method | `forEachInt(IntConsumer action)` | `void`                    | iterator の走査順で各要素に action を適用します。                              |
| Method | `spliterator()`                  | `Spliterator.OfInt`       | SIZED・SUBSIZED の spliterator を返します。既定実装は ORDERED を指定しません。 |
| Method | `intStream()`                    | `IntStream`               | 逐次実行のプリミティブ Stream を返します。                                     |
| Method | `toList()`                       | `List<Integer>`           | iterator の走査順にボックス化した、変更不可の List を返します。                |
| Method | `toArray()`                      | `int[]`                   | iterator の走査順で独立したプリミティブ配列へコピーします。                    |

継承するメソッド：

- `Iterable`：`forEach`

### `LongCollection`

| 種別   | シグネチャ                         | 戻り値                     | 説明                                                                           |
|--------|------------------------------------|----------------------------|--------------------------------------------------------------------------------|
| Method | `size()`                           | `int`                      | 要素数を返します。                                                             |
| Method | `iterator()`                       | `PrimitiveIterator.OfLong` | プリミティブ値を走査する iterator を返します。走査順は実装に依存します。       |
| Method | `isEmpty()`                        | `boolean`                  | 要素数が0かを返します。                                                        |
| Method | `contains(long v)`                 | `boolean`                  | 指定値を含むかを線形探索で判定します。                                         |
| Method | `forEachLong(LongConsumer action)` | `void`                     | iterator の走査順で各要素に action を適用します。                              |
| Method | `spliterator()`                    | `Spliterator.OfLong`       | SIZED・SUBSIZED の spliterator を返します。既定実装は ORDERED を指定しません。 |
| Method | `longStream()`                     | `LongStream`               | 逐次実行のプリミティブ Stream を返します。                                     |
| Method | `toList()`                         | `List<Long>`               | iterator の走査順にボックス化した、変更不可の List を返します。                |
| Method | `toArray()`                        | `long[]`                   | iterator の走査順で独立したプリミティブ配列へコピーします。                    |

継承するメソッド：

- `Iterable`：`forEach`

`Iterable` から継承する `forEach` はボックス化を伴います。

## 利用例

準備中

## 制約・注意事項

- `get(i)` は `0 <= i < size()` の有効な論理添字で呼び出します。範囲外の動作は実装に依存します。
- `getOrDefault` は範囲外で指定値を返します。既定実装は範囲内の場合のみ `get` を呼びます。
- `getFirst()` は空かを確認してから `get(0)` を呼びます。`getFirstOrDefault(defaultValue)` は `getOrDefault(0, defaultValue)` を呼びます。
- `getLast()` は空かを確認してから `get(size() - 1)` を呼びます。`getLastOrDefault(defaultValue)` は `getOrDefault(size() - 1, defaultValue)` を呼びます。どちらも要素を削除しません。
- iterator / spliterator / Stream と、それらを使う一括処理の実行中は、要素数や走査順を変更しないでください。このインターフェースはスナップショットや変更検出を保証しません。具体的な変更操作は各クラスのGuideを参照します。
- 読み取り用インターフェースであり、格納形式や実装の不変性を規定しません。
- 更新が必要な共通引数には `IntMutableArray` / `LongMutableArray` を使用します。更新関数の注意事項は [MutableArrayGuide](./MutableArrayGuide.md#制約注意事項) を参照してください。
- `toList()` はボックス化を伴うため、性能重視のループでは `iterator()` またはプリミティブ Stream を使用します。

## 性能特性

`n` は要素数とします。既定メソッドは `size()` と iterator の1要素取得が `O(1)` の実装を前提とします。

| 操作                                                                                                                           | 時間計算量 | 補足            |
|--------------------------------------------------------------------------------------------------------------------------------|------------|-----------------|
| `size`, `isEmpty`, 現在の配列実装の `get` / `getOrDefault` / `getFirst` / `getFirstOrDefault` / `getLast` / `getLastOrDefault` | `O(1)`     | 追加領域 `O(1)` |
| `spliterator`, `intStream`, `longStream` の生成                                                                                | `O(1)`     | 追加領域 `O(1)` |
| `contains`, `indexOf`, `lastIndexOf`, `forEachInt`, `forEachLong`, 全要素の走査                                                | `O(n)`     | 追加領域 `O(1)` |
| `toArray`, `toList`                                                                                                            | `O(n)`     | 追加領域 `O(n)` |

関数の評価時間は別途加算します。Stream は終端操作時に走査します。インターフェース自体は各実装の計算量を制約しません。

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                                    |
|--------------------|------------|---------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2026-07-12 | 配列データ構造の共通インターフェースとして初回実装                                                      |
| **バージョン 2.0** | 2026-07-15 | `IntCollection` / `LongCollection` を継承する読み取り専用 API へ分離し、順序付き `spliterator()` を追加 |
| **バージョン 3.0** | 2026-10-23 | IntArray / LongArray に既定の getOrDefault を追加                                                       |
| **バージョン 4.0** | 2026-10-24 | IntArray / LongArray に既定の getLast / getLastOrDefault を追加                                         |
| **バージョン 5.0** | 2026-10-25 | getFirst / getFirstOrDefault と indexOf / lastIndexOf を両インターフェースへ追加                        |
| **バージョン 5.1** | 2026-12-19 | 範囲外や空のときの動作を Javadoc に集約                                                                 |
