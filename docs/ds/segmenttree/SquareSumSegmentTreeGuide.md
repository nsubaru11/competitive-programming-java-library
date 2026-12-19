# SquareSumSegmentTree 利用ガイド

> `IntSquareSumSegmentTree` の仕様をまとめます。int値の区間アフィン変換と区間和・区間二乗和を法 mod で処理します。

[← README: SegmentTree](./README.md) · ソース: [IntSquareSumSegmentTree.java](../../../src/lib/ds/segmenttree/IntSquareSumSegmentTree.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

各要素を `現在値 * m + d` へ更新する区間アフィン変換を遅延伝播し、区間の一次和と二乗和を法 mod で返します。要素数を n とし、葉の数 size は n 以上の最小の2冪（n <= 1 では1）、log = log2(size) とします。
添字は0始まりとし、区間を受け取る操作は半開区間 `[l, r)` を扱います。`l >= r` は空区間とし、`query`・`query2` は0を返し、区間更新は何もしません。

## 特徴

- 各ノードに区間の一次和と二乗和を保持します。作用 `x -> a * x + b` を長さ len の区間へ反映すると、一次和 S と二乗和 Q は `S' = a * S + b * len`、`Q' = a^2 * Q + 2ab * S + b^2 * len` となります。
- 区間更新は `a^2`・`b^2`・`2ab` を1回だけ計算し、作用させる各ノードで共有します。
- 要素・一次和・二乗和は `(-mod, mod)` の剰余として int 配列に保持し、ノードへの作用と区間の集計は long で計算します。作用素の係数 a, b は1つの long に詰めて保持します。取得値と戻り値は `[0, mod)` に正規化します。
- 構築・`fill`・`setAll` は葉に値を配置した後、共通の `build` で内部ノードを構築し、保留中の作用素を破棄します。
- 単一点の `get`・`set`・`add`・`multiply`・`affine` は根から葉までの作用素を伝播した後、葉を直接読み書きします。
- 走査・配列化・文字列化は全ノードの作用素を伝播した後、葉を直接読みます。
- 長さ・配列・コレクション・コピーから構築できます。

## 依存関係

- Java標準ライブラリ: `java.util.*`、`java.util.function.*`
- [IntCollection](../../../src/lib/ds/IntCollection.java)

## API

### `IntSquareSumSegmentTree`

[ソース](../../../src/lib/ds/segmenttree/IntSquareSumSegmentTree.java)

公開フィールドは `final int size` と `final int mod` です。

`IntCollection` を実装します。

| 種別        | シグネチャ                                               | 戻り値                    | 説明                                                                   |
|-------------|----------------------------------------------------------|---------------------------|------------------------------------------------------------------------|
| Constructor | `IntSquareSumSegmentTree(int n)`                         | —                         | 全要素を0、法を998244353として初期化します。                           |
| Constructor | `IntSquareSumSegmentTree(int n, int mod)`                | —                         | 全要素を0、法を mod として初期化します。                               |
| Constructor | `IntSquareSumSegmentTree(int[] a)`                       | —                         | 配列の要素を添字順に配置し、法を998244353とします。                    |
| Constructor | `IntSquareSumSegmentTree(int[] a, int mod)`              | —                         | 配列の要素を添字順に配置し、法を mod とします。                        |
| Constructor | `IntSquareSumSegmentTree(IntCollection a)`               | —                         | コレクションの走査順に要素を配置し、法を998244353とします。            |
| Constructor | `IntSquareSumSegmentTree(IntCollection a, int mod)`      | —                         | コレクションの走査順に要素を配置し、法を mod とします。                |
| Constructor | `IntSquareSumSegmentTree(IntSquareSumSegmentTree other)` | —                         | 内部配列を複製し、法を共有します。                                     |
| Method      | `size()`                                                 | `int`                     | 要素数 n を返します。                                                  |
| Method      | `get(int i)`                                             | `int`                     | 位置 i の値を返します。                                                |
| Method      | `set(int i, int v)`                                      | `int`                     | 位置 i を v へ更新し、作用を反映した更新前の値を返します。             |
| Method      | `set(int l, int r, int v)`                               | `void`                    | 半開区間 `[l, r)` の各要素を v へ更新します。                          |
| Method      | `add(int i, int d)`                                      | `int`                     | 位置 i に d を加え、更新後の値を返します。                             |
| Method      | `add(int l, int r, int d)`                               | `void`                    | 半開区間 `[l, r)` の各要素に d を加えます。                            |
| Method      | `multiply(int i, int m)`                                 | `int`                     | 位置 i を m 倍し、更新後の値を返します。                               |
| Method      | `multiply(int l, int r, int m)`                          | `void`                    | 半開区間 `[l, r)` の各要素を m 倍します。                              |
| Method      | `affine(int i, int m, int d)`                            | `int`                     | 位置 i を `現在値 * m + d` へ更新し、更新後の値を返します。            |
| Method      | `affine(int l, int r, int m, int d)`                     | `void`                    | 半開区間 `[l, r)` の各要素を `現在値 * m + d` へ更新します。           |
| Method      | `fill(int v)`                                            | `IntSquareSumSegmentTree` | 全要素を v にして再構築します。                                        |
| Method      | `setAll(IntUnaryOperator init)`                          | `IntSquareSumSegmentTree` | 添字順に初期値関数を評価して再構築します。                             |
| Method      | `query(int l, int r)`                                    | `int`                     | 半開区間 `[l, r)` の和を返します。                                     |
| Method      | `query2(int l, int r)`                                   | `int`                     | 半開区間 `[l, r)` の二乗和を返します。                                 |
| Method      | `queryAll()`                                             | `int`                     | 全要素の和を返します。                                                 |
| Method      | `query2All()`                                            | `int`                     | 全要素の二乗和を返します。                                             |
| Method      | `toArray()`                                              | `int[]`                   | 全作用素を伝播した後、正規化した要素の配列を返します。                 |
| Method      | `iterator()`                                             | `PrimitiveIterator.OfInt` | 全作用素を伝播した後、添字順に正規化した要素を走査します。             |
| Method      | `toString()`                                             | `String`                  | 正規化した要素を空白区切りで連結します。空の場合は空文字列を返します。 |

継承するメソッド：

- [`IntCollection`](../arrays/ArrayGuide.md#intcollection)：`contains`、`forEachInt`、`intStream`、`isEmpty`、`spliterator`、`toList`
- `Iterable`：`forEach`

## 利用例

[IntSquareSumSegmentTreeExample.java](../../../test/example/ds/segmenttree/IntSquareSumSegmentTreeExample.java)

## 制約・注意事項

- 添字は `[0, n)`、区間は `0 <= l`、`r <= n` とします。葉は配列の `[size, size + n)` に置くため、範囲外の添字は配列アクセスでは検出できません。そのため全ての単一点・区間の操作は状態を変更する前に検査し、範囲外では `IndexOutOfBoundsException` を投げます。区間の操作は `l >= r` を空区間として扱い、範囲を検査しません。
- `add`・`multiply`・区間の `set` は `affine` の係数を固定した操作です。
- 法は `1 <= mod <= 2 * 10^9` とします。この範囲で `a^2 * Q + 2ab * S + b^2 * len` を剰余を取る前に long で計算してもオーバーフローしません。
- 入力値・更新引数は負でも構いません。いずれも `% mod` で `(-mod, mod)` へ縮めてから使い、取得値と戻り値は `[0, mod)` に正規化します。int に収まらない値は呼び出し側で `% mod` を取ってから渡します。
- `query2` は値の和の二乗ではなく、各要素の二乗の和を返します。
- `get`・`query`・`query2`・走査は保留中の作用素を伝播するため、内部状態を変更します。結果の値は変わりません。
- 初期値関数の中で同じインスタンスを変更しません。iterator の終端後の取得は `NoSuchElementException` を投げます。

## 性能特性

| 操作                                               | 時間計算量 | 補足                                                    |
|----------------------------------------------------|------------|---------------------------------------------------------|
| 構築・`fill`・`setAll`                             | O(n)       | 一次和・二乗和の内部ノードを葉から集計します。          |
| コピー                                             | O(n)       | 和・二乗和・作用素の配列を複製します。                  |
| `queryAll`・`query2All`                            | O(1)       | 根を直接読みます。                                      |
| 単一点の `get`・`set`・`add`・`multiply`・`affine` | O(log n)   | 根から葉まで伝播し、更新は祖先を再集計します。          |
| 区間の `set`・`add`・`multiply`・`affine`          | O(log n)   | 境界のノードだけを伝播・再集計します。                  |
| `query`・`query2`                                  | O(log n)   | 剰余を取らずに long で加算し、最後に1回剰余を取ります。 |
| `toArray`・走査・文字列化                          | O(n)       | 全ノードを一度だけ伝播し、葉を直接読みます。            |

- **空間計算量**: O(n)。一次和・二乗和の配列長は 2 * size、作用素の配列長は size であり、size < 2n です。

## 実装履歴

| バージョン         | 日付       | 対象クラス・変更内容                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
|--------------------|------------|----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2026-04-30 | IntSquareSumSegmentTree / LongSquareSumSegmentTree: 初期実装（`query`・`query2` と区間アフィン変換）                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| **バージョン 1.1** | 2026-10-07 | LongSquareSumSegmentTree: `setAll` の初期化関数を `IntToLongFunction` に変更                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| **バージョン 2.0** | 2026-10-27 | IntSquareSumSegmentTree / LongSquareSumSegmentTree: 単一点の `set` に更新前の値を返す機能を追加                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| **バージョン 3.0** | 2026-10-28 | LongSquareSumSegmentTree を廃止。保持する剰余は int に収まるため IntSquareSumSegmentTree に一本化。IntSquareSumSegmentTree: `fill`・`setAll` が自身を返すように変更。IntCollection を実装し、コレクションとコピーからのコンストラクタ、`toArray` を追加。単一点の `add`・`multiply`・`affine` を経路の伝播と葉の直接更新へ変更し、更新後の値を返す仕様に変更。走査・文字列化を全ノードの伝播後に葉を読む O(n) の処理へ変更し、空の `toString` を空文字列に変更。作用素の配列長を size へ縮小。アフィン変換の `apply` を `affine` へ改名し、引数名を m / d に統一。配列アクセスで検出できない範囲外の添字・区間の検査を追加 |
| **バージョン 3.1** | 2026-10-29 | IntSquareSumSegmentTree: 既定の法の定数名を MOD から DEFAULT_MOD へ変更し、更新前の値を保持するローカル変数名を old へ統一                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| **バージョン 4.0** | 2026-10-29 | IntSquareSumSegmentTree: 要素数 `size` と法 `mod` を公開フィールドにし、内部の2のべき乗の葉数を `leafSize` へ改名                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| **バージョン 4.1** | 2026-12-19 | 二乗和、法の範囲と空区間の扱いを Javadoc に集約                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| **バージョン 4.2** | 2026-12-19 | 区間の端点の説明を共通の命名規約に集約                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
