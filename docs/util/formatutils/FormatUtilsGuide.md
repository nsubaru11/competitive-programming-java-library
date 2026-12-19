# FormatUtils 利用ガイド

[← FormatUtils](./README.md) · [FormatUtils.java](../../../src/lib/util/FormatUtils.java)

整数配列の連結、固定小数点表記への変換、整数の桁そろえを行います。Java 標準の `StringBuilder` と `java.math.RoundingMode` を使います。

## API

| 戻り値の型とメソッド                                                                                                                                                                                                                           | 動作                                                                                 |
|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------|
| `String join(int[] a)`<br>`String join(int[] a, String delimiter)`                                                                                                                                                                             | 要素の間に区切りを入れます。既定は半角空白です。                                     |
| `String join(long[] a)`<br>`String join(long[] a, String delimiter)`                                                                                                                                                                           | 長整数の配列を同じ規則で連結します。                                                 |
| `String joinLines(int[][] a)`<br>`String joinLines(int[][] a, String delimiter)`<br>`String joinLines(int[][] a, String delimiter, String lineDelimiter)`                                                                                      | 各行を連結し、最終行を含む各行の末尾に行区切りを付けます。既定は半角空白と LF です。 |
| `String joinLines(long[][] a)`<br>`String joinLines(long[][] a, String delimiter)`<br>`String joinLines(long[][] a, String delimiter, String lineDelimiter)`                                                                                   | 長整数の行列を同じ規則で連結します。                                                 |
| `String formatDouble(double x, int digits)`<br>`String formatDouble(double x, int digits, RoundingMode roundingMode)`                                                                                                                          | 小数点以下を `digits` 桁にそろえます。既定の丸め方は `HALF_UP` です。                |
| `String toPaddedString(long num, int width)`<br>`String toPaddedString(long num, int width, char padding)`<br>`String toPaddedString(long num, int width, int radix)`<br>`String toPaddedString(long num, int width, int radix, char padding)` | 最小幅 `width` まで数字の左側を埋めます。既定は10進表記、埋め文字は `0` です。       |

## 制約・注意事項

- `join` は空配列で空文字列を返します。`joinLines` は空行にも行区切りを付けます。行が1つもなければ空文字列を返します。
- `formatDouble` は有限値を対象とし、`digits` は0～18です。絶対値を10の `digits` 乗倍して丸めた結果が `long` に収まる必要があります。計算には `double` の丸め誤差が影響します。
- 既定の `HALF_UP` は中間値を絶対値の大きい側へ丸めます。`UNNECESSARY` を指定して丸めが必要になると `ArithmeticException` を投げます。
- `toPaddedString` の基数は2～36です。幅には負号も含み、負号の直後から埋めます。例えば、−12を幅5で0埋めした結果は `-0012` です。指定幅を超えた桁はすべて残します。

## 性能特性

処理する要素数と行数の合計を n、結果の文字数を L とすると、配列の連結には $\mathcal{O}(n + L)$ 時間、数値の書式化には $\mathcal{O}(L)$ 時間がかかります。結果を含む領域は $\mathcal{O}(L)$ です。

## 利用例

[FormatUtilsExample.java](../../../test/example/util/FormatUtilsExample.java)

## 実装履歴

| 年月日     | 詳細                                            |
|------------|-------------------------------------------------|
| 2026-08-02 | 数値と配列の書式化を `FormatUtils` に集約       |
| 2026-12-19 | 区切り文字、丸め、最小幅の説明を Javadoc で整理 |
