# Fast Input/Output (FastIO24)

[← `lib.io`](../README.md)

Java 24 向けの `lib.io` では、数値の読み書きに `VarHandle` を使います。 クラスの選び方やストリームを閉じるタイミングは [共通の説明](../README.md#クラスの使い分け) を参照してください。

## クラス一覧

| クラス                          | 用途             | 共通ガイド                     | ソース                                                            | 利用例                                                             | テスト                                                                                                       |
|---------------------------------|------------------|--------------------------------|-------------------------------------------------------------------|--------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------|
| `FastScanner`（Java 24）        | 一括入力         | [入力](../ScannerGuide.md)     | [FastScanner](../../../src/lib/io/FastScanner.java)               | [Example](../../../test/example/io/FastScannerExample.java)        | [Unit](../../../test/unit/io/FastScannerTest.java) · [Bench1](../../../test/benchmark/io/bench24/Test1.java) |
| `InteractiveScanner`（Java 24） | 逐次入力         | [入力](../ScannerGuide.md)     | [InteractiveScanner](../../../src/lib/io/InteractiveScanner.java) | [Example](../../../test/example/io/InteractiveScannerExample.java) | [Unit](../../../test/unit/io/InteractiveScannerTest.java)                                                    |
| `FastPrinter`（Java 24）        | バッファ付き出力 | [出力](../FastPrinterGuide.md) | [FastPrinter](../../../src/lib/io/FastPrinter.java)               | [Example](../../../test/example/io/FastPrinterExample.java)        | [Unit](../../../test/unit/io/FastPrinterTest.java) · [Bench1](../../../test/benchmark/io/bench24/Test1.java) |

## 実装と履歴

- [FastScanner と InteractiveScanner](./FastScannerGuide.md)
- [FastPrinter](./FastPrinterGuide.md)
- [ベンチマーク](./benchmark/README.md)
