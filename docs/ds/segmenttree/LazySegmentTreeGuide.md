# LazySegmentTree 利用ガイド

> 汎用・int・long の値に対し、作用素を遅延伝播して区間作用・区間集計・二分探索を行うセグメント木の仕様をまとめます。

[← README: SegmentTree](./README.md) · ソース: [LazySegmentTree.java](../../../src/lib/ds/segmenttree/LazySegmentTree.java) · [IntLazySegmentTree.java](../../../src/lib/ds/segmenttree/IntLazySegmentTree.java) · [LongLazySegmentTree.java](../../../src/lib/ds/segmenttree/LongLazySegmentTree.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

結合則を満たす演算 `operator`、単位元 `identity`、作用 `mapping`、作用素の合成 `composition` を指定し、区間作用と区間集計を行います。要素数を n とし、葉の数 size は n 以上の最小の2冪（n <= 1 では1）、log = log2(size) とします。
添字は0始まりとし、`apply(l, r, f)` と `query(l, r)` は半開区間 `[l, r)` を扱います。`l >= r` は空区間とし、`query` は単位元を返し、`apply` は何もしません。

## 特徴

- 長さ 2 * size の配列に値、長さ size の配列に内部ノードの保留中の作用素を保持する非再帰のボトムアップ実装です。
- `mapping(f, x)` は値 x に作用素 f を作用させた値、`composition(f, g)` は g の後に f を作用させる作用素を返します。省略した場合は区間代入（`mapping(f, x) = f`、`composition(f, g) = f`）となります。
- 汎用版と数値版は、作用素が未設定かを boolean 配列で管理します。作用素の単位元は指定しません。
- 構築・`fill`・`setAll` は葉に値を配置した後、共通の `build` で内部ノードを構築し、保留中の作用素を破棄します。
- 単一点の `get`・`set`・`apply(i, f)` は根から葉までの作用素を伝播した後、葉を直接読み書きします。
- 走査・配列化・文字列化は全ノードの作用素を伝播した後、葉を直接読みます。
- 長さ・配列・コレクション（数値版）・コピーから構築できます。

### 型別クラス

| クラス                                                                            | 対象型 | 選ぶ目安                                                   |
|-----------------------------------------------------------------------------------|--------|------------------------------------------------------------|
| [`LazySegmentTree<T>`](../../../src/lib/ds/segmenttree/LazySegmentTree.java)      | `T`    | 区間長を持つノードなど、値と作用素を同じ任意の型で扱う場合 |
| [`IntLazySegmentTree`](../../../src/lib/ds/segmenttree/IntLazySegmentTree.java)   | `int`  | 値と作用素が int に収まる場合                              |
| [`LongLazySegmentTree`](../../../src/lib/ds/segmenttree/LongLazySegmentTree.java) | `long` | 値と作用素が long に収まる場合                             |

## 依存関係

- Java標準ライブラリ: `java.util.*`、`java.util.function.*`
- 数値版: [IntCollection](../../../src/lib/ds/IntCollection.java) / [LongCollection](../../../src/lib/ds/LongCollection.java)

## API

### `LazySegmentTree<T>`

[ソース](../../../src/lib/ds/segmenttree/LazySegmentTree.java)

公開フィールドは `final int size` と `final T identity` です。

| 種別        | シグネチャ                                                                                                                                       | 戻り値               | 説明                                                               |
|-------------|--------------------------------------------------------------------------------------------------------------------------------------------------|----------------------|--------------------------------------------------------------------|
| Constructor | `LazySegmentTree(int n, BinaryOperator<T> operator, T identity)`                                                                                 | —                    | 全要素を単位元で初期化し、作用を区間代入とします。                 |
| Constructor | `LazySegmentTree(int n, BinaryOperator<T> operator, T identity, BiFunction<T, T, T> mapping, BinaryOperator<T> composition)`                     | —                    | 全要素を単位元で初期化し、作用と合成を指定します。                 |
| Constructor | `LazySegmentTree(T[] a, BinaryOperator<T> operator, T identity)`                                                                                 | —                    | 配列の要素を添字順に配置し、作用を区間代入とします。               |
| Constructor | `LazySegmentTree(T[] a, BinaryOperator<T> operator, T identity, BiFunction<T, T, T> mapping, BinaryOperator<T> composition)`                     | —                    | 配列の要素を添字順に配置し、作用と合成を指定します。               |
| Constructor | `LazySegmentTree(Collection<? extends T> a, BinaryOperator<T> operator, T identity)`                                                             | —                    | コレクションの iterator 順に要素を配置し、作用を区間代入とします。 |
| Constructor | `LazySegmentTree(Collection<? extends T> a, BinaryOperator<T> operator, T identity, BiFunction<T, T, T> mapping, BinaryOperator<T> composition)` | —                    | コレクションの iterator 順に要素を配置し、指定した作用を使います。 |
| Constructor | `LazySegmentTree(LazySegmentTree<T> other)`                                                                                                      | —                    | 内部配列を複製し、関数・単位元・要素オブジェクトを共有します。     |
| Method      | `size()`                                                                                                                                         | `int`                | 要素数 n を返します。                                              |
| Method      | `isEmpty()`                                                                                                                                      | `boolean`            | 要素数が0かを返します。                                            |
| Method      | `get(int i)`                                                                                                                                     | `T`                  | 位置 i の値を返します。                                            |
| Method      | `set(int i, T v)`                                                                                                                                | `T`                  | 位置 i を v へ更新し、作用を反映した更新前の値を返します。         |
| Method      | `apply(int i, T f)`                                                                                                                              | `T`                  | 位置 i を `mapping(f, 現在値)` へ更新し、更新後の値を返します。    |
| Method      | `apply(int l, int r, T f)`                                                                                                                       | `void`               | 半開区間 `[l, r)` の各要素に f を作用させます。                    |
| Method      | `fill(T v)`                                                                                                                                      | `LazySegmentTree<T>` | 全要素を v にして再構築します。                                    |
| Method      | `setAll(IntFunction<T> init)`                                                                                                                    | `LazySegmentTree<T>` | 添字順に初期値関数を評価して再構築します。                         |
| Method      | `query(int l, int r)`                                                                                                                            | `T`                  | 半開区間 `[l, r)` の集計結果を返します。                           |
| Method      | `queryAll()`                                                                                                                                     | `T`                  | 全要素の集計結果を返します。                                       |
| Method      | `maxRight(int l, Predicate<T> tester)`                                                                                                           | `int`                | `tester(query(l, r))` が真となる最大の r を返します。              |
| Method      | `minLeft(int r, Predicate<T> tester)`                                                                                                            | `int`                | `tester(query(l, r))` が真となる最小の l を返します。              |
| Method      | `iterator()`                                                                                                                                     | `Iterator<T>`        | 全作用素を伝播した後、添字順に要素を走査します。                   |
| Method      | `toString()`                                                                                                                                     | `String`             | 要素を空白区切りで連結します。空の場合は空文字列を返します。       |

継承するメソッド：

- `Iterable`：`forEach`、`spliterator`

### `IntLazySegmentTree`

[ソース](../../../src/lib/ds/segmenttree/IntLazySegmentTree.java)

公開フィールドは `final int size` と `final int identity` です。

`IntCollection` を実装します。

| 種別        | シグネチャ                                                                                                                                | 戻り値                    | 説明                                                            |
|-------------|-------------------------------------------------------------------------------------------------------------------------------------------|---------------------------|-----------------------------------------------------------------|
| Constructor | `IntLazySegmentTree(int n, IntBinaryOperator operator, int identity)`                                                                     | —                         | 全要素を単位元で初期化し、作用を区間代入とします。              |
| Constructor | `IntLazySegmentTree(int n, IntBinaryOperator operator, int identity, IntBinaryOperator mapping, IntBinaryOperator composition)`           | —                         | 全要素を単位元で初期化し、作用と合成を指定します。              |
| Constructor | `IntLazySegmentTree(int[] a, IntBinaryOperator operator, int identity)`                                                                   | —                         | 配列の要素を添字順に配置し、作用を区間代入とします。            |
| Constructor | `IntLazySegmentTree(int[] a, IntBinaryOperator operator, int identity, IntBinaryOperator mapping, IntBinaryOperator composition)`         | —                         | 配列の要素を添字順に配置し、作用と合成を指定します。            |
| Constructor | `IntLazySegmentTree(IntCollection a, IntBinaryOperator operator, int identity)`                                                           | —                         | コレクションの走査順に要素を配置し、作用を区間代入とします。    |
| Constructor | `IntLazySegmentTree(IntCollection a, IntBinaryOperator operator, int identity, IntBinaryOperator mapping, IntBinaryOperator composition)` | —                         | コレクションの走査順に要素を配置し、作用と合成を指定します。    |
| Constructor | `IntLazySegmentTree(IntLazySegmentTree other)`                                                                                            | —                         | 内部配列を複製し、関数・単位元を共有します。                    |
| Method      | `size()`                                                                                                                                  | `int`                     | 要素数 n を返します。                                           |
| Method      | `get(int i)`                                                                                                                              | `int`                     | 位置 i の値を返します。                                         |
| Method      | `set(int i, int v)`                                                                                                                       | `int`                     | 位置 i を v へ更新し、作用を反映した更新前の値を返します。      |
| Method      | `apply(int i, int f)`                                                                                                                     | `int`                     | 位置 i を `mapping(f, 現在値)` へ更新し、更新後の値を返します。 |
| Method      | `apply(int l, int r, int f)`                                                                                                              | `void`                    | 半開区間 `[l, r)` の各要素に f を作用させます。                 |
| Method      | `fill(int v)`                                                                                                                             | `IntLazySegmentTree`      | 全要素を v にして再構築します。                                 |
| Method      | `setAll(IntUnaryOperator init)`                                                                                                           | `IntLazySegmentTree`      | 添字順に初期値関数を評価して再構築します。                      |
| Method      | `query(int l, int r)`                                                                                                                     | `int`                     | 半開区間 `[l, r)` の集計結果を返します。                        |
| Method      | `queryAll()`                                                                                                                              | `int`                     | 全要素の集計結果を返します。                                    |
| Method      | `maxRight(int l, IntPredicate tester)`                                                                                                    | `int`                     | `tester(query(l, r))` が真となる最大の r を返します。           |
| Method      | `minLeft(int r, IntPredicate tester)`                                                                                                     | `int`                     | `tester(query(l, r))` が真となる最小の l を返します。           |
| Method      | `toArray()`                                                                                                                               | `int[]`                   | 全作用素を伝播した後、葉の区間を複製した配列を返します。        |
| Method      | `iterator()`                                                                                                                              | `PrimitiveIterator.OfInt` | 全作用素を伝播した後、添字順に要素を走査します。                |
| Method      | `toString()`                                                                                                                              | `String`                  | 要素を空白区切りで連結します。空の場合は空文字列を返します。    |

継承するメソッド：

- [`IntCollection`](../arrays/ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`spliterator`、`toList`
- `Iterable`：`forEach`

### `LongLazySegmentTree`

[ソース](../../../src/lib/ds/segmenttree/LongLazySegmentTree.java)

公開フィールドは `final int size` と `final long identity` です。

`LongCollection` を実装します。値・単位元・作用素が long になる以外は `IntLazySegmentTree` と同じです。

| 種別        | シグネチャ                                                                                                                                      | 戻り値                     | 説明                                                            |
|-------------|-------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------|-----------------------------------------------------------------|
| Constructor | `LongLazySegmentTree(int n, LongBinaryOperator operator, long identity)`                                                                        | —                          | 全要素を単位元で初期化し、作用を区間代入とします。              |
| Constructor | `LongLazySegmentTree(int n, LongBinaryOperator operator, long identity, LongBinaryOperator mapping, LongBinaryOperator composition)`            | —                          | 全要素を単位元で初期化し、作用と合成を指定します。              |
| Constructor | `LongLazySegmentTree(long[] a, LongBinaryOperator operator, long identity)`                                                                     | —                          | 配列の要素を添字順に配置し、作用を区間代入とします。            |
| Constructor | `LongLazySegmentTree(long[] a, LongBinaryOperator operator, long identity, LongBinaryOperator mapping, LongBinaryOperator composition)`         | —                          | 配列の要素を添字順に配置し、作用と合成を指定します。            |
| Constructor | `LongLazySegmentTree(LongCollection a, LongBinaryOperator operator, long identity)`                                                             | —                          | コレクションの走査順に要素を配置し、作用を区間代入とします。    |
| Constructor | `LongLazySegmentTree(LongCollection a, LongBinaryOperator operator, long identity, LongBinaryOperator mapping, LongBinaryOperator composition)` | —                          | コレクションの走査順に要素を配置し、作用と合成を指定します。    |
| Constructor | `LongLazySegmentTree(LongLazySegmentTree other)`                                                                                                | —                          | 内部配列を複製し、関数・単位元を共有します。                    |
| Method      | `size()`                                                                                                                                        | `int`                      | 要素数 n を返します。                                           |
| Method      | `get(int i)`                                                                                                                                    | `long`                     | 位置 i の値を返します。                                         |
| Method      | `set(int i, long v)`                                                                                                                            | `long`                     | 位置 i を v へ更新し、作用を反映した更新前の値を返します。      |
| Method      | `apply(int i, long f)`                                                                                                                          | `long`                     | 位置 i を `mapping(f, 現在値)` へ更新し、更新後の値を返します。 |
| Method      | `apply(int l, int r, long f)`                                                                                                                   | `void`                     | 半開区間 `[l, r)` の各要素に f を作用させます。                 |
| Method      | `fill(long v)`                                                                                                                                  | `LongLazySegmentTree`      | 全要素を v にして再構築します。                                 |
| Method      | `setAll(IntToLongFunction init)`                                                                                                                | `LongLazySegmentTree`      | 添字順に初期値関数を評価して再構築します。                      |
| Method      | `query(int l, int r)`                                                                                                                           | `long`                     | 半開区間 `[l, r)` の集計結果を返します。                        |
| Method      | `queryAll()`                                                                                                                                    | `long`                     | 全要素の集計結果を返します。                                    |
| Method      | `maxRight(int l, LongPredicate tester)`                                                                                                         | `int`                      | `tester(query(l, r))` が真となる最大の r を返します。           |
| Method      | `minLeft(int r, LongPredicate tester)`                                                                                                          | `int`                      | `tester(query(l, r))` が真となる最小の l を返します。           |
| Method      | `toArray()`                                                                                                                                     | `long[]`                   | 全作用素を伝播した後、葉の区間を複製した配列を返します。        |
| Method      | `iterator()`                                                                                                                                    | `PrimitiveIterator.OfLong` | 全作用素を伝播した後、添字順に要素を走査します。                |
| Method      | `toString()`                                                                                                                                    | `String`                   | 要素を空白区切りで連結します。空の場合は空文字列を返します。    |

継承するメソッド：

- [`LongCollection`](../arrays/ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`longStream`、`spliterator`、`toList`
- `Iterable`：`forEach`

## 利用例

[LazySegmentTreeExample.java](../../../test/example/ds/segmenttree/LazySegmentTreeExample.java) · [IntLazySegmentTreeExample.java](../../../test/example/ds/segmenttree/IntLazySegmentTreeExample.java) · [LongLazySegmentTreeExample.java](../../../test/example/ds/segmenttree/LongLazySegmentTreeExample.java)

## 制約・注意事項

- 添字は `[0, n)`、区間は `0 <= l`、`r <= n` とします。葉は配列の `[size, size + n)` に置くため、範囲外の添字は配列アクセスでは検出できません。そのため単一点の操作・区間の `apply`・`query`・`maxRight`・`minLeft` は状態を変更する前に検査し、範囲外では `IndexOutOfBoundsException` を投げます。区間の `apply`・`query` は `l >= r` を空区間として扱い、範囲を検査しません。
- `operator` は結合則を満たし、`identity` はその単位元とします。`mapping` は `operator` に対して分配的（`mapping(f, operator(x, y)) = operator(mapping(f, x), mapping(f, y))`）であり、`mapping(composition(f, g), x) = mapping(f, mapping(g, x))` を満たすこと。
- 作用素は区間長を受け取りません。区間和への一様加算など区間長に依存する作用は、`LazySegmentTree<T>` のノードに区間長を持たせて表します。
- `LazySegmentTree<T>` の `identity` が null の場合、`operator` は null を受け付けること。配列とコピーからの構築は内部配列を共有せず、要素オブジェクトは共有します。
- `maxRight(l, tester)` は `0 <= l <= n`、`minLeft(r, tester)` は `0 <= r <= n` とします。`tester(identity)` は真とし、区間を広げると真から偽へ一度だけ変わる条件とします。
- `get`・`query`・二分探索・走査は保留中の作用素を伝播するため、内部状態を変更します。結果の値は変わりません。
- 初期値関数・演算・判定関数の中で同じインスタンスを変更しません。iterator の終端後の取得は `NoSuchElementException` を投げます。

## 性能特性

関数の評価時間は別途加算します。

| 操作                        | 時間計算量 | 補足                                                |
|-----------------------------|------------|-----------------------------------------------------|
| 構築・`fill`・`setAll`      | O(n)       | 内部ノードを葉から一度だけ集計します。              |
| コピー                      | O(n)       | 値・作用素・フラグの配列を複製します。              |
| `queryAll`                  | O(1)       | 根を直接読みます。                                  |
| `get`・`set`・`apply(i, f)` | O(log n)   | 根から葉まで伝播し、`set`・`apply` は再集計します。 |
| `apply(l, r, f)`・`query`   | O(log n)   | 境界のノードだけを伝播・再集計します。              |
| `maxRight`・`minLeft`       | O(log n)   | 始点の経路を伝播した後、上昇と下降を行います。      |
| `toArray`・走査・文字列化   | O(n)       | 全ノードを一度だけ伝播し、葉を直接読みます。        |

- **空間計算量**: O(n)。値の配列長は 2 * size、作用素とフラグの配列長は size であり、size < 2n です。

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
|--------------------|------------|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2026-04-30 | 3クラス: 初期実装（`apply(l, r, f)` による区間作用と `query`）                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| **バージョン 1.1** | 2026-10-07 | LongLazySegmentTree: `setAll` の初期化関数を `IntToLongFunction` に変更                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| **バージョン 2.0** | 2026-10-27 | 3クラス: 単一点の `set` に更新前の値を返す機能を追加                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| **バージョン 3.0** | 2026-10-28 | 3クラス: `fill`・`setAll` が自身を返すように変更。`minLeft` が処理済みノードではなく次のノードで終了判定していた誤りを修正。コピーからのコンストラクタを追加し、構築を `build` へ集約。`apply(i, f)` を経路の伝播と葉の直接更新へ変更し、更新後の値を返す仕様に変更。走査・文字列化を全ノードの伝播後に葉を読む O(n) の処理へ変更し、空の `toString` を空文字列に変更。作用素の配列長を size へ縮小。配列アクセスで検出できない範囲外の添字・区間の検査を追加。LazySegmentTree: `isEmpty` を追加。IntLazySegmentTree / LongLazySegmentTree: IntCollection / LongCollection を実装し、コレクションからのコンストラクタと `toArray` を追加 |
| **バージョン 3.1** | 2026-10-29 | 3クラス: 省略時の mapping・composition を定数 DEFAULT_MAPPING・DEFAULT_COMPOSITION へ統一し、引数名を `(f, x)`・`(f, g)` に揃えました。`set` の更新前の値を保持するローカル変数名を old へ統一                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| **バージョン 4.0** | 2026-10-29 | 3クラス: 要素数 `size` と単位元 `identity` を公開フィールドにし、内部の2のべき乗の葉数を `leafSize` へ改名。LazySegmentTree: Collection からのコンストラクタを追加                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| **バージョン 4.1** | 2026-12-19 | 作用の合成順と二分探索の条件を Javadoc に集約                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| **バージョン 4.2** | 2026-12-19 | 区間の端点の説明を共通の命名規約に集約                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
