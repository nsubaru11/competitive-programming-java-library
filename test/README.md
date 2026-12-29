# テスト・利用例の構成

`test/` をソースルートとし、用途ごとに配置します。配下の階層はライブラリの分野に対応させます。

| フォルダ                           | 用途                                         | 実行方式                                                    |
|------------------------------------|----------------------------------------------|-------------------------------------------------------------|
| [example](./example/README.md)     | 利用例・出力デモ                             | main を個別に実行します。標準入力を必要とする例もあります。 |
| [unit](./unit/README.md)           | 期待値や参照実装と照合するローカル検証       | JUnit Jupiter。Gradle または IntelliJ で実行します。        |
| [judge](./judge/README.md)         | オンラインジャッジの問題を解く検証プログラム | 対応する問題の入力を標準入力から与えます。                  |
| [benchmark](./benchmark/README.md) | 性能測定ドライバ・比較用実装・入力生成       | 専用の引数・入力・ランナーで実行します。                    |

## 命名・移動方針

- package は `test/` からの相対ディレクトリに一致させます。例えば `test/judge/ds/arrays/intarraydeque/Judge2.java` の package は `judge.ds.arrays.intarraydeque` です。
- オンラインジャッジ用クラスは `Judge*.java` とします。旧 Check 系の番号は維持します。作者は、解答用のリポジトリにある [Judge.java](https://github.com/nsubaru11/competitive-programming/blob/main/templates/java/Judge.java)（IDE のファイルテンプレート）を雛形に使っています。
- 利用例は1クラスにつき1ファイルとし、`test/example/<lib のパッケージ>/{ClassName}Example.java` に置きます。
- benchmark の既存の Test は、ファイル名と処理本体を維持して移動しました。ファイル名だけで用途を判定しません。
- unit の配置と命名は [unit の README](./unit/README.md) に従います。
- Judge の配置は受理済みであることを意味しません。比較用実装を内包するファイルもあり、現在の `src/lib` を直接検証するかは各ファイルで確認します。

## IntelliJ IDEA

このリポジトリを Gradle プロジェクトとして読み込みます。IDE が `build.gradle.kts` から `library`・`library.main`（`src/`）・`library.test`（`test/`）の3つのモジュールを作ります。JUnit などの依存も Gradle の設定から入ります。4つの用途別フォルダを追加のソースルートにはしません。
`build.gradle.kts` や `gradle/libs.versions.toml` を変えたら、Gradle ツールウィンドウの Reload All Gradle Projects で読み込み直します。

作者は、このリポジトリを submodule として持つ解答用のリポジトリ（[competitive-programming](https://github.com/nsubaru11/competitive-programming)）の IDE のプロジェクトから、Gradle ツールウィンドウでリンクして使っています。その構成の設定は、解答用のリポジトリの [IDE_SETUP.md](https://github.com/nsubaru11/competitive-programming/blob/main/docs/IDE_SETUP.md) にあります。

JUnit のテストはガターから1件ずつ実行できます。example・judge・benchmark の main も従来どおり個別に実行・デバッグできます。

## GitHub Actions

main への push、プルリクエスト、手動実行で、次のワークフローを独立して実行します。

- [Java tests](../.github/workflows/test.yml) は Gradle の `check` を実行します。Gradle は JDK 25 で動かし、コンパイルとテストは JDK 24 で行います。JDK 24 は更新が終わっているので、24.0.2 のファイルを配布元の GitHub から直接取り、ハッシュ値で確かめます。通常の JUnit テスト、JaCoCo レポートの生成、Java 17 互換性の検査を含みます。時間計測用の `slowTest` は実行しません。
- [Qodana](../.github/workflows/qodana_code_quality.yml) はプロジェクト全体を静的解析します。Action を更新するときは、[linter の設定](../qodana.yaml)も同じ年とリリース番号にそろえます。

### 静的解析の基準

[.qodana/baseline.sarif.json](../.qodana/baseline.sarif.json) に、確認済みの指摘を記録しています。Qodana は、ここに無い指摘だけを新しいものとして表示し、重大度が Critical のものが1件でもあれば失敗します。High 以下は表示だけで、失敗にはしません。

指摘が大きく変わったときや、Qodana のバージョンを上げたときは、次の手順で作り直します。

1. Qodana を手動実行し、成果物 `qodana-baseline` から `baseline.sarif.json` を取得します。照合に使う項目だけを残したファイルで、保存期間は7日です。
2. 新しい指摘を読みます。直す予定のものは、ファイルの `results` から除くと、直すまで新しい指摘として表示されます。
3. 公開してよい情報だけが含まれていることを確かめ、`.qodana/baseline.sarif.json` を置き換えます。

## コマンドライン

Gradle Wrapper を使うため、Gradle 本体のインストールは不要です。コンパイルとテストには Gradle の toolchain が JDK 24 を使います。`JAVA_HOME` または標準の場所に JDK 24 を用意してください。Windows では `.\gradlew.bat`、Linux では `bash ./gradlew` で以下のタスクを実行できます。

| コマンド             | 内容                                                                                  |
|----------------------|---------------------------------------------------------------------------------------|
| `./gradlew test`     | JUnit のテストを実行します。`slow` タグのテストは除きます。                           |
| `./gradlew check`    | `test` に加え、`compileCompat17` で `lib.io.compat17` の Java 17 互換性を検査します。 |
| `./gradlew build`    | コンパイル・テスト・検査をまとめて行います。                                          |
| `./gradlew slowTest` | `slow` タグのテストだけを、時間計測を歪めないよう `-ea` なしで実行します。            |

JUnit が検出するのは `@Test` などの注釈を持つクラスだけであり、example・judge・benchmark の main はテストとして実行されません。

Gradle を使わずに example などの main を実行する場合は、ライブラリを先にコンパイルし、JUnit を使わない test のソースを同じ出力先へコンパイルします。unit は JUnit の jar がないとコンパイルできないため除きます。

```powershell
javac --release 24 -encoding UTF-8 -d out (rg --files src -g '*.java')
javac --release 24 -encoding UTF-8 -cp out -d out/test (rg --files test -g '*.java' -g '!test/unit/**')

java -cp "out;out/test" example.ds.arrays.IntArray2DExample
```

Judge は入力を用意して対応する main を起動します。ベンチマークの手順は [Java 17 FastIO Benchmark](../docs/io/java17/benchmark/README.md) / [Java 24 FastIO Benchmark](../docs/io/java24/benchmark/README.md) を参照してください。

ビルド成果物をコミットしません。一時的な検証には専用の一時ディレクトリを使い、作業終了時に削除します。
