# Conversions 利用ガイド

[← Conversions](./README.md) · [Conversions.java](../../../src/lib/util/Conversions.java)

非負整数と10進の文字配列・数字配列を相互に変換します。桁数を省いた数値の変換には [`DigitUtils.digits10`](../../../src/lib/util/DigitUtils.java) を使います。

## API

| 戻り値の型とメソッド                                                                                                                       | 動作                                                                    |
|--------------------------------------------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------|
| `int toInt(char[] a)`<br>`int toInt(char[] a, boolean littleEndian)`                                                                       | 文字を桁順に解釈して整数にします。                                      |
| `long toLong(char[] a)`<br>`long toLong(char[] a, boolean littleEndian)`                                                                   | 文字を桁順に解釈して長整数にします。                                    |
| `int toInt(int[] a)`<br>`int toInt(int[] a, boolean littleEndian)`                                                                         | 各要素を1桁として整数にします。                                         |
| `long toLong(int[] a)`<br>`long toLong(int[] a, boolean littleEndian)`                                                                     | 各要素を1桁として長整数にします。                                       |
| `char[] toCharArray(int n)`<br>`char[] toCharArray(int n, int length)`<br>`char[] toCharArray(int n, int length, boolean littleEndian)`    | 整数を文字配列にします。桁数を省くと必要な桁数だけ使います。            |
| `char[] toCharArray(long n)`<br>`char[] toCharArray(long n, int length)`<br>`char[] toCharArray(long n, int length, boolean littleEndian)` | 長整数を同じ規則で文字配列にします。                                    |
| `char[] toCharArray(int[] a)`<br>`char[] toCharArray(int[] a, boolean littleEndian)`                                                       | 各桁を文字にします。`littleEndian` が `true` のときは順序を反転します。 |
| `int[] toIntArray(char[] a)`<br>`int[] toIntArray(String s)`                                                                               | 順序と先頭の0を保ち、1文字ずつ桁の値に変えます。                        |

## 制約・注意事項

- 文字は `'0'`～`'9'`、数字配列の要素は0～9です。数値に変換する場合は、結果が戻り値の型に収まることを前提とします。
- 既定のビッグエンディアンでは上位桁から、`littleEndian` が `true` のリトルエンディアンでは下位桁から並べます。文字列 `00121` を文字配列にして読むと、前者は121、後者は12100です。
- 数値を指定の桁数に変換するときは、足りない上位桁を0で埋め、余分な上位桁を捨てます。121を5桁で表すと、上位桁からなら `00121`、下位桁からなら `12100` です。2桁にすると、それぞれ `21`、`12` です。

## 性能特性

読み書きする桁数を n とすると、時間は $\mathcal{O}(n)$ です。整数を返す場合の追加領域は $\mathcal{O}(1)$、配列を返す場合の出力領域は $\mathcal{O}(n)$ です。

## 利用例

[ConversionsExample.java](../../../test/example/util/ConversionsExample.java)

## 実装履歴

| 年月日     | 詳細                                                            |
|------------|-----------------------------------------------------------------|
| 2026-08-02 | 配列の文字列化を `FormatUtils` に移し、桁順を指定する変換を追加 |
| 2026-12-19 | 桁順の例と桁数指定の規則をクラスの Javadoc に集約               |
