# Tree Algorithms

## 概要

`lib.graph.tree` は木を保持するクラスと、木の構造を直接利用するアルゴリズムをまとめます。`Tree` は `UndirectedGraph` を、`RootedTree` は `Tree` を継承します。辺は [UndirectedGraph のメソッド](../core/UndirectedGraphGuide.md#1-構築更新)で追加します。

## クラス一覧

| クラス                            | 用途                                                                                                   | Guide                                     | ソース                                                                          | 利用例                                                              | テスト                                                                                                                        |
|-----------------------------------|--------------------------------------------------------------------------------------------------------|-------------------------------------------|---------------------------------------------------------------------------------|---------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------------------------------|
| `HLD`                             | `HLD` は根付き木を heavy-first 順に線形化し、頂点パスや部分木を配列上の半開区間へ分解します。          | [HLDGuide](./HLDGuide.md)                 | [HLD](../../../src/lib/graph/tree/HLD.java)                                     | [Example](../../../test/example/graph/tree/HLDExample.java)         | [Unit](../../../test/unit/graph/tree/HLDTest.java) · [Judge1](../../../test/judge/graph/tree/hld/Judge1.java)                 |
| `LCA`                             | `LCA` は、根付き木における2頂点の最小共通祖先（Lowest Common Ancestor: LCA）を高速に求めるクラスです。 | [LCAGuide](./LCAGuide.md)                 | [LCA](../../../src/lib/graph/tree/LCA.java)                                     | [Example](../../../test/example/graph/tree/LCAExample.java)         | [Unit](../../../test/unit/graph/tree/LCATest.java) · [Judge1](../../../test/judge/graph/tree/lca/Judge1.java)                 |
| `RerootingDP`                     | `RerootingDP` は、全頂点を根とした木DPを実装するときに使う2方向の走査を提供します。                    | [RerootingDPGuide](./RerootingDPGuide.md) | [RerootingDP](../../../src/lib/graph/tree/RerootingDP.java)                     | [Example](../../../test/example/graph/tree/RerootingDPExample.java) | [Unit](../../../test/unit/graph/tree/RerootingDPTest.java) · [Judge1](../../../test/judge/graph/tree/rerootingdp/Judge1.java) |
| `Tree`                            | 重み付き・重みなし木の保持、直径の辺数・重みの和の計算                                                 | —                                         | [Tree](../../../src/lib/graph/tree/Tree.java)                                   | [Example](../../../test/example/graph/tree/TreeExample.java)        | [Unit](../../../test/unit/graph/tree/TreeTest.java) · [Judge2](../../../test/judge/graph/tree/core/Judge2.java)               |
| `RootedTree`                      | 親・親辺ID・深さ・部分木サイズ・根からの距離とpreorder区間                                             | —                                         | [RootedTree](../../../src/lib/graph/tree/RootedTree.java)                       | [Example](../../../test/example/graph/tree/RootedTreeExample.java)  | [Unit](../../../test/unit/graph/tree/RootedTreeTest.java) · [Judge1](../../../test/judge/graph/tree/core/Judge1.java)         |
| `EulerTour`                       | 長さ `2N` の入退場イベント列                                                                           | —                                         | [EulerTour](../../../src/lib/graph/tree/EulerTour.java)                         | [Example](../../../test/example/graph/tree/EulerTourExample.java)   | [Unit](../../../test/unit/graph/tree/EulerTourTest.java)                                                                      |
| `CentroidDecomposition`（未実装） | 重心分解木の構築                                                                                       | —                                         | [CentroidDecomposition](../../../src/lib/graph/tree/CentroidDecomposition.java) | —                                                                   | —                                                                                                                             |
| `VirtualTree`（未実装）           | 指定頂点と LCA による木の圧縮                                                                          | —                                         | [VirtualTree](../../../src/lib/graph/tree/VirtualTree.java)                     | —                                                                   | —                                                                                                                             |
| `TreePathMo`                      | 木上パスクエリのオフライン Mo 処理                                                                     | —                                         | [TreePathMo](../../../src/lib/graph/tree/TreePathMo.java)                       | [Example](../../../test/example/graph/tree/TreePathMoExample.java)  | [Unit](../../../test/unit/graph/tree/TreePathMoTest.java) · [Judge1](../../../test/judge/graph/tree/treepathmo/Judge1.java)   |

## 実装クラス

| クラス                                                                            | 状態       | 用途                                                       |
|-----------------------------------------------------------------------------------|------------|------------------------------------------------------------|
| [`Tree`](../../../src/lib/graph/tree/Tree.java)                                   | 一部未実装 | 重み付き・重みなし木の保持、直径の辺数・重みの和の計算     |
| [`RootedTree`](../../../src/lib/graph/tree/RootedTree.java)                       | 実装済み   | 親・親辺ID・深さ・部分木サイズ・根からの距離とpreorder区間 |
| [`HLD`](../../../src/lib/graph/tree/HLD.java)                                     | 実装済み   | Heavy-Light Decomposition、LCA、パス・部分木の区間分解     |
| [`EulerTour`](../../../src/lib/graph/tree/EulerTour.java)                         | 実装済み   | 長さ `2N` の入退場イベント列                               |
| [`LCA`](../../../src/lib/graph/tree/LCA.java)                                     | 実装済み   | ±1 RMQ による O(1) LCA クエリ                              |
| [`RerootingDP`](../../../src/lib/graph/tree/RerootingDP.java)                     | 実装済み   | 全方位木DP用の子から親・親から子への走査                   |
| [`CentroidDecomposition`](../../../src/lib/graph/tree/CentroidDecomposition.java) | 未実装     | 重心分解木の構築                                           |
| [`VirtualTree`](../../../src/lib/graph/tree/VirtualTree.java)                     | 未実装     | 指定頂点と LCA による木の圧縮                              |
| [`TreePathMo`](../../../src/lib/graph/tree/TreePathMo.java)                       | 実装済み   | 木上パスクエリのオフライン Mo 処理                         |

ひな形のクラスの実装予定は [実装状況](../../STATUS.md) に記載しています。

## API の選択

| 目的                                                     | クラス                  |
|----------------------------------------------------------|-------------------------|
| 木を入力して直径の辺数・重みの和を求めます。             | `Tree`                  |
| preorder順の部分木区間、祖先判定、根からの情報を得ます。 | `RootedTree`            |
| 親頂点と親子間の論理辺IDを得ます。                       | `RootedTree`            |
| LCA、距離、k-th ancestor、パスを区間分解します。         | `HLD`                   |
| 静的な木上で O(1) の LCA クエリを行います。              | `LCA`                   |
| 入退場列を使った処理・木上 Mo のイベント順を得ます。     | `EulerTour`             |
| 全頂点を根とした DP を行います。                         | `RerootingDP`           |
| 少数の指定頂点だけを残した圧縮木を作ります。             | `VirtualTree`（未実装） |
| オフラインの木上パスクエリを処理します。                 | `TreePathMo`            |

## 設計上の注意

- `Tree.findDiameter()` は未完成で `null` を返し、`Tree.Diameter.cost()` は頂点数を返します。直径の辺数は `diameter()`、非負の辺重みの和は `diameterCost()` で取得できます。
- `RootedTree` のDFS情報は最初の情報参照時に構築されます。全辺を追加した後に利用し、構築後は木を変更しないでください。
- `RootedTree.parent(u)` は親頂点、`RootedTree.parentEdge(u)` は親との無向辺IDを返します。根の `parentEdge` は `-1` です。辺IDは追加順の0始まりの論理辺IDで、辺ごとの値を使う全方位木DPなどで利用できます。
- 子 `v` の親辺に付いた値を参照するときは、`parentEdge(v)` を添字に使えます。
- `RootedTree.querySubtree` と `HLD.querySubtree` の範囲コールバックは、半開区間端点 `int l, int r` を受け取り `long` を返す `IntBinaryToLongFunction` です。
- `RootedTree` は明示スタックで preorder を作り、逆 preorder で子の部分木サイズを親へ加算します。再帰 DFS は使いません。
- `RootedTree.in/out` は通常のDFS preorder上の部分木区間です。`HLD.enter/exit` はheavy-first順の部分木区間で、互いに異なる番号付けです。
- `EulerTour` は各頂点の入場・退場を記録する長さ `2N` の列です。LCA用のDFS往復列とは異なります。
- `LCA` はオイラーツアーによる ±1 RMQ を用いて前処理 $O(N)$、各クエリ $O(1)$ で最小共通祖先を求めます。
- 部分木の区間クエリには `RootedTree` または `HLD` の頂点1回の列を使います。`EulerTour` は入退場イベントを必要とする処理に使います。
- `TreePathMo` は各パスを Euler Tour 上の区間へ変換し、LCA を一時的に加えることで頂点の追加・削除コールバックを呼び分けます。集計状態とクエリ結果の保存は利用側が行います。クエリはオフラインで並べ替えて処理されます。

## 関連ドキュメント

- [HLD 利用ガイド](./HLDGuide.md)
- [LCA 利用ガイド](./LCAGuide.md)
- [RerootingDP 利用ガイド](./RerootingDPGuide.md)
- [EulerTour](../eulertour/README.md)
- [CentroidDecomposition](../centroiddecomposition/README.md)
- [Graph Core](../core/README.md)
