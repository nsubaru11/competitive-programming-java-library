# Copilot Instructions

このリポジトリの指示は [AGENTS.md](../AGENTS.md) に集約している。AGENTS.md に従う。同じ規則を複数のファイルに書くと食い違うので、ここには要点だけを書く。

## 要点

- 競技プログラミング用の Java ライブラリ。`src/lib` が公開 API、`src/patterns` が写経・改変用のコード。
- アルゴリズムは作者が自分で実装する。実装か実装例を頼まれたときのほかは、コードを編集せず、実装例も示さない。質問には文章と表で答える。
- 公開クラスは `src/lib/<package>/<ClassName>.java` に置き、パス、`package` 宣言、public 型、ファイル名を一致させる。
- 圧縮版以外の公開クラスに Javadoc を書く。公開メソッドには、名前と引数から分からないものだけ書き、共通の前提や注意はクラスの Javadoc にまとめる。定数は `UPPER_SNAKE_CASE`。インデントはタブ、改行は LF、文字コードは UTF-8、末尾に改行を置く。
- 依存は標準ライブラリと `lib.*` だけ。`lib.*` どうしは `import lib.ds.unionfind.UnionFind;` のような通常の import で表す。`import static lib...`（提出側のバンドラが展開できない）と、本文中の完全修飾名は使わない。
- 問題の制約を満たす入力を前提にする。入力から届かない状態の防御を、必須にしない。速度、短いホットパス、読みやすさを優先する。
- 基本のターゲットは JDK 24。`lib.io.compat17` だけは JDK 17 互換を保つ。
- ビルドとテストは Gradle Wrapper（`./gradlew test`）。`lib.io.compat17` に触れたときは、Java 17 との互換も調べる `./gradlew check` を使う（`test` を含む）。
- 文書は `docs/dev/DOC_WRITING.md` に従う。
