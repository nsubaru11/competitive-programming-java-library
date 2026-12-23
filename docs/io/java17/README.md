# Fast Input/Output (FastIO17)

[← `lib.io`](../README.md)

Java 17 互換の `lib.io.compat17` では、数値の読み書きに `sun.misc.Unsafe` を使います。 クラスの選び方やストリームを閉じるタイミングは [共通の説明](../README.md#クラスの使い分け) を参照してください。

## クラス一覧

| クラス                          | 用途             | 共通ガイド                     | ソース                                                                     | 利用例                                                                      | テスト                                                                                                              |
|---------------------------------|------------------|--------------------------------|----------------------------------------------------------------------------|-----------------------------------------------------------------------------|---------------------------------------------------------------------------------------------------------------------|
| `FastScanner`（Java 17）        | 一括入力         | [入力](../ScannerGuide.md)     | [FastScanner](../../../src/lib/io/compat17/FastScanner.java)               | [Example](../../../test/example/io/compat17/FastScannerExample.java)        | [Unit](../../../test/unit/io/compat17/FastScannerTest.java) · [Judge0](../../../test/judge/io/compat17/Judge0.java) |
| `InteractiveScanner`（Java 17） | 逐次入力         | [入力](../ScannerGuide.md)     | [InteractiveScanner](../../../src/lib/io/compat17/InteractiveScanner.java) | [Example](../../../test/example/io/compat17/InteractiveScannerExample.java) | [Unit](../../../test/unit/io/compat17/InteractiveScannerTest.java)                                                  |
| `FastPrinter`（Java 17）        | バッファ付き出力 | [出力](../FastPrinterGuide.md) | [FastPrinter](../../../src/lib/io/compat17/FastPrinter.java)               | [Example](../../../test/example/io/compat17/FastPrinterExample.java)        | [Unit](../../../test/unit/io/compat17/FastPrinterTest.java) · [Judge0](../../../test/judge/io/compat17/Judge0.java) |

## 実装と履歴

- [FastScanner と InteractiveScanner](./FastScannerGuide.md)
- [FastPrinter](./FastPrinterGuide.md)
- [ベンチマーク](./benchmark/README.md)
