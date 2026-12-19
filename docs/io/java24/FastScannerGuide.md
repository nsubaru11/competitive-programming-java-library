# FastScanner と InteractiveScanner（Java 24）

[← Fast Input/Output (FastIO24)](./README.md) · [入力の共通 API と利用条件](../ScannerGuide.md)

## 実装と依存関係

両クラスは `VarHandle` で入力バッファから複数のバイトをまとめて読みます。`nextSortedInt`・`nextSortedLong`・`nextSortedChars` には [`Sorter.sort`](../../sort/Sorter.md)、`nextSortedDouble`・`nextSortedStrings` には `Arrays.sort` を使います。

## ソースと利用例

- [FastScanner](../../../src/lib/io/FastScanner.java) · [FastScannerExample.java](../../../test/example/io/FastScannerExample.java)
- [InteractiveScanner](../../../src/lib/io/InteractiveScanner.java) · [InteractiveScannerExample.java](../../../test/example/io/InteractiveScannerExample.java)

## 実装履歴

| バージョン番号     | 年月日     | 詳細                                                                                                                                                                        |
|--------------------|------------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2025-04-07 | 初期バージョンとしてファイルを新規作成しました。                                                                                                                            |
| **バージョン 1.1** | 2025-06-09 | `nextStringBuilder` や `nextLine` 内の変数宣言を `final` に統一するなどのリファクタリングを行いました。                                                                     |
| **バージョン 1.2** | 2025-06-09 | `nextLine` メソッドの改行文字処理を改善しました。                                                                                                                           |
| **バージョン 1.3** | 2025-06-25 | `nextDouble` の小数構築処理を、ループ内の浮動小数点演算を削減する方式に変更しました。                                                                                       |
| **バージョン 2.0** | 2025-09-22 | `hasNext` / `peek` を追加し、EOF ハンドリングと数値解析ロジックを改善しました。                                                                                             |
| **バージョン 3.0** | 2025-11-11 | `FastIO24` として Java 24 向けの `VarHandle` 最適化を導入しました。                                                                                                         |
| **バージョン 4.0** | 2026-02-15 | `ContestScanner` と `CompressedFastScanner` の機能を統合し、拡張入力メソッドを `FastScanner` に集約しました。                                                               |
| **バージョン 5.0** | 2026-02-18 | `nextInt0` / `nextLong0` とその配列版を追加。`next()` / `nextLine()` / `nextDouble()` の内部処理を見直し、Java 24 版の高速パスと API 説明を現状実装に合わせて整理しました。 |
| **バージョン 5.1** | 2026-03-12 | 機能の拡張とリファクタリング                                                                                                                                                |
| **バージョン 6.0** | 2026-04-18 | 一括読み込み用と、インタラクティブ用に分割し、分岐の削減および最適化                                                                                                        |
| **バージョン 7.0** | 2026-05-11 | `nextBoolean` 系 API（単一値一致・述語判定・1次元配列・2次元配列）を追加し、`InteractiveScanner` と同等の真偽値入力機能に揃えました。                                       |
| **バージョン 7.1** | 2026-08-10 | 行列・3 次元配列の `int` / `long` 向け 0-index・転置入力、`nextIntMultiset0` を追加。`nextIntMultiset` は 0-indexed の値域をそのまま読む仕様へ変更。                        |
| **バージョン 7.2** | 2026-12-11 | `nextSortedInt`・`nextSortedLong`・`nextSortedChars` の整列を `Sorter.sort` に変更しました。                                                                                |
| **バージョン 7.3** | 2026-12-19 | `nextCharMultiset` の閉区間を `i, j` に統一                                                                                                                                 |
