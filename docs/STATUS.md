# ライブラリ現状監査レポート

監査基準日: 2026-09-05（件数と未作成クラスの一覧は2026-11-01に更新、`lib.sort` は2026-12-11に更新）

配置更新（2026-10-25）: 検証用Javaソース110件を `test/example`（24件）、`test/unit`（14件）、`test/judge`（57件）、`test/benchmark`（15件）へ分離し、Check系をJudge系へ改名しました。下記の94件という集計と実行結果は過去の監査時点の記録であり、今回の移動後に再実行した結果ではありません。現行の配置・実行方法は [test/README.md](../test/README.md) を参照してください。

`src/lib/`、`src/patterns/`、`docs/`、`test/`をファイル単位で突き合わせた結果です。
ここでいう「実装済み」は、ひな形ではなく処理本体を持つという静的な分類であり、すべての入力に対する正当性を保証するものではありません。

## 集計

| モジュール   | Javaファイル | 実装本体あり | 一部未実装 | ひな形 |
|--------------|--------------|--------------|------------|--------|
| `lib.ds`     | 99           | 77           | 1          | 21     |
| `lib.graph`  | 35           | 21           | 1          | 13     |
| `lib.io`     | 6            | 6            | 0          | 0      |
| `lib.math`   | 27           | 15           | 2          | 10     |
| `lib.search` | 6            | 3            | 0          | 3      |
| `lib.sort`   | 15           | 13           | 1          | 1      |
| `lib.string` | 16           | 5            | 0          | 11     |
| `lib.util`   | 21           | 20           | 1          | 0      |
| **合計**     | **225**      | **160**      | **6**      | **59** |

件数は2026-11-01時点のソースで数え直しています。以下の監査内容は、監査基準日の2026-09-05時点です。

その他に、コピー・改変用の`src/patterns/`が5分野12ファイル、`docs/`のMarkdownが本レポートを含め151ファイル、`test/`のJava検証ソースが111ファイルあります。
ビルドツールと自動テストランナーはなく、`javac`と各mainクラスの個別実行が前提です。

## 未完成または制約を確認すべき公開API

実装状況と実装予定の一覧を 2026-12-19 に更新しました。冒頭の件数は監査時点の記録です。

| クラス                                                                                                                 | 状態                                                           | 影響                                                               |
|------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------|--------------------------------------------------------------------|
| [`Transform`](../src/lib/math/polynomial/Transform.java)・[`Convolution`](../src/lib/math/polynomial/Convolution.java) | `fftInPlace` は長さを検査するだけで変換しません。              | `fft` と `convolveFft` は正しい結果を返しません。                  |
| [`DivideConquer`](../src/lib/util/DivideConquer.java)                                                                  | `inversionCount`のループ本体が空                               | 入力にかかわらず`0`を返します。                                    |
| [`IntTreap`](ds/binarysearchtree/README.md)                                                                            | 併合時の木の順序と要素数に問題があり、分割は未実装です。       | 併合後の配列化に失敗することがあります。                           |
| [`Sorter`](../src/lib/sort/Sorter.java)                                                                                | `argsort`、`permute`、`sortedDistinct`、`minSwapCount`が未実装 | 未実装のメソッドは`UnsupportedOperationException`を投げます。      |
| [`Tree`](graph/tree/README.md)                                                                                         | 直径の経路復元とコスト取得が未完成です。                       | `findDiameter()` は `null`、`Diameter.cost()` は頂点数を返します。 |
| [`IntDoubleEndedPriorityQueue`](ds/priorityqueue/README.md)                                                            | 区間ヒープの順序が崩れる場合があります。                       | `pollFirst` と `pollLast` の戻り値に影響します。                   |
| [`PatriciaTrie`](ds/trie/README.md)                                                                                    | 一方のキーが他方の接頭辞になる場合の処理が不完全です。         | 登録済みのキーを検索できない場合があります。                       |
| [`GeometryUtils`](math/geometryutils/GeometryUtilsGuide.md)                                                            | 3 次元の交差・包含判定に誤りがあります。                       | `crossLine3D`、`crossRect3D`、`containsPointTri` が対象です。      |

追加予定の API は [Treap の併合と分割](ds/binarysearchtree/README.md) と [Connectivity の二重辺・二重頂点連結成分分解](graph/connectivity/ConnectivityGuide.md) に記載しています。

また、Java 17/24両版の`FastScanner(InputStream)`は、`InputStream.available() + 64`バイトの配列へ1回だけ`read`します。
Javaの`available()`は全入力長を保証せず、`read`もshort readを許すため、一般のネットワーク・パイプ・カスタムストリームでは有効な入力が途中で切れる可能性があります。
提出環境の標準入力・ファイル入力に最適化した前提をガイドへ明記しましたが、将来はEOFまで読む実装と性能比較する必要があります。

## 未実装のクラス

以下のクラスはひな形です。表には実装予定の機能と設計メモをまとめています。

### データ構造（21）

| クラス                                                                          | 実装予定                                                                                                                                 |
|---------------------------------------------------------------------------------|------------------------------------------------------------------------------------------------------------------------------------------|
| [`CartesianTree`](../src/lib/ds/CartesianTree.java)                             | 単調スタックで O(N) 構築し、root・parent・left・right を参照可能にします。                                                               |
| [`DisjointSparseTable`](../src/lib/ds/DisjointSparseTable.java)                 | 汎用・int・long 版で半開区間を扱います。                                                                                                 |
| [`IntervalSet`](../src/lib/ds/IntervalSet.java)                                 | TreeMap で追加時の併合、削除時の分割、contains・mex・coveredLength                                                                       |
| [`LiChaoTree`](../src/lib/ds/LiChaoTree.java)                                   | 直線・線分の追加と最小・最大値の取得（`add`・`addSegment`・`query`）                                                                     |
| [`SlidingWindowAggregation`](../src/lib/ds/SlidingWindowAggregation.java)       | 2 スタックで汎用・int・long 版の push・pop・fold                                                                                         |
| [`WaveletMatrix`](../src/lib/ds/WaveletMatrix.java)                             | 簡潔ビット列による `int`・`long` 版の `rank`・`quantile`・`rangeFreq` と前後値検索                                                       |
| [`WaveletTree`](../src/lib/ds/WaveletTree.java)                                 | rank・select 対応のビット列で quantile・rank                                                                                             |
| [`PersistentSegmentTree`](../src/lib/ds/segmenttree/PersistentSegmentTree.java) | add・set で経路だけを複製し、版ごとに根を管理します。                                                                                    |
| [`SegmentTree2D`](../src/lib/ds/segmenttree/SegmentTree2D.java)                 | 各節点にセグメント木を持たせます。                                                                                                       |
| [`SegmentTreeBeats`](../src/lib/ds/segmenttree/SegmentTreeBeats.java)           | long 版で最大値・次点・個数と最小値側の対称情報を保持します。                                                                            |
| [`BTree`](../src/lib/ds/set/BTree.java)                                         | 最小次数の指定、search・add・remove、節点の分割と併合                                                                                    |
| [`ImplicitTreap`](../src/lib/ds/set/ImplicitTreap.java)                         | split・merge と遅延伝播で区間反転・集約                                                                                                  |
| [`RedBlackTree`](../src/lib/ds/set/RedBlackTree.java)                           | AVLSet と同じ API で順位・近傍検索にも対応します。                                                                                       |
| [`SkipList`](../src/lib/ds/set/SkipList.java)                                   | 各ノードの高さを確率的に決めます。                                                                                                       |
| [`VanEmdeBoasTree`](../src/lib/ds/set/VanEmdeBoasTree.java)                     | add・remove・contains・successor・predecessor                                                                                            |
| [`LinkCutTree`](../src/lib/ds/tree/LinkCutTree.java)                            | splay 木で expose・evert と集約                                                                                                          |
| [`BinaryTrie`](../src/lib/ds/trie/BinaryTrie.java)                              | `int`・`long` 版で部分木の要素数を管理し、最小・最大 XOR の検索に対応                                                                    |
| [`CompactTrie`](../src/lib/ds/trie/CompactTrie.java)                            | 'a' から 64 文字分の子をビットマップで管理。単一の子は直接保持し、`Long.bitCount` で添字を取得。`insert`・`search`・`countPrefix` に対応 |
| [`PersistentUnionFind`](../src/lib/ds/unionfind/PersistentUnionFind.java)       | 永続配列で unite ごとの版、find、サイズを管理します。                                                                                    |
| [`RollbackUnionFind`](../src/lib/ds/unionfind/RollbackUnionFind.java)           | サイズ順の併合、成分数・サイズ管理、snapshot・rollback                                                                                   |
| [`WeightedUnionFind`](../src/lib/ds/unionfind/WeightedUnionFind.java)           | int・long 版の unite・same・diff と矛盾検出                                                                                              |

### グラフ（13）

| クラス                                                                           | 実装予定                                                                        |
|----------------------------------------------------------------------------------|---------------------------------------------------------------------------------|
| [`BipartiteMatching`](../src/lib/graph/BipartiteMatching.java)                   | BFS・DFS でマッチ辺と最小頂点被覆を復元します。                                 |
| [`Dinic`](../src/lib/graph/Dinic.java)                                           | BFS で階層化し DFS でブロッキングフローを求めます。                             |
| [`DominatorTree`](../src/lib/graph/DominatorTree.java)                           | Lengauer-Tarjan 法で即時支配頂点を求めます。                                    |
| [`Edmonds`](../src/lib/graph/Edmonds.java)                                       | Chu–Liu/Edmonds 法で最小版                                                      |
| [`EulerianTrail`](../src/lib/graph/EulerianTrail.java)                           | 有向・無向の存在判定と Hierholzer 法による頂点列・辺列の復元                    |
| [`GeneralMatching`](../src/lib/graph/GeneralMatching.java)                       | Edmonds の Blossom 法とマッチ辺の復元                                           |
| [`Johnson`](../src/lib/graph/Johnson.java)                                       | Bellman-Ford で負閉路判定とポテンシャル計算後、各始点で Dijkstra 法を使います。 |
| [`MinCostFlow`](../src/lib/graph/MinCostFlow.java)                               | Bellman-Ford 法、SPFA、ポテンシャル付き Dijkstra 法による最小費用最大流         |
| [`OfflineDynamicConnectivity`](../src/lib/graph/OfflineDynamicConnectivity.java) | 時間軸のセグメント木と RollbackUnionFind を組み合わせます。                     |
| [`StoerWagner`](../src/lib/graph/StoerWagner.java)                               | 最大隣接順の探索と頂点併合でカット値と分割を求めます。                          |
| [`TwoSat`](../src/lib/graph/TwoSat.java)                                         | 含意グラフを強連結成分分解します。                                              |
| [`CentroidDecomposition`](../src/lib/graph/tree/CentroidDecomposition.java)      | 部分木サイズによる重心の探索と再帰分割                                          |
| [`VirtualTree`](../src/lib/graph/tree/VirtualTree.java)                          | RootedTree 上で DFS 順に整列し、頂点・辺の対応を返す API を設計します。         |

### 数学（10）

| クラス                                                                    | 実装予定                                                             |
|---------------------------------------------------------------------------|----------------------------------------------------------------------|
| [`BerlekampMassey`](../src/lib/math/BerlekampMassey.java)                 | 素数を法とする最小特性多項式を求めます。                             |
| [`ChineseRemainderTheorem`](../src/lib/math/ChineseRemainderTheorem.java) | int・long の 2 式版と配列版で解と法の最小公倍数を返します。          |
| [`DiscreteLogarithm`](../src/lib/math/DiscreteLogarithm.java)             | 互いに素でない場合にも対応する Baby-step Giant-step 法               |
| [`FloorSum`](../src/lib/math/FloorSum.java)                               | 符号付き int・long 版と ACL 互換の反復処理                           |
| [`Kitamasa`](../src/lib/math/Kitamasa.java)                               | 任意の法で O(K² log N) の計算                                        |
| [`ModularSquareRoot`](../src/lib/math/ModularSquareRoot.java)             | Tonelli-Shanks 法と解なし判定                                        |
| [`PollardRho`](../src/lib/math/PollardRho.java)                           | 積のあふれを避ける剰余乗算、決定的 Miller-Rabin 判定、再帰分解       |
| [`ConvexHull`](../src/lib/math/geometry/ConvexHull.java)                  | int・long 版の monotone chain 法で共線点の扱いを選べるようにします。 |
| [`LinearAlgebra`](../src/lib/math/linearalgebra/LinearAlgebra.java)       | ガウスの消去法と有限体版                                             |
| [`FormalPowerSeries`](../src/lib/math/polynomial/FormalPowerSeries.java)  | NTT 畳み込みで微積分・inv・log・exp・pow・sqrt                       |

### 探索（3）

| クラス                                                              | 実装予定                                 |
|---------------------------------------------------------------------|------------------------------------------|
| [`GoldenSectionSearch`](../src/lib/search/GoldenSectionSearch.java) | 単峰関数の最小値と最大値の探索           |
| [`Newton`](../src/lib/search/Newton.java)                           | 導関数指定版と数値微分版                 |
| [`TernarySearch`](../src/lib/search/TernarySearch.java)             | 整数域・実数域で最小・最大に対応します。 |

### ソート（1）

| クラス                                            | 実装予定                              |
|---------------------------------------------------|---------------------------------------|
| [`FordJohnson`](../src/lib/sort/FordJohnson.java) | Ford–Johnson 法によるマージ挿入ソート |

### 文字列（11）

| クラス                                                                                 | 実装予定                                                                        |
|----------------------------------------------------------------------------------------|---------------------------------------------------------------------------------|
| [`Myers`](../src/lib/string/approximate/Myers.java)                                    | ビット並列法。`LevenshteinDP` と同じ `String`・`char[]`・`int[]` 版と距離制限版 |
| [`Wu`](../src/lib/string/approximate/Wu.java)                                          | O(NP) 法。`LevenshteinDP` と同じ `String`・`char[]`・`int[]` 版と距離制限版     |
| [`AhoCorasick`](../src/lib/string/matching/AhoCorasick.java)                           | BFS でリンクを構築し、一致箇所を列挙します。                                    |
| [`BM`](../src/lib/string/matching/BM.java)                                             | 不一致文字規則と良い接尾辞規則                                                  |
| [`KMP`](../src/lib/string/matching/KMP.java)                                           | 失敗関数の構築と検索                                                            |
| [`RollingHash`](../src/lib/string/matching/RollingHash.java)                           | 区間ハッシュの取得と複数の法による衝突対策                                      |
| [`Eertree`](../src/lib/string/palindrome/Eertree.java)                                 | 偶奇の根と suffix link を使うオンライン構築                                     |
| [`LongestCommonSubsequence`](../src/lib/string/sequence/LongestCommonSubsequence.java) | String・char[]・int[] 版の DP と Hirschberg 法                                  |
| [`LyndonFactorization`](../src/lib/string/sequence/LyndonFactorization.java)           | Duval 法で String・char[]・int[] の分解境界を得ます。                           |
| [`MinimumRotation`](../src/lib/string/sequence/MinimumRotation.java)                   | Booth 法の String・char[]・int[] 版                                             |
| [`SuffixAutomaton`](../src/lib/string/suffix/SuffixAutomaton.java)                     | 状態の複製を含むオンライン構築                                                  |

## 実装済み領域の概況

- データ構造は配列ラッパー・累積和、Fenwick Tree、AVL Tree、基本/Treap、プリミティブHashMap、優先度キュー、1次元Segment Tree、Trie群、Union-Findが中心です。実装ファイル数は最も多い一方、検証はクラス間で偏りがあります。
- グラフは固定長グラフ表現、BFS・0-1 BFS・SCC・二部判定、Dijkstra、Bellman-Ford、Warshall-Floyd、Kruskal、Prim、木・根付き木を利用できます。`Connectivity.lowLink`は橋・関節点を検出できます。フロー、2-SAT、二重連結成分分解は未実装です。
- 入出力はJava 24版とJava 17互換版があり、いずれも`FastScanner`、`FastPrinter`、`InteractiveScanner`を持ちます。`Unsafe`を利用するため、JDK更新時の警告と互換性確認が必要です。
- 数学は基本整数演算、組合せ、素数・素因数、幾何ユーティリティ、行列の基本演算、数値型、多項式の基本演算があります。NTT、部分集合・上位集合・約数・倍数変換、FWHT、AND / OR / XOR / GCD / LCM畳み込みは利用できますが、FFT、掃き出し法は未実装です。
- 探索は二分探索とQuickSelectのみが利用可能です。単峰探索・Newton法はTODOです。
- ソートは実装・比較用の基本アルゴリズム11種があり、専用の検証ソースはありません。実用上の単一配列ソートではまず`Sorter.sort`を選択し、将来は連動ソートなど標準ライブラリだけでは表現しにくい競技向けユーティリティを追加します。
- 文字列はLevenshtein DP、Z-Algorithm、Manacher、素朴な回文処理、SuffixArrayが実装済みです。標準的なKMPさえTODOであり、完成度の偏りが大きい領域です。
- utilは配列処理、変換、数字・書式、順列、Mo's Algorithm、プリミティブ関数型が中心です。`DivideConquer`だけは未完成です。

## ドキュメント監査

- 相対Markdownリンクの存在確認では、ルートREADMEを含む138ファイルでリンク切れは0件です。
- ルートREADMEの「ドキュメント完備」は実態より強かったため、段階的整備という表現へ変更しました。
- `ZAlgorithm`を未実装とする誤記、存在しない`BinarySearchTreeTemp`と`PalindromeUtils`への言及を修正しました。
- `GoldenSectionSearch`、`Newton`、`AhoCorasick`、`Eertree`、`SuffixAutomaton`、`IntDoubleEndedPriorityQueue`の索引漏れを補いました。
- Javaコードだけが入っていた`BTreeGuide` / `RedBlackTreeGuide`、空だった`SparseTableGuide` / `ZAlgorithmGuide`を正しいMarkdownガイドへ置き換えました。
- `Transform`が公開APIとなったため、Polynomial READMEとConvolution設計書へ公開範囲・配列長・実装状況を追加しました。
- 旧API名を掲載していたConvolution設計書を、現行の`convolve*` APIとオーバーロード群に同期しました。
- 多項式畳み込みの論理的な返却長、ビット演算畳み込みの定義域長、`Transform`のコピー版とin-place版の契約をPolynomial READMEとConvolution設計書へ反映しました。
- FWHTとXOR畳み込みの実装完了に合わせ、利用可能な畳み込み・変換の一覧、逆変換のmod条件、FWHTの処理概要を更新しました。
- 約数・倍数ゼータ／メビウス変換とGCD / LCM畳み込みの実装完了に合わせ、0-indexed APIの添字規約、LCM畳み込みの返却定義域、公式検証先を追加しました。
- 空だったソート説明8件を補い、基本ソートを実装・比較用と位置付けました。単一配列の実戦用途では`Arrays.sort`を優先し、連動ソートなどの競技向けユーティリティを今後追加します。
- 詳細ガイドのメソッド表は、公開API追加時にシグネチャ単位で継続して突き合わせる必要があります。

## 検証状況

監査基準日の`test/verify/`（現在の`test/`）には94ファイルありました。
内訳はds 30、graph 14、io 19、math 14、search 2、string 5、util 10で、sortは0です。
検証コードはオンラインジャッジ提出用の`Judge*.java`、実行例、ベンチマークに分かれています。クラス参照数だけでは実際のカバレッジを表せないため、この監査では数値化していません。

特に次の領域は優先して検証を増やす必要があります。

- ソート11クラス。基本ソートは教育・比較用として維持し、連動ソートなどの新規ユーティリティには用途に対応した決定的テストを必須とします。
- `Convolution` / `Transform`。AND / OR / XOR / GCD / LCMを含む素朴解とのランダム照合、変換・逆変換の性質、コピー版とin-place版の結果一致を検証します。
- `RootedTree` / `Tree`、線形代数、`Fraction` / `ModInt` / `ModLong`
- 多くの配列派生クラス、2D/3D累積和、Range/2D BIT
- Trie派生、`SuffixArray`、`IntDoubleEndedPriorityQueue`
- プリミティブ関数型インターフェースはコンパイル利用例でシグネチャを固定します。

オンラインジャッジ提出用の`Judge*.java`、実行例、ベンチマークを全件一括で実行して成否を判定する仕組みはありません。
少なくともコンパイル検証と、決定的な小規模テストを分離したランナーの追加が望まれます。

監査時には次を確認しました。

- `src/`全体を`javac --release 24`でコンパイル: 成功
- `src/lib/io/compat17/*.java`を`javac --release 17`でコンパイル: 成功（`Unsafe`警告あり）
- `src/`と`test/`の全Javaソースを`--release 24`で同時コンパイル: 成功
- 入力不要でassertionを持つ代表的な11実行クラス（Fenwick、HashMap 3種、PriorityQueue、FactorialTable、FactorUtils、LevenshteinDP、Conversions、FormatUtils、MoAlgorithm）: すべて終了コード0

## 推奨優先順位

1. `Convolution`は利用可能なNTT・任意mod・ビット演算・GCD / LCM畳み込みの契約を維持しつつ、FFTを実装します。
2. `DivideConquer`を実装するか公開APIから隔離します。
3. `FastScanner`の一括読み込みをEOF/short read対応にし、現行高速パスとベンチマーク比較します。
4. 頻出度が高い`KMP`、`Dinic`、`TwoSat`、`SparseTable`、`WeightedUnionFind`を実装します。
5. `IntTreap`のsplit/mergeを完成させ、ランダムテストでAVL/TreeSetと照合します。
6. 実装済みだが未検証のクラスへ小規模決定的テストを追加し、詳細ガイドのメソッド表をソースからシグネチャ単位で機械比較する保守チェックを追加します。
