# Connectivity 利用ガイド

> [`Connectivity`](../../../src/lib/graph/Connectivity.java)は、無向グラフのlow-link値を計算し、橋と関節点を検出するユーティリティクラスです。

[← README: Connectivity（🚧 一部実装）](./README.md) · ソース: [Connectivity.java](../../../src/lib/graph/Connectivity.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

DFSを明示的なスタックで実行するため、深いグラフでもJavaの再帰スタックを消費しません。

## 特徴

- `UndirectedGraph`の全連結成分を一度に解析
- 橋を入力時の論理辺IDで判定
- 関節点を頂点番号で判定
- DFSの訪問順`ord`とlow-link値`low`を結果から参照可能
- 並列辺に対応
- 二重辺連結成分分解と二重頂点連結成分分解は未実装

## 依存関係

- [`UndirectedGraph`](../core/UndirectedGraphGuide.md)

## API

### 1. low-link計算

| メソッド                         | 戻り値の型 | 説明                         |
|----------------------------------|------------|------------------------------|
| `lowLink(UndirectedGraph graph)` | `Result`   | 橋・関節点とlow-link値を計算 |

### 2. `Result`の参照

| フィールド／メソッド    | 型          | 説明                         |
|-------------------------|-------------|------------------------------|
| `ord`                   | `int[]`     | 各頂点のDFS訪問順（1始まり） |
| `low`                   | `int[]`     | 各頂点のlow-link値           |
| `bridge`                | `boolean[]` | 論理辺IDごとの橋の判定       |
| `articulation`          | `boolean[]` | 頂点番号ごとの関節点の判定   |
| `isBridge(int e)`       | `boolean`   | 論理辺`e`が橋か判定          |
| `isArticulation(int u)` | `boolean`   | 頂点`u`が関節点か判定        |

## 利用例

[ConnectivityExample.java](../../../test/example/graph/ConnectivityExample.java)

## 制約・注意事項

- 入力は自己ループを含まない`UndirectedGraph`を想定します。
- 頂点番号と辺IDは0-indexedです。`bridge.length`は論理辺数、`articulation.length`は頂点数です。
- `ord`は各連結成分の探索開始時点からではなく、グラフ全体で増加する1始まりの訪問順です。
- `Result`の配列はコピーされずに公開されます。呼び出し側で書き換えると結果も変化します。
- 橋・関節点の判定結果は、`Result`を生成した時点のグラフに対するものです。

## 性能特性

- 時間計算量: $\mathcal{O}(V + E)$
- 追加領域: $\mathcal{O}(V + E)$
- 再帰スタックは使用せず、頂点用の明示的スタックと辺走査用配列を使用

## 実装履歴

| バージョン番号     | 年月日     | 詳細                                            |
|--------------------|------------|-------------------------------------------------|
| **バージョン 1.0** | 2026-08-27 | `lowLink`、橋判定、関節点判定を追加             |
| **バージョン 1.1** | 2026-12-19 | 橋と関節点の判定配列に使う添字を Javadoc に集約 |
| **バージョン 1.2** | 2026-12-19 | 二重連結成分分解の予定をガイドに集約            |
