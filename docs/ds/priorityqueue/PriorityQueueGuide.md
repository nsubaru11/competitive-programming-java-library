# PriorityQueue 利用ガイド

> 汎用・int・long の可変容量優先度キュー `PriorityQueue<T>`・`IntPriorityQueue`・`LongPriorityQueue` の仕様をまとめます。

[← README: Priority Queue](./README.md) · ソース: [PriorityQueue.java](../../../src/lib/ds/priorityqueue/PriorityQueue.java) · [IntPriorityQueue.java](../../../src/lib/ds/priorityqueue/IntPriorityQueue.java) · [LongPriorityQueue.java](../../../src/lib/ds/priorityqueue/LongPriorityQueue.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

二分ヒープによる優先度キューです。比較順で先頭となる要素を最優先とし、`peek` で参照、`poll` で取り出します。
追加した要素は内部配列の末尾の未整列領域へ置き、優先順が必要な操作の直前にヒープ性を復元します。
要素数を n、未整列領域の要素数を k、一度に追加する要素数を m とします。

## 特徴

- `add`・`addAll`・配列やコレクションからの構築はヒープ化を遅延します。
- ヒープ性の復元では、k に応じて Floyd の heapify と逐次 `siftUp` のうち推定コストが小さい方を選びます。
- `peekSecond` は2番目に優先される要素を、`replaceTop` は先頭の置換を1回の `siftDown` で行います。
- 例外を避ける `peekOrDefault`・`peekSecondOrDefault`・`pollOrDefault` を提供します。
- 比較順は昇順（汎用版は自然順序）・降順（汎用版は逆順）・Comparator から選びます。
- 初期容量・配列・コレクション・コピーから構築できます。コピーは比較順・要素・容量を引き継ぎます。
- 初期容量は1未満なら1とし、容量不足時は2倍へ拡張します。`clear` は内部配列を再利用します。
- int 版・long 版はボクシングせず、`IntCollection`・`LongCollection` を実装します。

### 型別クラス

| クラス                                                                          | 対象型 | 選ぶ目安                                         |
|---------------------------------------------------------------------------------|--------|--------------------------------------------------|
| [`PriorityQueue<T>`](../../../src/lib/ds/priorityqueue/PriorityQueue.java)      | `T`    | Comparable なオブジェクト、Comparator で並べる型 |
| [`IntPriorityQueue`](../../../src/lib/ds/priorityqueue/IntPriorityQueue.java)   | `int`  | int 値をボクシングせずに扱う場合                 |
| [`LongPriorityQueue`](../../../src/lib/ds/priorityqueue/LongPriorityQueue.java) | `long` | long 値をボクシングせずに扱う場合                |

## 依存関係

- Java標準ライブラリ: `java.util.*`
- int 版: [IntCollection](../../../src/lib/ds/IntCollection.java)、[IntComparator](../../../src/lib/util/function/IntComparator.java)
- long 版: [LongCollection](../../../src/lib/ds/LongCollection.java)、[LongComparator](../../../src/lib/util/function/LongComparator.java)

## API

### `PriorityQueue<T>`

[ソース](../../../src/lib/ds/priorityqueue/PriorityQueue.java)

`Iterable<T>` を実装します。

| 種別        | シグネチャ                                                                        | 戻り値        | 説明                                                                          |
|-------------|-----------------------------------------------------------------------------------|---------------|-------------------------------------------------------------------------------|
| Constructor | `PriorityQueue()`                                                                 | —             | 初期容量1024、自然順序で構築します。                                          |
| Constructor | `PriorityQueue(int initialCapacity)`                                              | —             | 指定した初期容量、自然順序で構築します。                                      |
| Constructor | `PriorityQueue(boolean isDescendingOrder)`                                        | —             | 初期容量1024、自然順序または逆順で構築します。                                |
| Constructor | `PriorityQueue(int initialCapacity, boolean isDescendingOrder)`                   | —             | 指定した初期容量、自然順序または逆順で構築します。                            |
| Constructor | `PriorityQueue(Comparator<? super T> comparator)`                                 | —             | 初期容量1024、Comparator の順で構築します。                                   |
| Constructor | `PriorityQueue(int initialCapacity, Comparator<? super T> comparator)`            | —             | 指定した初期容量、Comparator の順で構築します。                               |
| Constructor | `PriorityQueue(T[] values)`                                                       | —             | 配列の全要素を自然順序で持ちます。                                            |
| Constructor | `PriorityQueue(T[] values, boolean isDescendingOrder)`                            | —             | 配列の全要素を自然順序または逆順で持ちます。                                  |
| Constructor | `PriorityQueue(T[] values, Comparator<? super T> comparator)`                     | —             | 配列の全要素を Comparator の順で持ちます。                                    |
| Constructor | `PriorityQueue(Collection<? extends T> values)`                                   | —             | コレクションの全要素を自然順序で持ちます。values の比較順は引き継ぎません。   |
| Constructor | `PriorityQueue(Collection<? extends T> values, boolean isDescendingOrder)`        | —             | コレクションの全要素を自然順序または逆順で持ちます。                          |
| Constructor | `PriorityQueue(Collection<? extends T> values, Comparator<? super T> comparator)` | —             | コレクションの全要素を Comparator の順で持ちます。                            |
| Constructor | `PriorityQueue(PriorityQueue<T> other)`                                           | —             | 比較順・要素・容量を引き継ぐ独立したコピー。要素自体は共有します。            |
| Method      | `size()`                                                                          | `int`         | 要素数を返します。                                                            |
| Method      | `capacity()`                                                                      | `int`         | 内部配列の長さを返します。                                                    |
| Method      | `isEmpty()`                                                                       | `boolean`     | 要素数が0かを返します。                                                       |
| Method      | `peek()`                                                                          | `T`           | 最優先の要素を返します。                                                      |
| Method      | `peekOrDefault(T defaultValue)`                                                   | `T`           | 空なら defaultValue、そうでなければ最優先の要素を返します。                   |
| Method      | `peekSecond()`                                                                    | `T`           | 2番目に優先される要素を返します。要素数は2以上とします。                      |
| Method      | `peekSecondOrDefault(T defaultValue)`                                             | `T`           | 要素数2未満なら defaultValue、そうでなければ2番目に優先される要素を返します。 |
| Method      | `add(T v)`                                                                        | `boolean`     | 要素を追加します。常に true。                                                 |
| Method      | `addAll(T[] values)`                                                              | `boolean`     | 配列の全要素を追加します。1件以上追加した場合に true。                        |
| Method      | `addAll(Iterable<? extends T> values)`                                            | `boolean`     | 全要素を追加します。1件以上追加した場合に true。                              |
| Method      | `poll()`                                                                          | `T`           | 最優先の要素を削除して返します。                                              |
| Method      | `pollOrDefault(T defaultValue)`                                                   | `T`           | 空なら defaultValue、そうでなければ最優先の要素を削除して返します。           |
| Method      | `replaceTop(T v)`                                                                 | `T`           | 最優先の要素を v に置き換え、置き換え前の要素を返します。                     |
| Method      | `clear()`                                                                         | `void`        | 内部配列を再利用して空にします。                                              |
| Method      | `iterator()`                                                                      | `Iterator<T>` | 内部配列の順に走査します。                                                    |
| Method      | `toString()`                                                                      | `String`      | 内部配列の順に要素を空白区切りで連結します。空の場合は空文字列を返します。    |

継承するメソッド：

- `Iterable`：`forEach`、`spliterator`

### `IntPriorityQueue`

[ソース](../../../src/lib/ds/priorityqueue/IntPriorityQueue.java)

`IntCollection` を実装します。

| 種別        | シグネチャ                                                          | 戻り値                    | 説明                                                                            |
|-------------|---------------------------------------------------------------------|---------------------------|---------------------------------------------------------------------------------|
| Constructor | `IntPriorityQueue()`                                                | —                         | 初期容量1024、昇順で構築します。                                                |
| Constructor | `IntPriorityQueue(int initialCapacity)`                             | —                         | 指定した初期容量、昇順で構築します。                                            |
| Constructor | `IntPriorityQueue(boolean isDescendingOrder)`                       | —                         | 初期容量1024、昇順または降順で構築します。                                      |
| Constructor | `IntPriorityQueue(int initialCapacity, boolean isDescendingOrder)`  | —                         | 指定した初期容量、昇順または降順で構築します。                                  |
| Constructor | `IntPriorityQueue(IntComparator comparator)`                        | —                         | 初期容量1024、Comparator の順で構築します。                                     |
| Constructor | `IntPriorityQueue(int initialCapacity, IntComparator comparator)`   | —                         | 指定した初期容量、Comparator の順で構築します。                                 |
| Constructor | `IntPriorityQueue(int[] values)`                                    | —                         | 配列の全要素を昇順で持ちます。                                                  |
| Constructor | `IntPriorityQueue(int[] values, boolean isDescendingOrder)`         | —                         | 配列の全要素を昇順または降順で持ちます。                                        |
| Constructor | `IntPriorityQueue(int[] values, IntComparator comparator)`          | —                         | 配列の全要素を Comparator の順で持ちます。                                      |
| Constructor | `IntPriorityQueue(IntCollection values)`                            | —                         | コレクションの全要素を昇順で持ちます。                                          |
| Constructor | `IntPriorityQueue(IntCollection values, boolean isDescendingOrder)` | —                         | コレクションの全要素を昇順または降順で持ちます。                                |
| Constructor | `IntPriorityQueue(IntCollection values, IntComparator comparator)`  | —                         | コレクションの全要素を Comparator の順で持ちます。                              |
| Constructor | `IntPriorityQueue(IntPriorityQueue other)`                          | —                         | 比較順・要素・容量を引き継ぐ独立したコピー。                                    |
| Method      | `size()`                                                            | `int`                     | 要素数を返します。                                                              |
| Method      | `capacity()`                                                        | `int`                     | 内部配列の長さを返します。                                                      |
| Method      | `peek()`                                                            | `int`                     | 最優先の値を返します。                                                          |
| Method      | `peekOrDefault(int defaultValue)`                                   | `int`                     | 空なら defaultValue、そうでなければ最優先の値を返します。                       |
| Method      | `peekSecond()`                                                      | `int`                     | 2番目に優先される値を返します。要素数は2以上とします。                          |
| Method      | `peekSecondOrDefault(int defaultValue)`                             | `int`                     | 要素数2未満なら defaultValue、そうでなければ2番目に優先される値を返します。     |
| Method      | `add(int v)`                                                        | `boolean`                 | 値を追加します。常に true。                                                     |
| Method      | `addAll(int[] values)`                                              | `boolean`                 | 配列の全要素を追加します。1件以上追加した場合に true。                          |
| Method      | `addAll(IntCollection values)`                                      | `boolean`                 | 全要素をボクシングせずに追加します。1件以上追加した場合に true。                |
| Method      | `addAll(Iterable<Integer> values)`                                  | `boolean`                 | 全要素を追加します。`IntCollection` なら `addAll(IntCollection)` へ委譲します。 |
| Method      | `poll()`                                                            | `int`                     | 最優先の値を削除して返します。                                                  |
| Method      | `pollOrDefault(int defaultValue)`                                   | `int`                     | 空なら defaultValue、そうでなければ最優先の値を削除して返します。               |
| Method      | `replaceTop(int v)`                                                 | `int`                     | 最優先の値を v に置き換え、置き換え前の値を返します。                           |
| Method      | `clear()`                                                           | `void`                    | 内部配列を再利用して空にします。                                                |
| Method      | `iterator()`                                                        | `PrimitiveIterator.OfInt` | 内部配列の順に走査します。                                                      |
| Method      | `toString()`                                                        | `String`                  | 内部配列の順に要素を空白区切りで連結します。空の場合は空文字列を返します。      |

継承するメソッド：

- [`IntCollection`](../arrays/ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`spliterator`、`toArray`、`toList`
- `Iterable`：`forEach`

### `LongPriorityQueue`

[ソース](../../../src/lib/ds/priorityqueue/LongPriorityQueue.java)

`LongCollection` を実装します。`IntPriorityQueue` の `int` 値を `long` 値に、`IntCollection`・`IntComparator`・`Iterable<Integer>` を `LongCollection`・`LongComparator`・`Iterable<Long>` に置き換えた API を持ちます。

| 種別        | シグネチャ                                                            | 戻り値                     | 説明                                                                              |
|-------------|-----------------------------------------------------------------------|----------------------------|-----------------------------------------------------------------------------------|
| Constructor | `LongPriorityQueue()`                                                 | —                          | 初期容量1024、昇順で構築します。                                                  |
| Constructor | `LongPriorityQueue(int initialCapacity)`                              | —                          | 指定した初期容量、昇順で構築します。                                              |
| Constructor | `LongPriorityQueue(boolean isDescendingOrder)`                        | —                          | 初期容量1024、昇順または降順で構築します。                                        |
| Constructor | `LongPriorityQueue(int initialCapacity, boolean isDescendingOrder)`   | —                          | 指定した初期容量、昇順または降順で構築します。                                    |
| Constructor | `LongPriorityQueue(LongComparator comparator)`                        | —                          | 初期容量1024、Comparator の順で構築します。                                       |
| Constructor | `LongPriorityQueue(int initialCapacity, LongComparator comparator)`   | —                          | 指定した初期容量、Comparator の順で構築します。                                   |
| Constructor | `LongPriorityQueue(long[] values)`                                    | —                          | 配列の全要素を昇順で持ちます。                                                    |
| Constructor | `LongPriorityQueue(long[] values, boolean isDescendingOrder)`         | —                          | 配列の全要素を昇順または降順で持ちます。                                          |
| Constructor | `LongPriorityQueue(long[] values, LongComparator comparator)`         | —                          | 配列の全要素を Comparator の順で持ちます。                                        |
| Constructor | `LongPriorityQueue(LongCollection values)`                            | —                          | コレクションの全要素を昇順で持ちます。                                            |
| Constructor | `LongPriorityQueue(LongCollection values, boolean isDescendingOrder)` | —                          | コレクションの全要素を昇順または降順で持ちます。                                  |
| Constructor | `LongPriorityQueue(LongCollection values, LongComparator comparator)` | —                          | コレクションの全要素を Comparator の順で持ちます。                                |
| Constructor | `LongPriorityQueue(LongPriorityQueue other)`                          | —                          | 比較順・要素・容量を引き継ぐ独立したコピー。                                      |
| Method      | `size()`                                                              | `int`                      | 要素数を返します。                                                                |
| Method      | `capacity()`                                                          | `int`                      | 内部配列の長さを返します。                                                        |
| Method      | `peek()`                                                              | `long`                     | 最優先の値を返します。                                                            |
| Method      | `peekOrDefault(long defaultValue)`                                    | `long`                     | 空なら defaultValue、そうでなければ最優先の値を返します。                         |
| Method      | `peekSecond()`                                                        | `long`                     | 2番目に優先される値を返します。要素数は2以上とします。                            |
| Method      | `peekSecondOrDefault(long defaultValue)`                              | `long`                     | 要素数2未満なら defaultValue、そうでなければ2番目に優先される値を返します。       |
| Method      | `add(long v)`                                                         | `boolean`                  | 値を追加します。常に true。                                                       |
| Method      | `addAll(long[] values)`                                               | `boolean`                  | 配列の全要素を追加します。1件以上追加した場合に true。                            |
| Method      | `addAll(LongCollection values)`                                       | `boolean`                  | 全要素をボクシングせずに追加します。1件以上追加した場合に true。                  |
| Method      | `addAll(Iterable<Long> values)`                                       | `boolean`                  | 全要素を追加します。`LongCollection` なら `addAll(LongCollection)` へ委譲します。 |
| Method      | `poll()`                                                              | `long`                     | 最優先の値を削除して返します。                                                    |
| Method      | `pollOrDefault(long defaultValue)`                                    | `long`                     | 空なら defaultValue、そうでなければ最優先の値を削除して返します。                 |
| Method      | `replaceTop(long v)`                                                  | `long`                     | 最優先の値を v に置き換え、置き換え前の値を返します。                             |
| Method      | `clear()`                                                             | `void`                     | 内部配列を再利用して空にします。                                                  |
| Method      | `iterator()`                                                          | `PrimitiveIterator.OfLong` | 内部配列の順に走査します。                                                        |
| Method      | `toString()`                                                          | `String`                   | 内部配列の順に要素を空白区切りで連結します。空の場合は空文字列を返します。        |

継承するメソッド：

- [`LongCollection`](../arrays/ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`longStream`、`spliterator`、`toArray`、`toList`
- `Iterable`：`forEach`

## 利用例

追加と取り出し: [PriorityQueueExample.java](../../../test/example/ds/priorityqueue/PriorityQueueExample.java) · [IntPriorityQueueExample.java](../../../test/example/ds/priorityqueue/IntPriorityQueueExample.java) · [LongPriorityQueueExample.java](../../../test/example/ds/priorityqueue/LongPriorityQueueExample.java)

## 制約・注意事項

- `compare(a, b) < 0` となる a が b より先に取り出されます。同順位の要素の取り出し順は規定しません。
- 空のキューの `peek`・`poll`・`replaceTop` と、要素数2未満の `peekSecond` は `NoSuchElementException` を投げます。`peekOrDefault`・`pollOrDefault` は空のとき、`peekSecondOrDefault` は要素数2未満のとき、状態を変えずに defaultValue を返します。
- Comparator を省略した汎用版は全要素が相互に Comparable であることを前提とします。そうでない型もコンパイルできるが、最初に比較した時点で `ClassCastException` を投げます。
- 汎用版に null を追加しません。
- Comparator を受け取るコンストラクタは null を `NullPointerException` で拒否します。
- コピーコンストラクタは比較順を引き継ぎます。数値版で比較順を変えて複製する場合は `IntPriorityQueue(IntCollection values, boolean isDescendingOrder)` などを使います。コピーコンストラクタとコレクションからのコンストラクタは、静的な引数型が `IntPriorityQueue` か `IntCollection` かで選ばれます。
- 汎用版のコレクションからのコンストラクタは、`java.util.PriorityQueue` と異なり values の比較順を引き継ぎません。
- 走査・`contains`・配列化・Stream・`toString` はヒープを復元せず内部配列の順に行い、優先順ではありません。走査中にキューを変更しません。
- `java.util.PriorityQueue` と単純名が衝突するため、`java.util.*` と併用する場合は `import lib.ds.priorityqueue.PriorityQueue;` を明示します。

## 性能特性

| 操作                                                 | 時間計算量         | 補足                                                            |
|------------------------------------------------------|--------------------|-----------------------------------------------------------------|
| 構築（容量指定）                                     | O(容量)            | 内部配列を確保します。                                          |
| 配列・コレクションからの構築、コピー                 | O(n)               | ヒープ化は遅延します。                                          |
| `add`                                                | 償却 O(1)          | 拡張時は O(n) のコピーを伴います。                              |
| `addAll`                                             | O(m)               | 拡張時は O(n) のコピーを伴います。                              |
| ヒープ性の復元                                       | O(min(n, k log n)) | 未整列要素がある場合に `peek`・`poll` などの直前で1回行います。 |
| `peek`・`peekSecond`                                 | O(1)               | 未整列要素があれば復元コストを加えます。                        |
| `poll`・`replaceTop`                                 | O(log n)           | 未整列要素があれば復元コストを加えます。                        |
| `size`・`capacity`・`isEmpty`・`clear`・iterator生成 | O(1)               | —                                                               |
| 走査・`contains`・配列化・文字列化                   | O(n)               | —                                                               |

ヒープ性の復元は、Floyd の heapify の推定比較回数 `2n - 2 log n` と逐次 `siftUp` の推定比較回数を比べて小さい方を選びます。逐次 `siftUp` の推定は k が100以下なら各挿入位置の深さの和、それより大きければ平均の深さと k の積で求めます。
数値版は Comparator を指定しない場合、昇順・降順を `Integer.compare`・`Long.compare` で直接比較します。

- **空間計算量**: O(容量)。容量は max(1, 初期容量) 以上の値から2倍ずつ拡張します。

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                                                                                                                                                                                                                                                                                                                                     |
|--------------------|------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2025-10-04 | generic版、int版、long版を初回実装                                                                                                                                                                                                                                                                                                                                                                       |
| **バージョン 2.0** | 2025-10-08 | 遅延ヒープ構築、降順、`replaceTop`を追加                                                                                                                                                                                                                                                                                                                                                                 |
| **バージョン 3.0** | 2026-07-18 | `lib.ds.priorityqueue`へ移動し、primitive版をCollection化、`addAll(Iterable)`を追加                                                                                                                                                                                                                                                                                                                      |
| **バージョン 4.0** | 2026-07-20 | `add`へ統一し、Primitive Comparator、generic自然順序/Comparator構築、配列構築、default系、`peekSecond`、`capacity`を追加                                                                                                                                                                                                                                                                                 |
| **バージョン 5.0** | 2026-10-28 | 全クラス: コレクション（`Collection` / `IntCollection` / `LongCollection`）とコピーからのコンストラクタを追加し、容量フィールドを廃止して `capacity` が内部配列の長さを返す形へ変更。数値版: `addAll(IntCollection)` / `addAll(LongCollection)` を追加し、`addAll(Iterable)` が数値コレクションを受け取った場合は委譲するよう変更（自身を渡した場合の無限ループを解消）。`replaceTop` の冗長な代入を除去 |
| **バージョン 6.0** | 2026-10-29 | 全クラス: 内部配列の順に要素を連結する `toString` を追加。PriorityQueue: コンストラクタと機能が重複する `naturalOrder` / `reverseOrder` ファクトリを削除                                                                                                                                                                                                                                                 |
| **バージョン 7.0** | 2026-11-09 | 全クラス: `peekSecondOrDefault` を追加                                                                                                                                                                                                                                                                                                                                                                   |
| **バージョン 7.1** | 2026-12-19 | ヒープ化の時点、走査順と空のときの動作を Javadoc に集約                                                                                                                                                                                                                                                                                                                                                  |
