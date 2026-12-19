# TopologicalShortestPath 利用ガイド

> `TopologicalShortestPath`は、`DirectedGraph`がDAG（有向非巡回グラフ）であることを利用して、単一始点または複数始点からの最短経路・最長経路を計算する静的ユーティリティクラスです。

[← README: Shortest Path](./README.md) · ソース: [TopologicalShortestPath.java](../../../src/lib/graph/TopologicalShortestPath.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

トポロジカル順に辺を緩和するため、負辺を含むDAGでも動作します。

## 特徴

- `DirectedGraph`専用
- トポロジカル順に基づく`O(V + E)`の計算
- 最短経路と最長経路の両方に対応
- 単一始点・複数始点に対応
- `PathResult`による距離参照と経路復元
- グラフに閉路がある場合は`IllegalArgumentException`を送出

## 依存関係

- [`DirectedGraph`](../core/DirectedGraphGuide.md)
- [`GraphUtils`](../core/GraphUtilsGuide.md)
- [`PathResult`](./PathResultGuide.md)

## API

### 1. 最短経路

| メソッド                                  | 戻り値の型   | 説明                                                 |
|-------------------------------------------|--------------|------------------------------------------------------|
| `solve(DirectedGraph graph, int s)`       | `PathResult` | 始点`s`から全頂点への最短距離と親を計算              |
| `solve(DirectedGraph graph, int... s)`    | `PathResult` | 複数始点のいずれかから全頂点への最短距離と親を計算   |
| `dist(DirectedGraph graph, int s)`        | `long[]`     | 始点`s`から全頂点への最短距離を返します。            |
| `dist(DirectedGraph graph, int... s)`     | `long[]`     | 複数始点のいずれかから全頂点への最短距離を返します。 |
| `dist(DirectedGraph graph, int s, int g)` | `long`       | 始点`s`から終点`g`への最短距離を返します。           |
| `path(DirectedGraph graph, int s, int g)` | `int[]`      | 始点`s`から終点`g`への最短経路を返します。           |

### 2. 最長経路

| メソッド                                         | 戻り値の型   | 説明                                                 |
|--------------------------------------------------|--------------|------------------------------------------------------|
| `solveLongest(DirectedGraph graph, int s)`       | `PathResult` | 始点`s`から全頂点への最長距離と親を計算              |
| `solveLongest(DirectedGraph graph, int... s)`    | `PathResult` | 複数始点のいずれかから全頂点への最長距離と親を計算   |
| `distLongest(DirectedGraph graph, int s)`        | `long[]`     | 始点`s`から全頂点への最長距離を返します。            |
| `distLongest(DirectedGraph graph, int... s)`     | `long[]`     | 複数始点のいずれかから全頂点への最長距離を返します。 |
| `distLongest(DirectedGraph graph, int s, int g)` | `long`       | 始点`s`から終点`g`への最長距離を返します。           |
| `pathLongest(DirectedGraph graph, int s, int g)` | `int[]`      | 始点`s`から終点`g`への最長経路を返します。           |

`solveLongest`は距離と親をまとめて取得したい場合に使用します。距離だけなら`distLongest`、経路だけなら`pathLongest`を使用できます。

## 利用例

[TopologicalShortestPathExample.java](../../../test/example/graph/TopologicalShortestPathExample.java)

## 制約・注意事項

- 入力グラフはDAGである必要があります。閉路が1つでも存在すると`IllegalArgumentException`になります。
- 頂点番号は0-indexedです。
- 最短経路では負辺を使用できます。DAGである限り、負閉路は存在しません。
- 到達不能な頂点の距離は`Long.MAX_VALUE`、`parent`は`-1`、`pathTo`は`null`です。
- `solveLongest`でも到達不能な頂点の距離は`Long.MAX_VALUE`です。
- 複数始点版では、すべての始点の初期距離を0として計算します。
- 結果の`hasNegCycle`は常に`false`です。

## 性能特性

- トポロジカルソート: `O(V + E)`
- 最短経路・最長経路の緩和: `O(V + E)`
- 全体の時間計算量: `O(V + E)`
- 追加領域: `O(V)`
- `pathTo`: 経路長に比例する配列を作成し、最悪`O(V)`

## 実装履歴

| バージョン番号     | 年月日     | 詳細                                                                  |
|--------------------|------------|-----------------------------------------------------------------------|
| **バージョン 1.2** | 2026-12-19 | 最短・最長経路の共通仕様と到達不能時の戻り値をクラスの Javadoc に集約 |
| **バージョン 1.1** | 2026-08-23 | 終点を指定する最短距離`dist`・最長距離`distLongest`を追加             |
| **バージョン 1.0** | 2026-08-23 | DAGの単一始点・複数始点の最短経路・最長経路を追加                     |
