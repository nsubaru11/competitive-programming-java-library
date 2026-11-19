# UnionFind 利用ガイド

> UnionFind（素集合データ構造）は、グラフの連結成分管理や動的なグループ分割に適した、高速な集合管理用クラスです。

[← README: Union-Find (Disjoint-Set)](./README.md) · ソース: [UnionFind.java](../../../src/lib/ds/unionfind/UnionFind.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

UnionFind（素集合データ構造）は、グラフの連結成分管理や動的なグループ分割に適した、高速な集合管理用クラスです。

## 特徴

- パス圧縮による高速な`find`操作
- ランク付けによる効率的な`union`操作
- 各グループのサイズ（要素数）・総辺数の取得
- 全グループの列挙機能
- 多重辺・自己ループにも対応
- Java 標準ライブラリだけへの依存
- 不変なフィールドやメソッドへの `final` の明示（バージョン 1.1 以降）

## 依存関係

- Java 標準ライブラリ（`java.util.*`）

## API

### 1. グループ操作系メソッド

| メソッド                  | 戻り値の型 | 説明                                       |
|---------------------------|------------|--------------------------------------------|
| find(int i)               | int        | 要素iの属するグループの代表元を取得        |
| isConnected(int x, int y) | boolean    | 要素xとyが同じグループに属するか判定       |
| union(int x, int y)       | boolean    | 要素xとyのグループを結合（新結合ならtrue） |
| groupCount()              | int        | 現在のグループ数                           |

### 2. グループ情報系メソッド

| メソッド         | 戻り値の型                  | 説明                                        |
|------------------|-----------------------------|---------------------------------------------|
| size(int i)      | int                         | 要素iが属するグループのサイズ（頂点数）     |
| pathCount(int i) | int                         | 要素iが属するグループの総辺数（多重辺含む） |
| groups()         | Map<Integer, List<Integer>> | 全グループと各グループの要素リスト          |

## 利用例

[UnionFindExample.java](../../../test/example/ds/unionfind/UnionFindExample.java)

## 制約・注意事項

- 削除操作（グループ分割）はサポートされていません。
- 要素は 0 から n-1 までの整数で管理します。整数以外の値を扱う場合は、先に整数へ変換してください。
- `groups()`は$\mathcal{O}(n)$で全要素走査します。

## 性能特性

- 初期化：$\mathcal{O}(n)$
- find/union/isConnected：償却$\mathcal{O}(\alpha(n))$（α (n)はアッカーマン関数の逆関数、実用上ほぼ$\mathcal{O}(1)$）
- groupCount/size/pathCount：$\mathcal{O}(\alpha(n))$
- groups：$\mathcal{O}(n)$
- 空間計算量：$\mathcal{O}(n)$

## 実装履歴

| バージョン番号     | 年月日     | 詳細                                                            |
|--------------------|------------|-----------------------------------------------------------------|
| **バージョン 1.0** | 2025-03-29 | 初期実装（find, union, isConnected, groupCount, size, groups）  |
| **バージョン 1.1** | 2025-10-01 | finalの明示化、Javadoc・README整理、GuideTemplate準拠ガイド追加 |
