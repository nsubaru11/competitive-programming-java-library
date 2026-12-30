# BellmanFord 利用ガイド

> `BellmanFord`は、負辺を含む`Graph`に対して単一始点または複数始点の最短経路を計算する静的ユーティリティクラスです。

[← README: Shortest Path](./README.md) · ソース: [BellmanFord.java](../../../src/lib/graph/BellmanFord.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

`BellmanFord`は、負辺を含む`Graph`に対して単一始点または複数始点の最短経路を計算する静的ユーティリティクラスです。

## 特徴

- `DirectedGraph`と`UndirectedGraph`の両方に対応します。
- 始点から到達可能な負閉路を検出します。
- 負閉路から到達可能な頂点まで影響範囲を伝播します。
- 有限距離、到達不能、負閉路の影響を1つの距離配列で表現します。
- 負閉路の影響を受けない頂点では経路復元が可能です。
- `BFS`、`Dijkstra`、`ZeroOneBFS`と共通の`PathResult`を返します。

## 依存関係

- [`Graph`](../core/GraphGuide.md)
- [`PathResult`](./PathResultGuide.md)

## API

### 1. 計算

| メソッド                          | 戻り値の型   | 説明                                                         |
|-----------------------------------|--------------|--------------------------------------------------------------|
| `solve(Graph graph, int s)`       | `PathResult` | 始点`s`から全頂点への距離、親、負閉路の影響を計算            |
| `solve(Graph graph, int... s)`    | `PathResult` | 複数始点のいずれかから全頂点への距離、親、負閉路の影響を計算 |
| `dist(Graph graph, int s)`        | `long[]`     | 始点`s`から全頂点への距離を返します。                        |
| `dist(Graph graph, int... s)`     | `long[]`     | 複数始点のいずれかから全頂点への距離を返します。             |
| `dist(Graph graph, int s, int g)` | `long`       | 始点`s`から終点`g`への距離を返します。                       |
| `path(Graph graph, int s, int g)` | `int[]`      | 始点`s`から終点`g`への経路を返します。                       |

### 2. `PathResult`

| メソッド           | 戻り値の型 | 説明                                    |
|--------------------|------------|-----------------------------------------|
| `distTo(int v)`    | `long`     | 頂点`v`への距離                         |
| `reachable(int v)` | `boolean`  | 頂点`v`へ到達可能か判定                 |
| `parent(int v)`    | `int`      | 最短経路上の親                          |
| `pathTo(int v)`    | `int[]`    | 始点から`v`への経路。復元不能なら`null` |

`PathResult`からは`hasNegCycle`、始点配列`s`、距離配列`dist`、親配列`parent`も直接参照できます。`hasNegCycle`は、いずれかの始点から到達可能な負閉路がある場合に`true`です。詳細は[PathResultGuide.md](PathResultGuide.md)を参照してください。

## 利用例

[BellmanFordExample.java](../../../test/example/graph/BellmanFordExample.java)

## 制約・注意事項

- 到達不能な頂点の距離は`Long.MAX_VALUE`です。
- 到達可能な負閉路上の頂点と、そこから到達可能な頂点の距離は`Long.MIN_VALUE`です。
- `reachable(v)`は距離が`Long.MIN_VALUE`でも`true`を返します。
- 到達不能または負閉路の影響下では、`parent(v)`は`-1`、`pathTo(v)`は`null`です。
- 始点から到達できない負閉路は、その始点の`hasNegCycle`と距離配列に影響しません。
- 複数始点版では、各始点を距離0として負閉路の影響範囲を判定します。

## 性能特性

- 時間計算量: $\mathcal{O}(VE)$
- 負閉路の影響伝播: $\mathcal{O}(V + E)$。全体の$\mathcal{O}(VE)$に含まれます。
- 追加領域: $\mathcal{O}(V)$

## 実装履歴

| バージョン番号     | 年月日     | 詳細                                                                                                          |
|--------------------|------------|---------------------------------------------------------------------------------------------------------------|
| **バージョン 4.1** | 2026-12-19 | 負閉路・到達不能時の距離と経路を Javadoc に集約                                                               |
| **バージョン 4.0** | 2026-08-23 | 共通結果型を`PathResult`へ改名し、`solve`の戻り値型を更新（旧`ShortestPathResult`からの破壊的変更）           |
| **バージョン 3.0** | 2026-08-23 | `ShortestPathResult`を共通結果型として導入し、複数始点と距離・経路の簡易APIを追加。`BellmanFord.Result`を廃止 |
| **バージョン 2.0** | 2026-07-17 | `Graph`を受け取る静的ユーティリティへ変更し、頂点ごとの負閉路影響判定と経路復元を追加                         |
| **バージョン 1.0** | 2025-03-22 | グラフと始点キャッシュを保持するクラスとして初回実装                                                          |
