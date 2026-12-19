# Kruskal 利用ガイド

> [`Kruskal`](../../../src/lib/graph/Kruskal.java)は、`UndirectedGraph`の辺を重み順に処理し、最小または最大全域森を求める静的ユーティリティクラスです。

[← README: Minimum / Maximum Spanning Forest](./README.md) · ソース: [Kruskal.java](../../../src/lib/graph/Kruskal.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

入力が連結なら結果は全域木になります。

## 特徴

- 最小全域森と最大全域森に対応します。
- `UndirectedGraph`に登録済みの辺を直接利用し、辺情報をソルバー内へ複製しません。
- 無向辺の偶数側内部辺IDをソートし、外部には元の論理辺IDを返します。
- `UnionFind` で閉路を判定します。
- 採用辺を含むResult版と、採用辺配列を確保しないcost-only版を提供します。
- 負の辺、多重辺、非連結グラフを処理できます。

## 依存関係

- [`UndirectedGraph`](../core/UndirectedGraphGuide.md)
- [`UnionFind`](../../ds/unionfind/UnionFindGuide.md)
- [`SpanningForestResult`](./SpanningForestResultGuide.md)

辺のソートにはクラス内のプリミティブ配列向け実装を使用します。

## API

### 1. Resultを返すメソッド

| メソッド                         | 戻り値の型             | 説明                                                   |
|----------------------------------|------------------------|--------------------------------------------------------|
| `minimum(UndirectedGraph graph)` | `SpanningForestResult` | 最小全域森の総コスト、採用辺ID、連結成分数を返します。 |
| `maximum(UndirectedGraph graph)` | `SpanningForestResult` | 最大全域森の総コスト、採用辺ID、連結成分数を返します。 |

### 2. 総コストだけを返すメソッド

| メソッド                             | 戻り値の型 | 説明                                 |
|--------------------------------------|------------|--------------------------------------|
| `minimumCost(UndirectedGraph graph)` | `long`     | 最小全域森の総コストだけを返します。 |
| `maximumCost(UndirectedGraph graph)` | `long`     | 最大全域森の総コストだけを返します。 |

cost-only版でも辺のソートとUnion-Findは必要であるが、採用辺IDの配列と`SpanningForestResult`を確保しません。

## 利用例

総コストだけが必要な場合はcost-only版の`minimumCost`・`maximumCost`を使用します。

- [KruskalExample.java](../../../test/example/graph/KruskalExample.java)

## 制約・注意事項

- 頂点番号は`0 <= u, v < graph.n`を前提とします。
- `edgeIds`は入力した`UndirectedGraph`の論理辺IDです。内部辺IDではありません。
- `edgeIds`はKruskal法が採用した順序で格納されます。同コスト辺の順序は保証しません。
- 非連結グラフでは、各連結成分の最小または最大全域木を合わせた全域森を返します。
- 非連結時も`cost`やcost-only版は`-1`ではなく、全域森の総コストです。
- cost-only版だけでは入力グラフが連結だったか判定できません。必要ならResult版の`componentCount`または`isSpanningTree()`を使用してください。
- 入力されたグラフと辺の重みは変更しません。

## 性能特性

- Result版
    - 時間計算量: $\mathcal{O}(\lvert E\rvert \log \lvert E\rvert)$
    - 追加メモリ: $\mathcal{O}(\lvert V\rvert + \lvert E\rvert)$
    - 辺の処理順、Union-Find、採用辺IDを保持
- cost-only版
    - 時間計算量: $\mathcal{O}(\lvert E\rvert \log \lvert E\rvert)$
    - 追加メモリ: $\mathcal{O}(\lvert V\rvert + \lvert E\rvert)$
    - 採用辺ID配列とResult生成を省略
- 入力が連結で`|V|-1`辺を採用した場合は、不要な残りの辺走査を打ち切ります。非連結の場合は全辺を確認します。

## 実装履歴

| バージョン番号     | 年月日     | 詳細                                                                                        |
|--------------------|------------|---------------------------------------------------------------------------------------------|
| **バージョン 3.4** | 2026-12-19 | 内部の半開区間を `l, r` に統一                                                              |
| **バージョン 3.3** | 2026-12-19 | 連結成分ごとの処理と総コストだけを求める場合の違いを Javadoc に集約                         |
| **バージョン 3.2** | 2026-08-23 | 辺インデックスの交換処理を元の実装に変更                                                    |
| **バージョン 3.1** | 2026-08-23 | 辺インデックスの交換処理を共通ユーティリティ`ArrayUtils.swap`へ移行                         |
| **バージョン 3.0** | 2026-07-24 | `UndirectedGraph`を受け取る静的APIへ変更。最小・最大の全域森、共通Result、cost-only版に対応 |
| **バージョン 1.0** | 2025-10-07 | 状態を持つソルバーとして最小・最大全域木と採用辺取得を実装                                  |
