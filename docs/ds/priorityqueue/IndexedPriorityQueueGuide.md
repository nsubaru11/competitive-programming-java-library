# IndexedPriorityQueue 利用ガイド

> 固定範囲の添字にコストを対応付け、コストの更新・改善・削除と削除後の最終コストの取得を行う `IndexedPriorityQueue<T>`・`IntIndexedPriorityQueue`・`LongIndexedPriorityQueue` の仕様をまとめます。

[← README: Priority Queue](./README.md) · ソース: [IndexedPriorityQueue.java](../../../src/lib/ds/priorityqueue/IndexedPriorityQueue.java) · [IntIndexedPriorityQueue.java](../../../src/lib/ds/priorityqueue/IntIndexedPriorityQueue.java) · [LongIndexedPriorityQueue.java](../../../src/lib/ds/priorityqueue/LongIndexedPriorityQueue.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

添字 `0 <= i < n` ごとに高々1個のコストを持つ4分ヒープです。n は構築時に固定します。
添字からヒープ上の位置を引く配列を持ち、任意の添字のコスト更新と削除を O(log n) で行います。Dijkstra 法や Prim 法のように、頂点ごとの暫定コストを改善しながら最小のものを確定させる用途を想定します。
active な添字の数を s、未整列領域の添字の数を k とします。

## 特徴

- 各添字は「未追加」「active（キュー内）」「削除済み（`poll` 系・`remove` で取り出し済み）」の3状態を持ちます。
- `add` は active でない添字を登録し、`set` は無条件に更新・登録し、`relax` はより優先されるコストだけを反映します。`relax` は削除済みの添字を再登録しません。
- `get` 系は active な添字のコスト、`getCost` 系は削除済みを含めて最後に持ったコストを返します。Dijkstra 法の確定距離を `getCostOrDefault` で取得できます。
- コストと添字の両方について `peek`・`peekSecond`・`poll` と `OrDefault` 系を提供します。
- コストが同順位の添字は添字の小さい方を先に取り出すため、取り出し順は追加や更新の順序によらず一意に決まります。
- `clear` は世代番号 stamp を1減らすだけで全添字を未追加に戻し、O(1) で動作します。
- 登録・配列からの構築・`setAll` はヒープ化を遅延します。ヒープ領域内の `set`・`relax` は即座に `siftUp`・`siftDown` し、未整列領域内では値の更新だけを行います。未整列領域の添字の `remove` は末尾の添字と入れ替えて O(1) で外します。
- 比較順は昇順（汎用版は自然順序）・降順（汎用版は逆順）・Comparator から選びます。コストと添字の両方を見る比較関数（`IntIntComparator`・`LongIntComparator`・`ObjIntComparator`）も選べ、0 を返したときは添字の小さい方を先に取り出します。
- `Int`・`Long` 版は `increment`・`decrement`・`addCost` でコストを加算できます。出現回数の管理のように、取得と更新を続けて行う場面で1回の呼び出しで済みます。
- `replaceTop` は最優先の添字のコストだけを置き換えます。`fill` は全添字を同じコストで登録します。`Int`・`Long` 版の `getCosts` は全添字のコストを添字順の配列で、`forEachEntry` は active な添字とコストの組を返します。
- 内部表現は型ごとに異なります。`Int` 版はコストと添字を1つの `long` にまとめ、`Long` 版はコストと添字を交互に並べた `long` 配列に持つため、比較のたびに別の配列を引きません。汎用版は添字の配列だけを持ちます。
- index 数・配列・コピーから構築できます。関数による初期化は構築後に `setAll` を呼びます。

### 型別クラス

| クラス                                                                                        | 対象型 | 選ぶ目安                                       |
|-----------------------------------------------------------------------------------------------|--------|------------------------------------------------|
| [`IndexedPriorityQueue<T>`](../../../src/lib/ds/priorityqueue/IndexedPriorityQueue.java)      | `T`    | Comparable なコスト、Comparator で並べるコスト |
| [`IntIndexedPriorityQueue`](../../../src/lib/ds/priorityqueue/IntIndexedPriorityQueue.java)   | `int`  | int のコストをボクシングせずに扱う場合         |
| [`LongIndexedPriorityQueue`](../../../src/lib/ds/priorityqueue/LongIndexedPriorityQueue.java) | `long` | 距離など long のコストを扱う場合               |

## 依存関係

- Java標準ライブラリ: `java.util.*`、`java.util.function.*`
- 汎用版: [ObjIntComparator](../../../src/lib/util/function/ObjIntComparator.java)
- int 版: [IntCollection](../../../src/lib/ds/IntCollection.java)、[IntComparator](../../../src/lib/util/function/IntComparator.java)、[IntIntComparator](../../../src/lib/util/function/IntIntComparator.java)、[IntBinaryConsumer](../../../src/lib/util/function/IntBinaryConsumer.java)
- long 版: [LongCollection](../../../src/lib/ds/LongCollection.java)、[LongComparator](../../../src/lib/util/function/LongComparator.java)、[LongIntComparator](../../../src/lib/util/function/LongIntComparator.java)、[IntLongConsumer](../../../src/lib/util/function/IntLongConsumer.java)
- 利用側: [Dijkstra](../../../src/lib/graph/Dijkstra.java)・[Prim](../../../src/lib/graph/Prim.java) が `LongIndexedPriorityQueue` を使います。

## API

### `IndexedPriorityQueue<T>`

[ソース](../../../src/lib/ds/priorityqueue/IndexedPriorityQueue.java)

`Iterable<T>` を実装します。

公開フィールドは `final int indexCount` であり、`indexCount()` と同じ値を持ちます。

| 種別        | シグネチャ                                                                                    | 戻り値                    | 説明                                                                                                 |
|-------------|-----------------------------------------------------------------------------------------------|---------------------------|------------------------------------------------------------------------------------------------------|
| Constructor | `IndexedPriorityQueue(int n)`                                                                 | —                         | 添字数 n、自然順序で構築します。全添字は未追加。                                                     |
| Constructor | `IndexedPriorityQueue(int n, boolean isDescendingOrder)`                                      | —                         | 添字数 n、自然順序または逆順で構築します。                                                           |
| Constructor | `IndexedPriorityQueue(int n, Comparator<? super T> comparator)`                               | —                         | 添字数 n、Comparator の順で構築します。                                                              |
| Constructor | `IndexedPriorityQueue(int n, ObjIntComparator<? super T> comparator)`                         | —                         | 添字数 n、コストと添字を受け取る比較関数の順で構築します。                                           |
| Constructor | `IndexedPriorityQueue(T[] costs)`                                                             | —                         | n = costs.length とし、costs[i] を添字 i のコストとして全添字を自然順序で登録します。                |
| Constructor | `IndexedPriorityQueue(T[] costs, boolean isDescendingOrder)`                                  | —                         | 全添字を自然順序または逆順で登録します。                                                             |
| Constructor | `IndexedPriorityQueue(T[] costs, Comparator<? super T> comparator)`                           | —                         | 全添字を Comparator の順で登録します。                                                               |
| Constructor | `IndexedPriorityQueue(T[] costs, ObjIntComparator<? super T> comparator)`                     | —                         | 全添字を、コストと添字を受け取る比較関数の順で登録します。                                           |
| Constructor | `IndexedPriorityQueue(Collection<? extends T> costs)`                                         | —                         | n = costs.size() とし、iterator の j 番目の値を添字 j のコストとして全添字を自然順序で登録します。   |
| Constructor | `IndexedPriorityQueue(Collection<? extends T> costs, boolean isDescendingOrder)`              | —                         | 全添字を自然順序または逆順で登録します。                                                             |
| Constructor | `IndexedPriorityQueue(Collection<? extends T> costs, Comparator<? super T> comparator)`       | —                         | 全添字を Comparator の順で登録します。                                                               |
| Constructor | `IndexedPriorityQueue(Collection<? extends T> costs, ObjIntComparator<? super T> comparator)` | —                         | 全添字を、コストと添字を受け取る比較関数の順で登録します。                                           |
| Constructor | `IndexedPriorityQueue(IndexedPriorityQueue<T> other)`                                         | —                         | 比較順・状態・コストを引き継ぐ独立したコピー。コスト自体は共有します。                               |
| Method      | `size()`                                                                                      | `int`                     | active な添字の数を返します。                                                                        |
| Method      | `indexCount()`                                                                                | `int`                     | 使用できる添字の数 n を返します。                                                                    |
| Method      | `isEmpty()`                                                                                   | `boolean`                 | active な添字がないかを返します。                                                                    |
| Method      | `containsIndex(int i)`                                                                        | `boolean`                 | 添字が active かを返します。                                                                         |
| Method      | `hasCost(int i)`                                                                              | `boolean`                 | 添字が active または削除済みかを返します。                                                           |
| Method      | `get(int i)`                                                                                  | `T`                       | active な添字のコストを返します。                                                                    |
| Method      | `getOrDefault(int i, T defaultValue)`                                                         | `T`                       | active でなければ defaultValue を返します。                                                          |
| Method      | `getCost(int i)`                                                                              | `T`                       | active または削除済みの添字が最後に持ったコストを返します。                                          |
| Method      | `getCostOrDefault(int i, T defaultValue)`                                                     | `T`                       | 未追加なら defaultValue を返します。                                                                 |
| Method      | `peek()`                                                                                      | `T`                       | 最優先のコストを返します。                                                                           |
| Method      | `peekOrDefault(T defaultValue)`                                                               | `T`                       | 空なら defaultValue、そうでなければ最優先のコストを返します。                                        |
| Method      | `peekIndex()`                                                                                 | `int`                     | 最優先の添字を返します。                                                                             |
| Method      | `peekIndexOrDefault(int defaultIndex)`                                                        | `int`                     | 空なら defaultIndex、そうでなければ最優先の添字を返します。                                          |
| Method      | `peekSecond()`                                                                                | `T`                       | 2番目に優先されるコストを返します。要素数は2以上とします。                                           |
| Method      | `peekSecondOrDefault(T defaultValue)`                                                         | `T`                       | 要素数2未満なら defaultValue、そうでなければ2番目に優先されるコストを返します。                      |
| Method      | `peekSecondIndex()`                                                                           | `int`                     | 2番目に優先される添字を返します。要素数は2以上とします。                                             |
| Method      | `peekSecondIndexOrDefault(int defaultIndex)`                                                  | `int`                     | 要素数2未満なら defaultIndex、そうでなければ2番目に優先される添字を返します。                        |
| Method      | `set(int i, T c)`                                                                             | `boolean`                 | active なら c へ更新して false、そうでなければ c で登録して true。                                   |
| Method      | `add(int i, T c)`                                                                             | `boolean`                 | active でなければ登録して true、active なら false。削除済みの添字も再登録します。                    |
| Method      | `relax(int i, T c)`                                                                           | `boolean`                 | 未追加なら登録、active で c がより優先されるなら更新して true。削除済みは false。                    |
| Method      | `poll()`                                                                                      | `T`                       | 最優先の添字を削除済みにしてコストを返します。                                                       |
| Method      | `pollOrDefault(T defaultValue)`                                                               | `T`                       | 空なら defaultValue、そうでなければ `poll` します。                                                  |
| Method      | `pollIndex()`                                                                                 | `int`                     | 最優先の添字を削除済みにして添字を返します。                                                         |
| Method      | `pollIndexOrDefault(int defaultIndex)`                                                        | `int`                     | 空なら defaultIndex、そうでなければ `pollIndex` します。                                             |
| Method      | `replaceTop(T c)`                                                                             | `T`                       | 最優先の添字のコストを c に置き換え、置き換える前のコストを返します。                                |
| Method      | `remove(int i)`                                                                               | `boolean`                 | active なら削除済みにして true、そうでなければ false。未整列領域の添字はヒープを復元せずに外します。 |
| Method      | `fill(T c)`                                                                                   | `IndexedPriorityQueue<T>` | 全記録を消去し、全添字をコスト c で登録して自身を返します。                                          |
| Method      | `setAll(IntFunction<? extends T> init)`                                                       | `IndexedPriorityQueue<T>` | 全記録を消去し、init(i) を添字 i のコストとして全添字を登録して自身を返します。                      |
| Method      | `clear()`                                                                                     | `void`                    | 全添字を未追加に戻します。                                                                           |
| Method      | `iterator()`                                                                                  | `Iterator<T>`             | active な添字のコストを内部配列の順に走査します。                                                    |
| Method      | `toString()`                                                                                  | `String`                  | active な添字のコストを内部配列の順に空白区切りで連結します。空の場合は空文字列を返します。          |

継承するメソッド：

- `Iterable`：`forEach`、`spliterator`

### `IntIndexedPriorityQueue`

[ソース](../../../src/lib/ds/priorityqueue/IntIndexedPriorityQueue.java)

`IntCollection` を実装します。コストを `int` とし、比較順は昇順・降順・`IntComparator`・`IntIntComparator` から選びます。

公開フィールドは `final int indexCount` であり、`indexCount()` と同じ値を持ちます。

| 種別        | シグネチャ                                                                  | 戻り値                    | 説明                                                                                                            |
|-------------|-----------------------------------------------------------------------------|---------------------------|-----------------------------------------------------------------------------------------------------------------|
| Constructor | `IntIndexedPriorityQueue(int n)`                                            | —                         | 添字数 n、昇順で構築します。全添字は未追加。                                                                    |
| Constructor | `IntIndexedPriorityQueue(int n, boolean isDescendingOrder)`                 | —                         | 添字数 n、昇順または降順で構築します。                                                                          |
| Constructor | `IntIndexedPriorityQueue(int n, IntComparator comparator)`                  | —                         | 添字数 n、Comparator の順で構築します。                                                                         |
| Constructor | `IntIndexedPriorityQueue(int n, IntIntComparator comparator)`               | —                         | 添字数 n、コストと添字を受け取る比較関数の順で構築します。                                                      |
| Constructor | `IntIndexedPriorityQueue(int[] costs)`                                      | —                         | n = costs.length とし、costs[i] を添字 i のコストとして全添字を昇順で登録します。                               |
| Constructor | `IntIndexedPriorityQueue(int[] costs, boolean isDescendingOrder)`           | —                         | 全添字を昇順または降順で登録します。                                                                            |
| Constructor | `IntIndexedPriorityQueue(int[] costs, IntComparator comparator)`            | —                         | 全添字を Comparator の順で登録します。                                                                          |
| Constructor | `IntIndexedPriorityQueue(int[] costs, IntIntComparator comparator)`         | —                         | 全添字を、コストと添字を受け取る比較関数の順で登録します。                                                      |
| Constructor | `IntIndexedPriorityQueue(IntCollection costs)`                              | —                         | n = costs.size() とし、iterator の j 番目の値を添字 j のコストとして全添字を昇順で登録します。                  |
| Constructor | `IntIndexedPriorityQueue(IntCollection costs, boolean isDescendingOrder)`   | —                         | 全添字を昇順または降順で登録します。                                                                            |
| Constructor | `IntIndexedPriorityQueue(IntCollection costs, IntComparator comparator)`    | —                         | 全添字を Comparator の順で登録します。                                                                          |
| Constructor | `IntIndexedPriorityQueue(IntCollection costs, IntIntComparator comparator)` | —                         | 全添字を、コストと添字を受け取る比較関数の順で登録します。                                                      |
| Constructor | `IntIndexedPriorityQueue(IntIndexedPriorityQueue other)`                    | —                         | 比較順・状態・コストを引き継ぐ独立したコピー。                                                                  |
| Method      | `size()`                                                                    | `int`                     | active な添字の数を返します。                                                                                   |
| Method      | `indexCount()`                                                              | `int`                     | 使用できる添字の数 n を返します。                                                                               |
| Method      | `containsIndex(int i)`                                                      | `boolean`                 | 添字が active かを返します。コストを探索する `contains` とは異なります。                                        |
| Method      | `hasCost(int i)`                                                            | `boolean`                 | 添字が active または削除済みかを返します。                                                                      |
| Method      | `get(int i)`                                                                | `int`                     | active な添字のコストを返します。                                                                               |
| Method      | `getOrDefault(int i, int defaultValue)`                                     | `int`                     | active でなければ defaultValue を返します。                                                                     |
| Method      | `getCost(int i)`                                                            | `int`                     | active または削除済みの添字が最後に持ったコストを返します。                                                     |
| Method      | `getCostOrDefault(int i, int defaultValue)`                                 | `int`                     | 未追加なら defaultValue を返します。                                                                            |
| Method      | `peek()`                                                                    | `int`                     | 最優先のコストを返します。                                                                                      |
| Method      | `peekOrDefault(int defaultValue)`                                           | `int`                     | 空なら defaultValue、そうでなければ最優先のコストを返します。                                                   |
| Method      | `peekIndex()`                                                               | `int`                     | 最優先の添字を返します。                                                                                        |
| Method      | `peekIndexOrDefault(int defaultIndex)`                                      | `int`                     | 空なら defaultIndex、そうでなければ最優先の添字を返します。                                                     |
| Method      | `peekSecond()`                                                              | `int`                     | 2番目に優先されるコストを返します。要素数は2以上とします。                                                      |
| Method      | `peekSecondOrDefault(int defaultValue)`                                     | `int`                     | 要素数2未満なら defaultValue、そうでなければ2番目に優先されるコストを返します。                                 |
| Method      | `peekSecondIndex()`                                                         | `int`                     | 2番目に優先される添字を返します。要素数は2以上とします。                                                        |
| Method      | `peekSecondIndexOrDefault(int defaultIndex)`                                | `int`                     | 要素数2未満なら defaultIndex、そうでなければ2番目に優先される添字を返します。                                   |
| Method      | `set(int i, int c)`                                                         | `boolean`                 | active なら c へ更新して false、そうでなければ c で登録して true。                                              |
| Method      | `add(int i, int c)`                                                         | `boolean`                 | active でなければ登録して true、active なら false。削除済みの添字も再登録します。                               |
| Method      | `relax(int i, int c)`                                                       | `boolean`                 | 未追加なら登録、active で c がより優先されるなら更新して true。削除済みは false。                               |
| Method      | `increment(int i)`                                                          | `int`                     | コストに 1 を加えて、加えた後のコストを返します。キュー内になければコスト 1 で登録します。                      |
| Method      | `decrement(int i)`                                                          | `int`                     | コストから 1 を引いて、引いた後のコストを返します。キュー内になければコスト -1 で登録します。                   |
| Method      | `addCost(int i, int delta)`                                                 | `int`                     | コストに delta を加えて、加えた後のコストを返します。キュー内になければコスト delta で登録します。              |
| Method      | `addCostOrDefault(int i, int delta, int absentCost)`                        | `int`                     | キュー内ならコストに delta を加え、なければコスト absentCost で登録します。操作後のコストを返します。           |
| Method      | `poll()`                                                                    | `int`                     | 最優先の添字を削除済みにしてコストを返します。                                                                  |
| Method      | `pollOrDefault(int defaultValue)`                                           | `int`                     | 空なら defaultValue、そうでなければ `poll` します。                                                             |
| Method      | `pollIndex()`                                                               | `int`                     | 最優先の添字を削除済みにして添字を返します。                                                                    |
| Method      | `pollIndexOrDefault(int defaultIndex)`                                      | `int`                     | 空なら defaultIndex、そうでなければ `pollIndex` します。                                                        |
| Method      | `replaceTop(int c)`                                                         | `int`                     | 最優先の添字のコストを c に置き換え、置き換える前のコストを返します。`poll` と `set` を続けて呼ぶより速いです。 |
| Method      | `remove(int i)`                                                             | `boolean`                 | active なら削除済みにして true、そうでなければ false。未整列領域の添字はヒープを復元せずに外します。            |
| Method      | `fill(int c)`                                                               | `IntIndexedPriorityQueue` | 全記録を消去し、全添字をコスト c で登録して自身を返します。                                                     |
| Method      | `setAll(IntUnaryOperator init)`                                             | `IntIndexedPriorityQueue` | 全記録を消去し、init(i) を添字 i のコストとして全添字を登録して自身を返します。                                 |
| Method      | `clear()`                                                                   | `void`                    | 全添字を未追加に戻します。                                                                                      |
| Method      | `getCosts(int defaultValue)`                                                | `int[]`                   | 全添字のコストを添字順に並べた配列を返します。未追加の添字は defaultValue、削除済みは最後のコストです。         |
| Method      | `forEachEntry(IntBinaryConsumer action)`                                    | `void`                    | active な添字ごとに action(添字, コスト) を内部配列の順に呼びます。                                             |
| Method      | `iterator()`                                                                | `PrimitiveIterator.OfInt` | active な添字のコストを内部配列の順に走査します。                                                               |
| Method      | `toString()`                                                                | `String`                  | active な添字のコストを内部配列の順に空白区切りで連結します。空の場合は空文字列を返します。                     |

継承するメソッド：

- [`IntCollection`](../arrays/ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`spliterator`、`toArray`、`toList`
- `Iterable`：`forEach`

### `LongIndexedPriorityQueue`

[ソース](../../../src/lib/ds/priorityqueue/LongIndexedPriorityQueue.java)

`LongCollection` を実装します。`IntIndexedPriorityQueue` のコストを `long` に、`IntComparator`・`IntIntComparator`・`IntUnaryOperator`・`IntBinaryConsumer` を `LongComparator`・`LongIntComparator`・`IntToLongFunction`・`IntLongConsumer` に置き換えた API を持ちます。添字の引数・戻り値は `int` のままです。

公開フィールドは `final int indexCount` であり、`indexCount()` と同じ値を持ちます。

| 種別        | シグネチャ                                                                     | 戻り値                     | 説明                                                                                                            |
|-------------|--------------------------------------------------------------------------------|----------------------------|-----------------------------------------------------------------------------------------------------------------|
| Constructor | `LongIndexedPriorityQueue(int n)`                                              | —                          | 添字数 n、昇順で構築します。全添字は未追加。                                                                    |
| Constructor | `LongIndexedPriorityQueue(int n, boolean isDescendingOrder)`                   | —                          | 添字数 n、昇順または降順で構築します。                                                                          |
| Constructor | `LongIndexedPriorityQueue(int n, LongComparator comparator)`                   | —                          | 添字数 n、Comparator の順で構築します。                                                                         |
| Constructor | `LongIndexedPriorityQueue(int n, LongIntComparator comparator)`                | —                          | 添字数 n、コストと添字を受け取る比較関数の順で構築します。                                                      |
| Constructor | `LongIndexedPriorityQueue(long[] costs)`                                       | —                          | n = costs.length とし、costs[i] を添字 i のコストとして全添字を昇順で登録します。                               |
| Constructor | `LongIndexedPriorityQueue(long[] costs, boolean isDescendingOrder)`            | —                          | 全添字を昇順または降順で登録します。                                                                            |
| Constructor | `LongIndexedPriorityQueue(long[] costs, LongComparator comparator)`            | —                          | 全添字を Comparator の順で登録します。                                                                          |
| Constructor | `LongIndexedPriorityQueue(long[] costs, LongIntComparator comparator)`         | —                          | 全添字を、コストと添字を受け取る比較関数の順で登録します。                                                      |
| Constructor | `LongIndexedPriorityQueue(LongCollection costs)`                               | —                          | n = costs.size() とし、iterator の j 番目の値を添字 j のコストとして全添字を昇順で登録します。                  |
| Constructor | `LongIndexedPriorityQueue(LongCollection costs, boolean isDescendingOrder)`    | —                          | 全添字を昇順または降順で登録します。                                                                            |
| Constructor | `LongIndexedPriorityQueue(LongCollection costs, LongComparator comparator)`    | —                          | 全添字を Comparator の順で登録します。                                                                          |
| Constructor | `LongIndexedPriorityQueue(LongCollection costs, LongIntComparator comparator)` | —                          | 全添字を、コストと添字を受け取る比較関数の順で登録します。                                                      |
| Constructor | `LongIndexedPriorityQueue(LongIndexedPriorityQueue other)`                     | —                          | 比較順・状態・コストを引き継ぐ独立したコピー。                                                                  |
| Method      | `size()`                                                                       | `int`                      | active な添字の数を返します。                                                                                   |
| Method      | `indexCount()`                                                                 | `int`                      | 使用できる添字の数 n を返します。                                                                               |
| Method      | `containsIndex(int i)`                                                         | `boolean`                  | 添字が active かを返します。コストを探索する `contains` とは異なります。                                        |
| Method      | `hasCost(int i)`                                                               | `boolean`                  | 添字が active または削除済みかを返します。                                                                      |
| Method      | `get(int i)`                                                                   | `long`                     | active な添字のコストを返します。                                                                               |
| Method      | `getOrDefault(int i, long defaultValue)`                                       | `long`                     | active でなければ defaultValue を返します。                                                                     |
| Method      | `getCost(int i)`                                                               | `long`                     | active または削除済みの添字が最後に持ったコストを返します。                                                     |
| Method      | `getCostOrDefault(int i, long defaultValue)`                                   | `long`                     | 未追加なら defaultValue を返します。                                                                            |
| Method      | `peek()`                                                                       | `long`                     | 最優先のコストを返します。                                                                                      |
| Method      | `peekOrDefault(long defaultValue)`                                             | `long`                     | 空なら defaultValue、そうでなければ最優先のコストを返します。                                                   |
| Method      | `peekIndex()`                                                                  | `int`                      | 最優先の添字を返します。                                                                                        |
| Method      | `peekIndexOrDefault(int defaultIndex)`                                         | `int`                      | 空なら defaultIndex、そうでなければ最優先の添字を返します。                                                     |
| Method      | `peekSecond()`                                                                 | `long`                     | 2番目に優先されるコストを返します。要素数は2以上とします。                                                      |
| Method      | `peekSecondOrDefault(long defaultValue)`                                       | `long`                     | 要素数2未満なら defaultValue、そうでなければ2番目に優先されるコストを返します。                                 |
| Method      | `peekSecondIndex()`                                                            | `int`                      | 2番目に優先される添字を返します。要素数は2以上とします。                                                        |
| Method      | `peekSecondIndexOrDefault(int defaultIndex)`                                   | `int`                      | 要素数2未満なら defaultIndex、そうでなければ2番目に優先される添字を返します。                                   |
| Method      | `set(int i, long c)`                                                           | `boolean`                  | active なら c へ更新して false、そうでなければ c で登録して true。                                              |
| Method      | `add(int i, long c)`                                                           | `boolean`                  | active でなければ登録して true、active なら false。削除済みの添字も再登録します。                               |
| Method      | `relax(int i, long c)`                                                         | `boolean`                  | 未追加なら登録、active で c がより優先されるなら更新して true。削除済みは false。                               |
| Method      | `increment(int i)`                                                             | `long`                     | コストに 1 を加えて、加えた後のコストを返します。キュー内になければコスト 1 で登録します。                      |
| Method      | `decrement(int i)`                                                             | `long`                     | コストから 1 を引いて、引いた後のコストを返します。キュー内になければコスト -1 で登録します。                   |
| Method      | `addCost(int i, long delta)`                                                   | `long`                     | コストに delta を加えて、加えた後のコストを返します。キュー内になければコスト delta で登録します。              |
| Method      | `addCostOrDefault(int i, long delta, long absentCost)`                         | `long`                     | キュー内ならコストに delta を加え、なければコスト absentCost で登録します。操作後のコストを返します。           |
| Method      | `poll()`                                                                       | `long`                     | 最優先の添字を削除済みにしてコストを返します。                                                                  |
| Method      | `pollOrDefault(long defaultValue)`                                             | `long`                     | 空なら defaultValue、そうでなければ `poll` します。                                                             |
| Method      | `pollIndex()`                                                                  | `int`                      | 最優先の添字を削除済みにして添字を返します。                                                                    |
| Method      | `pollIndexOrDefault(int defaultIndex)`                                         | `int`                      | 空なら defaultIndex、そうでなければ `pollIndex` します。                                                        |
| Method      | `replaceTop(long c)`                                                           | `long`                     | 最優先の添字のコストを c に置き換え、置き換える前のコストを返します。`poll` と `set` を続けて呼ぶより速いです。 |
| Method      | `remove(int i)`                                                                | `boolean`                  | active なら削除済みにして true、そうでなければ false。未整列領域の添字はヒープを復元せずに外します。            |
| Method      | `fill(long c)`                                                                 | `LongIndexedPriorityQueue` | 全記録を消去し、全添字をコスト c で登録して自身を返します。                                                     |
| Method      | `setAll(IntToLongFunction init)`                                               | `LongIndexedPriorityQueue` | 全記録を消去し、init(i) を添字 i のコストとして全添字を登録して自身を返します。                                 |
| Method      | `clear()`                                                                      | `void`                     | 全添字を未追加に戻します。                                                                                      |
| Method      | `getCosts(long defaultValue)`                                                  | `long[]`                   | 全添字のコストを添字順に並べた配列を返します。未追加の添字は defaultValue、削除済みは最後のコストです。         |
| Method      | `forEachEntry(IntLongConsumer action)`                                         | `void`                     | active な添字ごとに action(添字, コスト) を内部配列の順に呼びます。                                             |
| Method      | `iterator()`                                                                   | `PrimitiveIterator.OfLong` | active な添字のコストを内部配列の順に走査します。                                                               |
| Method      | `toString()`                                                                   | `String`                   | active な添字のコストを内部配列の順に空白区切りで連結します。空の場合は空文字列を返します。                     |

継承するメソッド：

- [`LongCollection`](../arrays/ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`longStream`、`spliterator`、`toArray`、`toList`
- `Iterable`：`forEach`

### 状態と操作の対応

| 状態     | `add(i, c)`     | `set(i, c)`     | `relax(i, c)`   | `addCost(i, d)`   | `remove(i)`   | `get(i)` | `getCost(i)` |
|----------|-----------------|-----------------|-----------------|-------------------|---------------|----------|--------------|
| 未追加   | 登録して true   | 登録して true   | 登録して true   | コスト d で登録   | false         | 例外     | 例外         |
| active   | false           | 更新して false  | 改善時だけ true | 加算して更新      | 削除して true | コスト   | コスト       |
| 削除済み | 再登録して true | 再登録して true | false           | コスト d で再登録 | false         | 例外     | 最後のコスト |

`OrDefault` 系は「例外」の欄で defaultValue を返します。`addCost` の列は `Int`・`Long` 版のもので、`increment`・`decrement` も同じ動きです。`addCostOrDefault` は「登録」の欄でコスト absentCost を使います。`containsIndex` は active、`hasCost` は active または削除済みで true を返します。

active の判定は `position[i]` が `[0, size)` にあり、かつ `heap[position[i]] == i` であることで行います。削除時は `position[i]` に現在の stamp を書き、削除済みの判定は `position[i] == stamp` で行います。`clear` は stamp を1減らすため、それ以前の削除済み・active の添字はすべて未追加として扱われます。

## 利用例

[IndexedPriorityQueueExample.java](../../../test/example/ds/priorityqueue/IndexedPriorityQueueExample.java) · [IntIndexedPriorityQueueExample.java](../../../test/example/ds/priorityqueue/IntIndexedPriorityQueueExample.java) · [LongIndexedPriorityQueueExample.java](../../../test/example/ds/priorityqueue/LongIndexedPriorityQueueExample.java)

## 制約・注意事項

- 添字は `0 <= i < indexCount()` とします。範囲は検査せず、範囲外では配列アクセスの `ArrayIndexOutOfBoundsException` を投げます。
- `compare(a, b) < 0` となるコスト a を持つ添字が先に取り出されます。コストが同順位の添字は、添字の小さい方を先に取り出します。
- 空のキューの `peek`・`peekIndex`・`poll`・`pollIndex` と、要素数2未満の `peekSecond`・`peekSecondIndex` は `NoSuchElementException` を投げます。
- `get` は active でない添字、`getCost` は未追加の添字で `NoSuchElementException` を投げます。
- `relax` は削除済みの添字を再登録しません。確定済みの頂点を再び開く場合は `add` または `set` を使います。
- `setAll` と配列からの構築は全添字を active にします。`setAll` は直前までの削除済みの記録も消去します。
- Comparator を省略した汎用版は全コストが相互に Comparable であることを前提とします。そうでない型もコンパイルできるが、最初に比較した時点で `ClassCastException` を投げます。汎用版のコストに null を使いません。
- 比較関数を受け取るコンストラクタは null を `NullPointerException` で拒否します。
- 比較関数は、コストと添字だけで決まる全順序にします。コストが変わったときに順序が変わる関数は、`set` などで更新した添字を正しい位置に動かせます。外の配列を読む場合は、その値を書き換えた添字に `set` をし直してください。
- `replaceTop` は空のキューで `NoSuchElementException` を投げます。置き換えた後のコストが同順位や劣後でも、正しい位置へ動かします。
- 走査・`contains`・配列化・Stream・`toString` はヒープを復元せず内部配列の順に行い、優先順ではありません。走査中にキューを変更しません。
- stamp は `clear`・`setAll` のたびに1減ります。int の範囲を一巡するほどの回数は想定しません。

## 性能特性

| 操作                                                                                      | 時間計算量         | 補足                                                                                          |
|-------------------------------------------------------------------------------------------|--------------------|-----------------------------------------------------------------------------------------------|
| 構築（添字数指定）                                                                        | O(n)               | 3本の配列を確保します。                                                                       |
| 配列からの構築・`setAll`・コピー                                                          | O(n)               | ヒープ化は遅延します。                                                                        |
| `add`                                                                                     | O(1)               | 未整列領域へ置きます。                                                                        |
| `set`・`relax`                                                                            | O(log s)           | 対象が未整列領域にあれば O(1)。                                                               |
| ヒープ性の復元                                                                            | O(min(s, k log s)) | 未整列要素がある場合に `peek`・`poll` や、ヒープ領域内の添字の `remove` の直前で1回行います。 |
| `peek`・`peekIndex`・`peekSecond`・`peekSecondIndex`                                      | O(1)               | 未整列要素があれば復元コストを加えます。                                                      |
| `poll`・`pollIndex`                                                                       | O(log s)           | 未整列要素があれば復元コストを加えます。                                                      |
| `remove`                                                                                  | O(log s)           | 未整列領域の添字は O(1)。ヒープ領域の添字で未整列要素があれば復元コストを加えます。           |
| `get`・`getCost`・`containsIndex`・`hasCost`・`size`・`indexCount`・`clear`・iterator生成 | O(1)               | —                                                                                             |
| 走査・`contains`・配列化・文字列化                                                        | O(s)               | —                                                                                             |

ヒープ性の復元方式の選択は [PriorityQueue 利用ガイド](./PriorityQueueGuide.md#性能特性) と同じです。ヒープ領域内の `set` でコストが劣化した場合は、ヒープ領域の範囲内だけで `siftDown` します。

- **空間計算量**: O(n)。コスト・ヒープ・位置の3本の配列を保持します。`Int`・`Long` 版のヒープは、コストと添字を合わせて添字1つあたり8バイト（`Int`）・16バイト（`Long`）です。

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                                                                                                                                                                                                                                                                                                    |
|--------------------|------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2025-10-07 | long costのIndexedPriorityQueueとして初回実装                                                                                                                                                                                                                                                                                                                           |
| **バージョン 2.0** | 2026-07-18 | Int/Long版へ分割し、stampによる$\mathcal{O}(1)$ clear、`set`、active限定getter、`getLast`を追加                                                                                                                                                                                                                                                                         |
| **バージョン 3.0** | 2026-07-18 | `setAll`を追加し、`set` / `relax`が未整列領域を展開しないよう改善                                                                                                                                                                                                                                                                                                       |
| **バージョン 4.0** | 2026-07-20 | generic版の自然順序/Comparator構築、Primitive Comparator、`add` / `remove`のboolean化、default系、配列構築、`generate`、`indexCount`を追加し、bulk操作とiteratorのheapifyを遅延                                                                                                                                                                                         |
| **バージョン 5.0** | 2026-10-28 | 全クラス: コピーコンストラクタを追加し、`setAll` が自身を返すよう、`set` が新規登録したかを boolean で返すよう変更。`remove` が未整列領域の添字をヒープを復元せず O(1) で外すよう改善。登録処理を `append`、配列からの構築を `build` へ集約し、`siftDown` の2引数版を廃止。LongIndexedPriorityQueue: private コンストラクタの位置を Int 版へ揃えました。                |
| **バージョン 6.0** | 2026-10-29 | 全クラス: 使われていない `addAll(int[], T[])` 系を削除。`getLast`・`getLastOrDefault` を、判定の `hasCost` と対になる `getCost`・`getCostOrDefault` へ改名                                                                                                                                                                                                              |
| **バージョン 7.0** | 2026-10-29 | 全クラス: 添字数を公開フィールド `indexCount` として追加し、コレクションからのコンストラクタと内部配列の順に連結する `toString` を追加                                                                                                                                                                                                                                  |
| **バージョン 8.0** | 2026-11-09 | 全クラス: コストが同順位の添字を、添字の小さい方から取り出すよう変更し、添字どうしの比較を `precedes` へ集約。`peekSecondOrDefault`・`peekSecondIndex`・`peekSecondIndexOrDefault` を追加                                                                                                                                                                               |
| **バージョン 9.0** | 2026-12-12 | 全クラス: 内部を4分ヒープへ変更。`Int` 版はコストと添字を1つの `long` に、`Long` 版は交互に並べた `long` 配列に持つよう変更し、コストと添字を受け取る比較関数（`IntIntComparator`・`LongIntComparator`・`ObjIntComparator`）、`replaceTop`、`fill` を追加。`Int`・`Long` 版: `increment`・`decrement`・`addCost`・`addCostOrDefault`・`getCosts`・`forEachEntry` を追加 |
| **バージョン 9.1** | 2026-12-19 | 3クラスの Javadoc で添字の状態とコスト取得の条件を整理                                                                                                                                                                                                                                                                                                                  |
