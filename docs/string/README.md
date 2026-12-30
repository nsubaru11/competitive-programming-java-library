# `lib.string`

`src/lib/string`にある文字列アルゴリズムの実装一覧です。

| 分野                                   | 主な実装                      |
|----------------------------------------|-------------------------------|
| [編集距離](./levenshtein/README.md)    | Levenshtein距離               |
| [回文](./palindrome/README.md)         | Manacher法、回文判定・生成    |
| [文字列探索](./stringsearch/README.md) | Z-Algorithmなどのパターン照合 |

## 内部パッケージ

| パッケージ               | ドキュメント                           |
|--------------------------|----------------------------------------|
| `lib.string.approximate` | [編集距離](./levenshtein/README.md)    |
| `lib.string.matching`    | [文字列探索](./stringsearch/README.md) |
| `lib.string.palindrome`  | [回文](./palindrome/README.md)         |
| `lib.string.sequence`    | —                                      |
| `lib.string.suffix`      | —                                      |

## sequence / suffix の実装

| クラス                               | ソース                                                                                  | 用途                               | 利用例                                                              | テスト                                                     |
|--------------------------------------|-----------------------------------------------------------------------------------------|------------------------------------|---------------------------------------------------------------------|------------------------------------------------------------|
| `LongestCommonSubsequence`（未実装） | [LongestCommonSubsequence](../../src/lib/string/sequence/LongestCommonSubsequence.java) | 最長共通部分列                     | —                                                                   | —                                                          |
| `LyndonFactorization`（未実装）      | [LyndonFactorization](../../src/lib/string/sequence/LyndonFactorization.java)           | Lyndon分解                         | —                                                                   | —                                                          |
| `MinimumRotation`（未実装）          | [MinimumRotation](../../src/lib/string/sequence/MinimumRotation.java)                   | 最小巡回シフト                     | —                                                                   | —                                                          |
| `SuffixArray`                        | [SuffixArray](../../src/lib/string/suffix/SuffixArray.java)                             | 接尾辞配列を使った部分文字列の検索 | [Example](../../test/example/string/suffix/SuffixArrayExample.java) | [Unit](../../test/unit/string/suffix/SuffixArrayTest.java) |
| `SuffixAutomaton`（未実装）          | [SuffixAutomaton](../../src/lib/string/suffix/SuffixAutomaton.java)                     | 部分文字列の状態表現               | —                                                                   | —                                                          |
