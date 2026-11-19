# Palindrome

## 概要

回文を効率的に検出・操作するためのアルゴリズムとユーティリティを提供します。
Manacherのアルゴリズムを用いた線形時間での回文検出や、様々な回文関連の操作をサポートしています。

## クラス一覧

| クラス            | 用途                                                 | Guide                                             | ソース                                                                     | 利用例                                                                         | テスト                                                                                                                                |
|-------------------|------------------------------------------------------|---------------------------------------------------|----------------------------------------------------------------------------|--------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------------------------------------|
| `Manacher`        | 線形時間で文字列内の全ての回文を検出するアルゴリズム | [ManacherGuide](./ManacherGuide.md)               | [Manacher](../../../src/lib/string/palindrome/Manacher.java)               | [Example](../../../test/example/string/palindrome/ManacherExample.java)        | [Unit](../../../test/unit/string/palindrome/ManacherTest.java) · [Judge1](../../../test/judge/string/palindrome/manacher/Judge1.java) |
| `PalindromeNaive` | 回文に関する様々なユーティリティ関数を提供           | [PalindromeNaiveGuide](./PalindromeNaiveGuide.md) | [PalindromeNaive](../../../src/lib/string/palindrome/PalindromeNaive.java) | [Example](../../../test/example/string/palindrome/PalindromeNaiveExample.java) | [Unit](../../../test/unit/string/palindrome/PalindromeNaiveTest.java)                                                                 |
| `Eertree`         | 相異なる回文部分文字列をオンラインに管理する回文木   | —                                                 | [Eertree](../../../src/lib/string/palindrome/Eertree.java)                 | —                                                                              | —                                                                                                                                     |

## 実装クラス

### [Manacher](../../../src/lib/string/palindrome/Manacher.java)

- **用途**: 線形時間で文字列内の全ての回文を検出するアルゴリズム
- **特徴**:
    - $\mathcal{O}(n)$の時間計算量で全ての回文を検出
    - 奇数長と偶数長の両方の回文に対応
    - 特定の位置を中心とする回文の取得
    - 最長回文の検出
    - 範囲が回文かどうかの判定
- **時間計算量**: $\mathcal{O}(n)$、ここでnは文字列の長さ
- **空間計算量**: $\mathcal{O}(n)$

### [PalindromeNaive](../../../src/lib/string/palindrome/PalindromeNaive.java)

- **用途**: 回文に関する様々なユーティリティ関数を提供
- **特徴**:
    - 文字列や文字配列が回文かどうかの判定
    - 文字列や文字配列の特定範囲が回文かどうかの判定
    - 最長回文部分文字列の検出（単純な$\mathcal{O}(n^2)$アルゴリズム）
    - 文字列を回文に変換する機能（最小の文字を追加）

### [Eertree](../../../src/lib/string/palindrome/Eertree.java)（未実装）

- **用途**: 相異なる回文部分文字列をオンラインに管理する回文木
- **状態**: クラスとTODOコメントのみで、公開APIは未実装です。

## 注意事項

- Manacherアルゴリズムは線形時間で動作するため、大きな文字列でも効率的に処理できます。
- `PalindromeNaive`の最長回文探索は単純な$\mathcal{O}(n^2)$アルゴリズムを使用します。
- 文字列のインデックスは0から始まります。
