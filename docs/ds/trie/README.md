# Trie

## 概要

このフォルダには、前方一致（Trie）および語尾一致（SuffixTrie）に特化したシンプルな木構造の実装と、各種派生Trie（RadixTrie / PatriciaTrie / TernarySearchTree / DoubleArrayTrie / SuffixArray）の実装が含まれます。
競技プログラミング環境でのコピペ利用を前提とした最小構成です。

## クラス一覧

| クラス              | 用途                                                                   | Guide                                   | ソース                                                                 | 利用例                                                                 | テスト                                                        |
|---------------------|------------------------------------------------------------------------|-----------------------------------------|------------------------------------------------------------------------|------------------------------------------------------------------------|---------------------------------------------------------------|
| `SuffixTrie`        | - 語尾一致（サフィックス）条件での件数取得や完全一致検索（逆向き格納） | [SuffixTrieGuide](./SuffixTrieGuide.md) | [SuffixTrie](../../../src/lib/ds/trie/SuffixTrie.java)                 | [Example](../../../test/example/ds/trie/SuffixTrieExample.java)        | [Unit](../../../test/unit/ds/trie/SuffixTrieTest.java)        |
| `Trie`              | - 文字列集合に対する前方一致（プレフィックス）検索、完全一致検索、挿入 | [TrieGuide](./TrieGuide.md)             | [Trie](../../../src/lib/ds/trie/Trie.java)                             | [Example](../../../test/example/ds/trie/TrieExample.java)              | [Unit](../../../test/unit/ds/trie/TrieTest.java)              |
| `RadixTrie`         | RadixTrieの用途・状態。                                                | —                                       | [RadixTrie](../../../src/lib/ds/trie/RadixTrie.java)                   | [Example](../../../test/example/ds/trie/RadixTrieExample.java)         | [Unit](../../../test/unit/ds/trie/RadixTrieTest.java)         |
| `PatriciaTrie`      | ビット単位の分岐による二分Trie。開発中のため使用しません。             | —                                       | [PatriciaTrie](../../../src/lib/ds/trie/PatriciaTrie.java)             | —                                                                      | —                                                             |
| `TernarySearchTree` | TernarySearchTreeの用途・状態。                                        | —                                       | [TernarySearchTree](../../../src/lib/ds/trie/TernarySearchTree.java)   | [Example](../../../test/example/ds/trie/TernarySearchTreeExample.java) | [Unit](../../../test/unit/ds/trie/TernarySearchTreeTest.java) |
| `DoubleArrayTrie`   | DoubleArrayTrieの用途・状態。                                          | —                                       | [DoubleArrayTrie](../../../src/lib/ds/trie/DoubleArrayTrie.java)       | [Example](../../../test/example/ds/trie/DoubleArrayTrieExample.java)   | [Unit](../../../test/unit/ds/trie/DoubleArrayTrieTest.java)   |
| `SuffixArray`       | SuffixArrayの用途・状態。                                              | —                                       | [SuffixArray](../../../src/lib/string/suffix/SuffixArray.java)         | [Example](../../../test/example/string/suffix/SuffixArrayExample.java) | [Unit](../../../test/unit/string/suffix/SuffixArrayTest.java) |
| `CompactTrie`       | CompactTrieの用途・状態。                                              | —                                       | [CompactTrie](../../../src/lib/ds/trie/CompactTrie.java)               | —                                                                      | —                                                             |
| `SuffixAutomaton`   | SuffixAutomatonの用途・状態。                                          | —                                       | [SuffixAutomaton](../../../src/lib/string/suffix/SuffixAutomaton.java) | —                                                                      | —                                                             |
| `BinaryTrie`        | BinaryTrieの用途・状態。                                               | —                                       | [BinaryTrie](../../../src/lib/ds/trie/BinaryTrie.java)                 | —                                                                      | —                                                             |

## 実装クラス

### [Trie](../../../src/lib/ds/trie/Trie.java)

- **用途**：
    - 文字列集合に対する前方一致（プレフィックス）検索、完全一致検索、挿入
- **特徴**：
    - `HashMap<Character, TrieNode>` による素直な子ノード管理
    - ノードに `frequency`（そのノード以下の通過回数）を保持 → プレフィックス件数取得に利用
    - `insert` は自身を返すためメソッドチェーン可能
- **時間計算量**：
    - `insert`, `search`, `countPrefix` いずれも平均 $\mathcal{O}(L)$（L は文字列長）
- **空間計算量**：
    - $\mathcal{O}(N)$（N は挿入した全単語長の総和に比例）

### [SuffixTrie](../../../src/lib/ds/trie/SuffixTrie.java)

- **用途**：
    - 語尾一致（サフィックス）条件での件数取得や完全一致検索（逆向き格納）
- **特徴**：
    - 文字列を末尾→先頭の順に格納し、`countPrefix(suffix)` で「suffix に一致する語の件数」を返します。
    - 子ノードを `HashMap<Character, TrieNode>` で管理します。
    - `insert` は自身を返し、チェーンできます。
- **時間計算量**：
    - `insert`, `search`, `countPrefix` いずれも平均 $\mathcal{O}(L)$（L は文字列長）
- **空間計算量**：
    - $\mathcal{O}(N)$（N は挿入した全単語長の総和に比例）

### その他の実装クラス

- [RadixTrie](../../../src/lib/ds/trie/RadixTrie.java)：パス圧縮Trie。共通プレフィックスを1ノードにまとめてメモリと走査を削減
- [PatriciaTrie](../../../src/lib/ds/trie/PatriciaTrie.java)：ビット単位の分岐による二分Trie（葉でキー照合）
- [TernarySearchTree](../../../src/lib/ds/trie/TernarySearchTree.java)：三分探索木。文字比較の三方向分岐で省メモリにプレフィックス検索を提供
- [DoubleArrayTrie](../../../src/lib/ds/trie/DoubleArrayTrie.java)：BASE/CHECK 2配列による静的構築Trie。検索が高速
- [SuffixArray](../../../src/lib/string/suffix/SuffixArray.java)：接尾辞配列+LCP配列（簡易構築版、部分文字列検索 `contains` 付き）
- [CompactTrie](../../../src/lib/ds/trie/CompactTrie.java)（未実装）：ビットマップ圧縮Trie
- [SuffixAutomaton](../../../src/lib/string/suffix/SuffixAutomaton.java)（未実装）：全ての部分文字列を線形個の状態で表すオートマトン
- [BinaryTrie](../../../src/lib/ds/trie/BinaryTrie.java)（未実装）：整数集合のXORクエリ向け二分Trie

## アルゴリズム（データ構造）選択ガイド

- 前方一致や辞書のプレフィックス件数を取りたい → `Trie`
- ある接尾辞で終わる語の件数を取りたい → `SuffixTrie`

いずれも完全一致の存在判定は `search` で可能です。部分一致の存在判定（例：`SuffixTrie#search("ana")`
で末尾一致のみ判断）はできない点に注意してください。

## 注意事項

- `PatriciaTrie` は、`a` と `ab` のように一方が他方の接頭辞になるキーを正しく検索できない場合があります。辺の分割と終端の扱いを見直し、ガイドとテストを整備する予定です。
- いずれのクラスも引数に `null` を渡すことは想定していません（未定義動作）。
- 空文字列は未対応である：`insert("")` は内部実装上例外を引き起こす可能性があります。`search("")` は常に `false`、
  `countPrefix("")` は `0` を返します。
- 文字単位は Java の `char`（UTF-16 コードユニット）です。大文字小文字の正規化やサロゲートペア処理は呼び出し側で行ってください。

## 利用例・テスト

- [TrieExample.java](../../../test/example/ds/trie/TrieExample.java) · [SuffixTrieExample.java](../../../test/example/ds/trie/SuffixTrieExample.java)
