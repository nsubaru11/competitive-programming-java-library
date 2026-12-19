# IntArrayDeque / LongArrayDeque 利用ガイド

> 先頭・末尾の追加削除と添字アクセスに対応するプリミティブ特化 deque。

[← README: Primitive Array Utilities](./README.md) · ソース: [IntArrayDeque.java](../../../src/lib/ds/arrays/IntArrayDeque.java) · [LongArrayDeque.java](../../../src/lib/ds/arrays/LongArrayDeque.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

内部配列を循環バッファとして利用し、先頭を `head`、要素数を `size` で管理します。内部容量は2のべき乗とし、論理添字から物理添字への変換にビットマスクを用います。

## 特徴

- int / long 特化で要素を保持します。
- 先頭・末尾の追加は償却定数時間で、満杯時は容量を2倍にします。
- 先頭を0とする添字アクセスと、配列・コレクションからのコピーに対応します。
- 空や範囲外で指定値を返す `OrDefault` 系を備えます。
- `fill` は有効要素数だけを書き換え、`toArray` は最大2区間を一括コピーします。

### 型別クラス

| クラス                                                             | 対象型 | 選ぶ目安                           |
|--------------------------------------------------------------------|--------|------------------------------------|
| [`IntArrayDeque`](../../../src/lib/ds/arrays/IntArrayDeque.java)   | `int`  | int値を両端から追加・削除する場合  |
| [`LongArrayDeque`](../../../src/lib/ds/arrays/LongArrayDeque.java) | `long` | long値を両端から追加・削除する場合 |

## 依存関係

- `java.lang.Math`、`java.util` の配列操作・添字検査・例外・プリミティブ iterator
- `IntMutableArray` / `LongMutableArray`、`IntArray` / `LongArray`、`IntCollection` / `LongCollection`
- 継承 API が使う `java.util.function` と `java.util.stream`

継承 API の詳細は [MutableArrayGuide](./MutableArrayGuide.md) と [ArrayGuide](./ArrayGuide.md) を参照してください。

## API

### `IntArrayDeque`

| 種別        | シグネチャ                               | 戻り値                    | 説明                                                                                                                             |
|-------------|------------------------------------------|---------------------------|----------------------------------------------------------------------------------------------------------------------------------|
| Constructor | `IntArrayDeque()`                        | —                         | 初期容量16の空の deque を構築します。                                                                                            |
| Constructor | `IntArrayDeque(int capacity)`            | —                         | 空の deque を構築します。初期容量は非負とし、最低1の2のべき乗へ切り上げます。確保可能な容量を指定します。                        |
| Constructor | `IntArrayDeque(int[] a)`                 | —                         | 配列の全要素を同じ順序でコピーして構築します。                                                                                   |
| Constructor | `IntArrayDeque(IntCollection a)`         | —                         | コレクションの iterator 順に全要素をコピーして構築します。                                                                       |
| Constructor | `IntArrayDeque(IntArrayDeque other)`     | —                         | 要素・容量・内部配置を引き継ぎ、内部配列を共有しない独立したコピーを構築します。                                                 |
| Method      | `size()`                                 | `int`                     | 現在の要素数を返します。                                                                                                         |
| Method      | `get(int i)`                             | `int`                     | 指定した論理位置の値を返します。                                                                                                 |
| Method      | `set(int i, int v)`                      | `int`                     | 指定した論理位置を v に更新し、更新前の値を返します。                                                                            |
| Method      | `addFirst(int v)`                        | `void`                    | 先頭に v を追加します。満杯の場合は内部容量を2倍に拡張します。                                                                   |
| Method      | `addLast(int v)`                         | `void`                    | 末尾に v を追加します。満杯の場合は内部容量を2倍に拡張します。                                                                   |
| Method      | `removeFirst()`                          | `int`                     | 先頭の要素を削除して返します。                                                                                                   |
| Method      | `removeFirstOrDefault(int defaultValue)` | `int`                     | 先頭の要素を削除して返します。空の場合は状態を変更せず defaultValue を返します。                                                 |
| Method      | `removeLast()`                           | `int`                     | 末尾の要素を削除して返します。                                                                                                   |
| Method      | `removeLastOrDefault(int defaultValue)`  | `int`                     | 末尾の要素を削除して返します。空の場合は状態を変更せず defaultValue を返します。                                                 |
| Method      | `fill(int v)`                            | `IntArrayDeque`           | 全要素を v に更新します。要素数と容量を維持し、内部の先頭位置を0へ移します。                                                     |
| Method      | `setAll(IntUnaryOperator init)`          | `IntArrayDeque`           | 先頭から論理添字の昇順に init を1回ずつ呼んで全要素を更新し、自身を返します。要素数と容量を維持し、内部の先頭位置を0へ移します。 |
| Method      | `clear()`                                | `void`                    | 全要素を削除します。内部配列の縮小や初期化は行わず、容量を再利用します。                                                         |
| Method      | `swap(int i, int j)`                     | `IntArrayDeque`           | IntMutableArray の既定実装で2要素を交換し、自身を返します。                                                                      |
| Method      | `reverse()`                              | `IntArrayDeque`           | 全要素の順序を反転し、自身を返します。                                                                                           |
| Method      | `reverse(int l, int r)`                  | `IntArrayDeque`           | IntMutableArray の既定実装で半開区間 [l, r) 内の順序を反転し、自身を返します。                                                   |
| Method      | `toArray()`                              | `int[]`                   | 先頭から末尾の論理順で独立した配列へコピーします。                                                                               |
| Method      | `iterator()`                             | `PrimitiveIterator.OfInt` | 先頭から末尾の論理順に走査する iterator を返します。終端後の取得は NoSuchElementException を投げます。                           |
| Method      | `toString()`                             | `String`                  | 先頭から末尾の要素を半角スペース区切りで返します。要素がなければ空文字列を返します。                                             |

継承するメソッド：

- [`IntMutableArray`](./MutableArrayGuide.md#intmutablearray)：`add`、`affine`、`apply`、`multiply`
- [`IntArray`](./ArrayGuide.md#intarray)：`getFirst`、`getFirstOrDefault`、`getLast`、`getLastOrDefault`、`getOrDefault`、`indexOf`、`lastIndexOf`、`spliterator`
- [`IntCollection`](./ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`toList`
- `Iterable`：`forEach`

### `LongArrayDeque`

| 種別        | シグネチャ                                | 戻り値                     | 説明                                                                                                                             |
|-------------|-------------------------------------------|----------------------------|----------------------------------------------------------------------------------------------------------------------------------|
| Constructor | `LongArrayDeque()`                        | —                          | 初期容量16の空の deque を構築します。                                                                                            |
| Constructor | `LongArrayDeque(int capacity)`            | —                          | 空の deque を構築します。初期容量は非負とし、最低1の2のべき乗へ切り上げます。確保可能な容量を指定します。                        |
| Constructor | `LongArrayDeque(long[] a)`                | —                          | 配列の全要素を同じ順序でコピーして構築します。                                                                                   |
| Constructor | `LongArrayDeque(LongCollection a)`        | —                          | コレクションの iterator 順に全要素をコピーして構築します。                                                                       |
| Constructor | `LongArrayDeque(LongArrayDeque other)`    | —                          | 要素・容量・内部配置を引き継ぎ、内部配列を共有しない独立したコピーを構築します。                                                 |
| Method      | `size()`                                  | `int`                      | 現在の要素数を返します。                                                                                                         |
| Method      | `get(int i)`                              | `long`                     | 指定した論理位置の値を返します。                                                                                                 |
| Method      | `set(int i, long v)`                      | `long`                     | 指定した論理位置を v に更新し、更新前の値を返します。                                                                            |
| Method      | `addFirst(long v)`                        | `void`                     | 先頭に v を追加します。満杯の場合は内部容量を2倍に拡張します。                                                                   |
| Method      | `addLast(long v)`                         | `void`                     | 末尾に v を追加します。満杯の場合は内部容量を2倍に拡張します。                                                                   |
| Method      | `removeFirst()`                           | `long`                     | 先頭の要素を削除して返します。                                                                                                   |
| Method      | `removeFirstOrDefault(long defaultValue)` | `long`                     | 先頭の要素を削除して返します。空の場合は状態を変更せず defaultValue を返します。                                                 |
| Method      | `removeLast()`                            | `long`                     | 末尾の要素を削除して返します。                                                                                                   |
| Method      | `removeLastOrDefault(long defaultValue)`  | `long`                     | 末尾の要素を削除して返します。空の場合は状態を変更せず defaultValue を返します。                                                 |
| Method      | `fill(long v)`                            | `LongArrayDeque`           | 全要素を v に更新します。要素数と容量を維持し、内部の先頭位置を0へ移します。                                                     |
| Method      | `setAll(IntToLongFunction init)`          | `LongArrayDeque`           | 先頭から論理添字の昇順に init を1回ずつ呼んで全要素を更新し、自身を返します。要素数と容量を維持し、内部の先頭位置を0へ移します。 |
| Method      | `clear()`                                 | `void`                     | 全要素を削除します。内部配列の縮小や初期化は行わず、容量を再利用します。                                                         |
| Method      | `swap(int i, int j)`                      | `LongArrayDeque`           | LongMutableArray の既定実装で2要素を交換し、自身を返します。                                                                     |
| Method      | `reverse()`                               | `LongArrayDeque`           | 全要素の順序を反転し、自身を返します。                                                                                           |
| Method      | `reverse(int l, int r)`                   | `LongArrayDeque`           | LongMutableArray の既定実装で半開区間 [l, r) 内の順序を反転し、自身を返します。                                                  |
| Method      | `toArray()`                               | `long[]`                   | 先頭から末尾の論理順で独立した配列へコピーします。                                                                               |
| Method      | `iterator()`                              | `PrimitiveIterator.OfLong` | 先頭から末尾の論理順に走査する iterator を返します。終端後の取得は NoSuchElementException を投げます。                           |
| Method      | `toString()`                              | `String`                   | 先頭から末尾の要素を半角スペース区切りで返します。要素がなければ空文字列を返します。                                             |

継承するメソッド：

- [`LongMutableArray`](./MutableArrayGuide.md#longmutablearray)：`add`、`affine`、`apply`、`multiply`
- [`LongArray`](./ArrayGuide.md#longarray)：`getFirst`、`getFirstOrDefault`、`getLast`、`getLastOrDefault`、`getOrDefault`、`indexOf`、`lastIndexOf`、`spliterator`
- [`LongCollection`](./ArrayGuide.md#longcollection)：`contains`、`forEachLong`、`isEmpty`、`longStream`、`toList`
- `Iterable`：`forEach`

## 利用例

[IntArrayDequeExample.java](../../../test/example/ds/arrays/IntArrayDequeExample.java) · [LongArrayDequeExample.java](../../../test/example/ds/arrays/LongArrayDequeExample.java)

## 制約・注意事項

- 初期容量は非負で、2のべき乗への切り上げ後および拡張後の配列を確保可能な範囲とします。容量0は内部容量1になります。
- 添字は0始まりで、有効範囲は `[0, size())`。`get` / `set` は範囲外で `IndexOutOfBoundsException` を投げます。`getOrDefault` は指定値を返します。
- `removeFirst` / `removeLast` / `getFirst` / `getLast` は空の場合に `NoSuchElementException` を投げます。対応する `OrDefault` 系は指定値を返し、状態を変えません。
- `set` は更新前の値を返します。`fill` は要素数と容量を維持します。更新関数の共通条件は [MutableArrayGuide](./MutableArrayGuide.md#制約注意事項) を参照してください。
- コレクションからは iterator 順にコピーします。元と内部配列を共有しません。コピー元が同じ deque 型でも独立した複製になります。
- `equals` / `hashCode` は `Object` の実装を継承します。`equals` は同一インスタンスかを判定し、要素列による比較は行いません。
- `clear` は内部配列を縮小・初期化しません。自動縮小は行いません。
- iterator / spliterator / Stream と、それらを使う一括処理の実行中は、要素追加・削除・`clear`・`fill` を行いません。各要素の取得時に現在の `head` と `size` を参照し、`fill` も `head` を0へ戻すため、要素数が変わらなくても配置は変わります。変更検出は保証しません。
- `clone`、`generate`、`isFull`、`remainingCapacity`、コピー先を受け取る `toArray` は提供しません。

## 性能特性

`n` は現在の要素数、`c` は内部容量とします。構築時の `n` はコピー元の要素数です。

| 操作                                                                                                            | 時間計算量                 | 補足                                |
|-----------------------------------------------------------------------------------------------------------------|----------------------------|-------------------------------------|
| 容量指定の構築                                                                                                  | `O(c)`                     | 追加領域 `O(c)`                     |
| 配列・コレクションからの構築                                                                                    | `O(n)`                     | 追加領域 `O(n)`                     |
| `addFirst`, `addLast`                                                                                           | 償却 `O(1)`、拡張時 `O(n)` | 追加領域 拡張時 `O(n)`、通常 `O(1)` |
| `size`, `isEmpty`, `get`, `getOrDefault`, `getLast`, `getLastOrDefault`, `set`, `remove*`, `getFirst*`, `clear` | `O(1)`                     | 追加領域 `O(1)`                     |
| `fill`, `setAll`, `contains`, `indexOf`, `lastIndexOf`, `reverse`, 全要素の走査                                 | `O(n)`                     | 追加領域 `O(1)`                     |
| `toArray`, `toList`, `toString`                                                                                 | `O(n)`                     | 追加領域 `O(n)`                     |
| iterator / spliterator / Stream の生成                                                                          | `O(1)`                     | 追加領域 `O(1)`                     |

`remove*` / `getFirst*` は `OrDefault` 系を含みます。関数の評価時間は別途加算します。iterator の1要素取得は `O(1)`。本体の使用領域は `O(c)` です。

- **空間計算量**: `O(c)`

## 実装履歴

| バージョン          | 日付       | 対象クラス・変更内容                                                                                                                                                                                                                                                           |
|---------------------|------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0**  | 2026-07-12 | プリミティブ特化の可変容量循環 deque として初回実装                                                                                                                                                                                                                            |
| **バージョン 2.0**  | 2026-07-15 | `IntMutableArray` / `LongMutableArray` の実装へ変更                                                                                                                                                                                                                            |
| **バージョン 2.1**  | 2026-07-15 | `toString()` を論理順の空白区切り形式へ改善                                                                                                                                                                                                                                    |
| **バージョン 3.0**  | 2026-07-15 | 配列・配列インターフェース・supplierからの構築と、`head` を0へ正規化する `fill` / `setAll` を追加                                                                                                                                                                              |
| **バージョン 3.1**  | 2026-07-27 | `toString()` の初期容量を最大文字数と区切り文字数に合わせて調整                                                                                                                                                                                                                |
| **バージョン 4.0**  | 2026-10-23 | Collection からの構築と OrDefault 系を追加。添字を非負に統一。追加・clear を void 化。fill を連続領域の更新、grow・toArray を arraycopy に変更。setAll は既定実装へ移行。clone・generate・isFull・remainingCapacity・コピー先指定 toArray と内容比較の equals・hashCode を削除 |
| **バージョン 4.1**  | 2026-10-23 | 取得と更新のメソッドを整理し、OrDefault を対応メソッドに隣接。内部の命名と初期化を統一                                                                                                                                                                                         |
| **バージョン 5.0**  | 2026-10-24 | getOrDefault を配列インターフェースの既定実装へ移行し、getLast / getLastOrDefault を継承                                                                                                                                                                                       |
| **バージョン 6.0**  | 2026-10-25 | 削除操作を removeFirst / removeLast 系に変更。peek 系を継承する getFirst / getLast 系へ統合し、capacity() を削除                                                                                                                                                               |
| **バージョン 6.1**  | 2026-10-27 | IntArrayDeque / LongArrayDeque: 容量フィールドを内部配列長で代替し、例外メッセージを削除。OrDefault 系の削除を対応する削除操作へ委譲                                                                                                                                           |
| **バージョン 7.0**  | 2026-10-27 | IntArrayDeque / LongArrayDeque: 初期容量16の引数なしコンストラクタを追加                                                                                                                                                                                                       |
| **バージョン 8.0**  | 2026-10-28 | IntArrayDeque / LongArrayDeque: fill が自身を返すように変更し、論理添字順に内部配列へ直接書き込む setAll を追加                                                                                                                                                                |
| **バージョン 9.0**  | 2026-10-29 | IntArrayDeque / LongArrayDeque: swap・reverse を自身の型を返すようにオーバーライド                                                                                                                                                                                             |
| **バージョン 10.0** | 2026-10-29 | IntArrayDeque / LongArrayDeque: 同じ型からのコピーコンストラクタを追加                                                                                                                                                                                                         |
| **バージョン 10.1** | 2026-12-19 | 容量の拡張と空のときの動作を Javadoc に集約                                                                                                                                                                                                                                    |
