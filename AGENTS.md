# AGENTS.md

## リポジトリの概要

- 競技プログラミング用の Java ライブラリを集めたリポジトリ。単独のアプリやサービスではない。
- `src/lib/` は import して使う公開 API のソース。パッケージは `lib.ds`、`lib.graph`、`lib.io`、`lib.math`、`lib.search`、`lib.sort`、`lib.string`、`lib.util`。
- `src/patterns/` は、読んで写経・改変するためのコード。安定した再利用 API としては扱わない。
- `test/` はテストのソースルート。`test/example/` は利用例、`test/unit/` はローカルの正しさの検査、`test/judge/` はオンラインジャッジ用のプログラム、`test/benchmark/` は性能測定のドライバと比較用の実装。
- `docs/` は、モジュールの README、詳細な Guide、ベンチマークの実行スクリプト。
- `site/data/` は、`README.md` と `docs/` を載せる[サイト](https://nsubaru11.github.io/competitive-programming-java-library/)の設定。サイトを作る処理は [competitive-programming-tools](https://github.com/nsubaru11/competitive-programming-tools/blob/main/site/DEVELOPMENT.md) にあり、`main` へ push すると公開される。
- 高速 I/O は実行環境で分ける。`lib.io` は Java 24 向けに最適化し、`lib.io.compat17` は Java 17 互換を保つ。
- 作者の [competitive-programming](https://github.com/nsubaru11/competitive-programming) では、`library/java/` の submodule として使う。配置は自由で、ランナーは `lr setlib <src/lib のパス>` で指定したフォルダを読む。

## 作業に応じて読む文書

- メンバーやメソッドを追加・並べ替える：[docs/dev/MEMBER_ORDER.md](docs/dev/MEMBER_ORDER.md)
- クラスを追加する、TODO だけのクラスを実装する：[docs/dev/ADD_CLASS.md](docs/dev/ADD_CLASS.md)
- `docs/` の文書を書く・直す：[docs/dev/DOC_WRITING.md](docs/dev/DOC_WRITING.md)
- 単体テストを書く：[test/unit/README.md](test/unit/README.md)。テストの配置とコマンドは [test/README.md](test/README.md)
- コミットする：[.github/COMMIT_MESSAGE_TEMPLATE.md](.github/COMMIT_MESSAGE_TEMPLATE.md)

## 守ること

- ライブラリのアルゴリズムは、作者が自分で実装する。実装を依頼されたときと、実装例を求められたときのほかは、コードを編集せず、実装例（コードブロックや疑似コード）も示さない。質問には、考え方、手順、注意点、計算量を文章と表で答える。

### コード

- `import java.util.*;` や `import lib.math.*;` のようなワイルドカード import を、全体で使う。ソースを短くするため。import の整理だけを目的に、明示的な import へ置き換えない。
- 圧縮版以外の公開クラスに Javadoc を書く。公開メソッドには、名前と引数から分からないものだけ書き、共通の前提や注意はクラスの Javadoc にまとめる。定数は `UPPER_SNAKE_CASE`。
- 1 次元の区間の両端は、閉区間なら `i, j`、半開区間なら `l, r` とする。内部処理も同じ規約に従う。[区間の命名規約](docs/dev/NAMING.md) だけで分かる端点の説明は Javadoc に繰り返さない。
- 配列と変数の名前は、[命名規約](docs/dev/NAMING.md#配列と変数) に従う。主たる配列は `a`、2 つ目は `b`、結果は `res`、一時は `tmp` とし、`arr`・`arr2d`・`temp`・`result` は使わない。
- 添字と区間の範囲を検査するときは、`if` と `throw` を書かず、`Objects.checkIndex`・`Objects.checkFromToIndex`・`Objects.checkFromIndexSize` を使う。意味が明確になり、処理も短くなるため。検査を増やすための規則ではない。
- 未実装のクラスは、クラスの本体の先頭に `// TODO: 目的` を置き、消さない。未完成のメソッドや不具合のあるメソッドは、そのメソッドの本体の先頭に置く。TODO は目的だけを短く書き、直したら外す。症状や直し方などの詳細は、`docs/` に簡潔に書く。
- インデントはタブ、改行は LF、文字コードは UTF-8。ファイルの末尾に改行を置く。
- ビット演算や低レベルの最適化は、性能が測れる範囲で使う。不要な割り当てを避ける。実行環境専用のパッケージでは、手動のバッファ、SWAR、`VarHandle`、`Unsafe` を使ってよい。
- 再利用する API には、用途があればオーバーロード、プリミティブ特化版、ジェネリクス版を用意する。性能が重要な内部表現では、多次元配列の1次元への圧縮を検討する。
- 公開クラスは `src/lib/<package>/<ClassName>.java` に置く。パス、`package` 宣言、public 型、ファイル名を一致させる。
- クラスのメンバーは、static 定数、フィールド、コンストラクタ、static メソッド、公開インスタンスメソッド、package-private、private、入れ子の型の順に並べる。細かい並び順は [MEMBER_ORDER.md](docs/dev/MEMBER_ORDER.md) にある。
- 標準ライブラリにある機能を包むだけの補助メソッドは足さない（`Integer.parseInt`、`Long.parseLong`、`Integer.toString`、`Long.toString` など）。別の表現を返す、問題になる割り当てを避ける、競技プログラミング特有の操作をまとめる、のいずれかがあるときだけ、自作の API にする。
- すでに `lib.*` にある処理は、それを使い、同じ処理や機能をクラスごとに複製しない。
- 再代入しない引数・ローカル変数・フィールドには、付けられる限り `final` を付ける。再代入する変数を見分けやすくするため、コード長の削減だけを理由に外さない。
- Java 24 向けのライブラリで `Sorter.sort` を使っている箇所は、整列速度を優先し、提出コードを短くするために `Arrays.sort` に置き換えない。`lib.io.compat17` は Java 17 互換を保つ。
- `@SuppressWarnings("unused")` は付けない。未使用の警告は IDE の設定側で扱う。
- static ユーティリティは、`final` クラス、private コンストラクタ、static メソッドを基本にする（例：`src/lib/search/BinarySearch.java`）。二分探索の API は、挿入位置をビット反転（`~index`）の意味で返す。
- 汎用のデータ構造は、必要なら操作の関数を受け取る（例：`src/lib/ds/segmenttree/SegmentTree.java`）。
- 依存は標準ライブラリと `lib.*` だけにする。`lib.*` どうしは通常の import で依存し、依存グラフは小さく、できるだけ循環させない。上位のアルゴリズムの中に、共通部品の私的な複製を戻さない（`lib.graph.Kruskal` は `lib.ds.unionfind.UnionFind` を使う）。
- 桁やバイトの順序を公開する API は、具体例で順序を書く。ビッグエンディアンは最上位の単位が先で、`00121` は `121`。リトルエンディアンは最下位の単位が先で、10進の桁として読むと `00121` は `12100`。

### バンドラとの互換

- `lib.*` の import は、提出側のバンドラが推移的に展開する。次は使わない。
    - `import static lib...`（バンドラが展開できない）
    - メソッド本文中の完全修飾名（`lib.ds.unionfind.UnionFind` など。展開はできるが、依存は通常の import で表す）
- トップレベル型の単純名が、ほかとぶつからないようにする。同じパッケージの中だけで暗黙に参照している兄弟クラスも、推移的な依存になることに注意する。
- 古い `Algorithms/` や `DataStructures/` のパス、デフォルトパッケージを前提にした説明を足さない。

### 競技プログラミングの前提

- API は、問題の制約を満たす入力と状態を前提に評価する。問題の入力から作れない状態（正のサイズが保証される問題での空の構築、制約で除かれた算術上の特殊な場合）の防御を、必須にしない。
- `Integer.MIN_VALUE` や `Long.MIN_VALUE` のような極端な値（符号の反転によるオーバーフローを含む）は、通常の設計とレビューの対象外にする。有効な利用では届かない stamp や世代カウンタのオーバーフローも同じ。作者が頼んだとき、または対象の問題の制約に含まれるときだけ扱う。除外した算術の特殊な場合を、一般的な懸念として繰り返し挙げない。
- 網羅的な検証、fail-fast の検査、汎用のコレクションの契約より、速度、短いホットパス、読みやすい競技用のコードを優先する。
- 検証や特殊な場合の処理は、有効な競技の入力で誤答を防ぐとき、現実に起きる誤答を防ぐとき、またはコストが無視できて API を明確に改善するときだけ足す。
- 文書は、すべての不正な引数を検査しているように書かず、期待する事前条件を書く。
- 法は素数で 10^9 程度まで、値は 0 以上で法未満にそろえて渡される前提とする。
- オーバーフローは、問題の制約内の普通の入力で誤答になるときだけ扱う。
- 不具合として扱うのは、制約内の入力で、誤答になる、止まる、または間に合わない場合だけにし、TODO を1行書く。
- 説明は、名前から分からず、知らないと誤答になることだけを書く。間違った説明は直し、補足は増やさない。

## 検証と作業の流れ

- 作業が終わったら、その作業で作った一時のビルド成果物と編集スクリプトを削除する。`out/` に残さず、納品物にも含めない。1回きりの編集スクリプトは OS の一時フォルダに置き、使い終えたら削除する。元からあるファイルは、頼まれない限り残す。
- ビルドは Gradle Wrapper を使う（`build.gradle.kts`、バージョンは `gradle/libs.versions.toml`）。`main` の sourceSet は `src/`、`test` の sourceSet は `test/` の全体。外部の依存は、テストとベンチマークの sourceSet にだけ置く。`src/` は依存を持たず、素の `javac` でコンパイルできる状態を保つ。
- JUnit のテストは `./gradlew test`。`lib.io.compat17` を `--release 17` で検証するには `./gradlew check`。コンパイルとテストは、Gradle の toolchain で JDK 24 を要求する（`--release 24`）。JDK 24 が `JAVA_HOME` か標準の場所に無いと、ビルドは失敗する。
- IntelliJ IDEA では、Gradle のリンクを IDE の Gradle ツールウィンドウから設定する。`gradle.xml`、モジュールのファイル、`library.iml` を手で書かない。手書きの設定で、JUnit のライブラリが保存されなかったことがある。
- 単体テストは `test/unit/<area>/<Target>Test.java` に置き、JUnit Jupiter で書く。テストクラスの名前を `Test` にしない（`@Test` がそのクラスを指してしまう）。Guide と Javadoc に書いた振る舞いだけを検査し、ライブラリが検査しない不正な入力はテストしない。残りの規則は [test/unit/README.md](test/unit/README.md) にある。
- Java 24 のスモークコンパイル（PowerShell）：`javac --release 24 -encoding UTF-8 -d out (rg --files src -g '*.java')`
- 実行できる利用例は、完全修飾名で実行する。`test/unit/` 以外のテストソースを `out` に対してコンパイルしたあと、Windows では `java -cp "out;out/test" example.graph.KruskalExample` のようにする。配置とコマンドは [test/README.md](test/README.md) にある。
- `README.md`、`docs/`、`site/data/` を変えたら、サイトのリンク切れと数式を確かめる。competitive-programming-tools を取得し、`bun install` のあと、このリポジトリのルートで `bun <取得したフォルダ>/site/build.ts --root .` を実行する。画面で見るときは `build.ts` を `dev.ts` に替える。
- Java 24 のベンチマークの入口は、`docs/io/java24/benchmark/run_tests_24.sh` と `.bat`。生成物はそのフォルダの `work/` に置く。

## 提出との連携

- 解答は、ローカルで編集するときは `import lib.ds.unionfind.UnionFind;` のような通常の import を使う。
- import に頼った生のソースは、AtCoder に提出できない。ランナーの `lr run`、`lr test`、`lr localtest`、`lr crosscheck`、`lr submit`、`lr tomain`、`lr toclip` は、すべてバンドルしたソースを対象にする。
- 手動の代替手段を残す。バンドルされるクラスの完全修飾名は、`src/` のソースに対応する。バンドラの出力は、展開したクラスの一覧を報告する。

## Git

- 公開リポジトリなので、コミットの前に、差分に秘密情報（セッション、パスワード、トークン、メールアドレス）がないか確かめる。
- push は頼まれたときだけ行う。force push はせず、push 済みの履歴は書き換えない。

## 保守

- 静的解析は `qodana.yaml` で、JDK 24 を使う設定にしている。
- API の動作や場所を変えたら、`docs/` の該当するモジュールの README、詳細な Guide、ルートの `README.md`、検証のコードを更新する。
- 文書の主張は、編集の前に `src/` で確かめる。文書が実装より遅れていることがある。
