# `lib.io`

入力が最初からすべて揃っている場合は `FastScanner`、対話型問題やパイプからの入力には `InteractiveScanner` を使います。出力にはどちらも `FastPrinter` を使えます。文字は ASCII を前提とします。

## 実行環境

| 実行環境     | パッケージ        | ソース・利用例・テスト                             |
|--------------|-------------------|----------------------------------------------------|
| Java 24      | `lib.io`          | [Fast Input/Output (FastIO24)](./java24/README.md) |
| Java 17 互換 | `lib.io.compat17` | [Fast Input/Output (FastIO17)](./java17/README.md) |

クラス名と公開 API は両版で共通です。同名のクラスを使うため、実行環境に合わせて片方のパッケージを選びます。

## クラスの使い分け

| クラス                                  | 入出力の方式                                   | 既定の接続先 | 終了時の扱い                                                       |
|-----------------------------------------|------------------------------------------------|--------------|--------------------------------------------------------------------|
| [FastScanner](./ScannerGuide.md)        | 構築時に1回だけ読み込みます。                  | `System.in`  | `close()` はありません。必要に応じて呼び出し側で入力元を閉じます。 |
| [InteractiveScanner](./ScannerGuide.md) | バッファの内容を使い切ると追加で読み込みます。 | `System.in`  | `close()` は入力元を閉じます。                                     |
| [FastPrinter](./FastPrinterGuide.md)    | 出力をバッファにまとめて書き込みます。         | `System.out` | `close()` は残りを書き出し、出力先を閉じます。                     |

`InteractiveScanner` と `FastPrinter` は `AutoCloseable` を実装しています。標準入出力を後で再利用する場合は閉じずに、最後に `FastPrinter.flush()` で残りを出力します。

## 対話型問題

1. `FastPrinter` で問い合わせを出力します。
2. 応答を読む前に `flush()` で問い合わせを書き出します。出力先にもバッファがある場合は、そのストリームもフラッシュします。
3. `InteractiveScanner` で応答を読みます。

[入力の共通 API](./ScannerGuide.md) と [出力の共通 API](./FastPrinterGuide.md) に、各メソッドの引数や区切り文字、バッファの扱いをまとめています。
