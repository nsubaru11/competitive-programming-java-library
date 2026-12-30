![Java 24](https://img.shields.io/badge/Java-24-ED8B00?style=flat-square)
![Java 17 compatible](https://img.shields.io/badge/Java-17%20compatible-5382A1?style=flat-square)
![Dependencies: none](https://img.shields.io/badge/dependencies-none-4C9A2A?style=flat-square)
[![License: 0BSD](https://img.shields.io/badge/license-0BSD-blue?style=flat-square)](./LICENSE)

# Competitive Programming Java Library

競技プログラミング向けのアルゴリズム・データ構造をJavaで実装したリポジトリです。各モジュールのREADMEから、クラスの用途、ソース、Guideへ移動できます。同じ文書を、クラスの一覧と合わせて[サイト](https://nsubaru11.github.io/competitive-programming-java-library/)でも読めます。

- [Author: nsubaru (AtCoder)](https://atcoder.jp/users/nsubaru)

## モジュール一覧

| パッケージ   | 主な内容                     | ドキュメント                              |
|--------------|------------------------------|-------------------------------------------|
| `lib.ds`     | データ構造                   | [モジュール一覧](./docs/ds/README.md)     |
| `lib.graph`  | グラフ・木アルゴリズム       | [モジュール一覧](./docs/graph/README.md)  |
| `lib.io`     | 高速入出力                   | [モジュール一覧](./docs/io/README.md)     |
| `lib.math`   | 数論・代数・幾何・畳み込み   | [モジュール一覧](./docs/math/README.md)   |
| `lib.search` | 二分探索・探索アルゴリズム   | [モジュール一覧](./docs/search/README.md) |
| `lib.sort`   | ソートアルゴリズム           | [モジュール一覧](./docs/sort/README.md)   |
| `lib.string` | 文字列アルゴリズム           | [モジュール一覧](./docs/string/README.md) |
| `lib.util`   | 変換・順列・その他の汎用処理 | [モジュール一覧](./docs/util/README.md)   |

配列とFenwick Treeの更新API・添字規約は、[Primitive Array Utilities](./docs/ds/arrays/README.md) と [Binary Indexed Tree](./docs/ds/fenwick/README.md) を参照してください。

## 使い方

ソースのまま使います。jarは配布していません。

区間の両端を指定する引数は、`i, j` が閉区間、`l, r` が半開区間です。[区間の命名規約](docs/dev/NAMING.md) に例をまとめています。

| 方法                           | 手順                                                                                                                    |
|--------------------------------|-------------------------------------------------------------------------------------------------------------------------|
| 解答へ貼り付けます。           | 貼り付けるクラスと、そのクラスが使う型をソースで確認し、`src/lib`から解答のファイルへコピーします。                     |
| importして提出時に展開します。 | [Local Runner](https://github.com/nsubaru11/competitive-programming-tools/blob/main/local-runner/README.md)を使います。 |

Local Runnerを使うと、`import lib.ds.unionfind.UnionFind;`のように通常のimportで書いた解答を、提出用の1つのソースへ展開できます。このリポジトリを入手し、`lr setlib`に`src/lib`を指定します。

```bash
git clone https://github.com/nsubaru11/competitive-programming-java-library.git
lr setlib competitive-programming-java-library/src/lib
```

- `src/patterns`は読んで写すための雛形です。importして使う対象ではないので、`lr setlib`には`src/lib`を指定します。
- 展開の規則と、展開できない書き方（`import static`など）は、[Javaのライブラリを使う](https://github.com/nsubaru11/competitive-programming-tools/blob/main/local-runner/README.md#java-のライブラリを使う)を参照してください。
- IDEで補完を使うには、`src`をソースルートに追加します。

## 実装環境

利用例・検証コードは `test/example`、`test/unit`、`test/judge`、`test/benchmark` に分けます。配置と実行方法は [テスト・利用例の構成](./test/README.md) を参照してください。

基本ターゲットはJava 24です。`lib.io.compat17`はJava 17互換です。外部ライブラリやビルドツールには依存していません。

## ライセンス

本リポジトリの内容は、個別に別条件が明記された第三者の素材を除き、[0BSD（Zero-Clause BSD）](./LICENSE)で提供します。利用・改変・再配布に、作者表示やライセンス文の同梱を求めません。

## 免責事項

本ライブラリは現状のまま提供され、バグがないこと、正確性、完全性、特定用途への適合性などを保証しません。各クラスの仕様、制約、前提条件は、対応するソースとGuideを確認してください。サポートや保守も保証しません。ライセンスの免責・責任制限条項は適用される法令の許す範囲で適用されます。詳細は[LICENSE](./LICENSE)を参照してください。
