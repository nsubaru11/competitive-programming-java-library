# FastPrinter の使い方

[← `lib.io`](./README.md) · [Java 24 の実装と履歴](./java24/FastPrinterGuide.md) · [Java 17 互換の実装と履歴](./java17/FastPrinterGuide.md)

`FastPrinter` は出力をバイト配列にため、まとめて `OutputStream` に書き込みます。文字と文字列は ASCII が前提です。出力メソッドは自身を返すので、続けて呼び出せます。

[単一の値と書式指定](#単一の値と書式指定) · [整数の組と小数の桁数](#整数の組と小数の桁数) · [1次元配列](#1次元配列) · [行列](#行列) · [文字配列](#文字配列) · [Iterable](#iterable) · [繰り返しと逆順](#繰り返しと逆順)

## 出力先とバッファ

既定の出力先は `System.out`、初期容量は 1 MiB、`autoFlush` は `false` です。容量を指定すると、64 バイト以上で指定値を満たす最小の2のべき乗に切り上げます。

| 宣言                                                                                                                                                      | 動作                                                   |
|-----------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------|
| `FastPrinter()`                                                                                                                                           | 既定の設定を使います。                                 |
| `FastPrinter(OutputStream out)`<br>`FastPrinter(int bufferSize)`<br>`FastPrinter(boolean autoFlush)`                                                      | 出力先、初期容量、自動書き出しのいずれかを指定します。 |
| `FastPrinter(OutputStream out, boolean autoFlush)`<br>`FastPrinter(int bufferSize, boolean autoFlush)`<br>`FastPrinter(OutputStream out, int bufferSize)` | 3項目のうち2つを指定します。                           |
| `FastPrinter(OutputStream out, int bufferSize, boolean autoFlush)`                                                                                        | 3項目をすべて指定します。                              |
| `void close()`                                                                                                                                            | 残りを書き出してから出力先を閉じます。                 |
| `void flush()`                                                                                                                                            | 内部バッファの内容を出力先に書き込みます。             |

容量が不足すると、自動書き出しの設定にかかわらず内部バッファを書き出します。それでも1回の書き込みに必要な容量を確保できない場合はバッファを拡張します。

`autoFlush` を有効にすると、出力時に内部バッファを書き出します。無効の場合は最後に `flush()` または `close()` を呼んでください。`flush()` は出力先の `write` を呼びます。別のバッファ付きストリームを渡した場合、そのストリームの `flush()` は必要に応じて呼び出し側で実行します。

## 単一の値と書式指定

`println` は末尾に LF を付けます。`boolean` は `Yes` または `No`、`byte` はそのまま1バイトで出力します。バイトの数値を10進表記で出力するときは `int` に変換して渡します。

| 宣言                                                                                                                      | 動作                                                      |
|---------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------|
| `FastPrinter println()`                                                                                                   | 改行だけを出力します。                                    |
| `FastPrinter println(boolean b)`<br>`FastPrinter println(byte b)`<br>`FastPrinter println(char c)`                        | 真偽値・バイト・文字を出力して改行します。                |
| `FastPrinter println(int i)`<br>`FastPrinter println(long l)`<br>`FastPrinter println(double d)`                          | 数値を出力して改行します。                                |
| `FastPrinter println(BigInteger bi)`<br>`FastPrinter println(BigDecimal bd)`                                              | 多倍長数を出力して改行します。                            |
| `FastPrinter println(String s)`<br>`FastPrinter println(StringBuilder s)`<br>`FastPrinter println(Object o)`              | 文字列やオブジェクトを出力して改行します。                |
| `FastPrinter print(boolean b)`<br>`FastPrinter print(byte b)`<br>`FastPrinter print(char c)`                              | 真偽値・バイト・文字を出力します。                        |
| `FastPrinter print(int i)`<br>`FastPrinter print(long l)`<br>`FastPrinter print(double d)`                                | 数値を出力します。小数には `Double.toString` を使います。 |
| `FastPrinter print(BigInteger bi)`<br>`FastPrinter print(BigDecimal bd)`                                                  | 多倍長数を出力します。                                    |
| `FastPrinter print(String s)`<br>`FastPrinter print(StringBuilder s)`<br>`FastPrinter print(Object o)`                    | 文字列やオブジェクトを出力します。                        |
| `FastPrinter printf(String format, Object... args)`<br>`FastPrinter printf(Locale locale, String format, Object... args)` | `String.format` の結果を出力します。                      |

## 整数の組と小数の桁数

| 宣言                                                                                                                                                         | 動作                                         |
|--------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------|
| `FastPrinter println(int a, int b)`<br>`FastPrinter println(int a, long b)`<br>`FastPrinter println(long a, int b)`<br>`FastPrinter println(long a, long b)` | 2つの整数を1行に1つずつ出力します。          |
| `FastPrinter println(long a, long b, char delimiter)`                                                                                                        | 指定した文字で区切り、末尾に改行を付けます。 |
| `FastPrinter print(int a, int b)`<br>`FastPrinter print(int a, long b)`<br>`FastPrinter print(long a, int b)`<br>`FastPrinter print(long a, long b)`         | 2つの整数を空白で区切ります。                |
| `FastPrinter print(long a, long b, char delimiter)`                                                                                                          | 指定した文字で区切ります。                   |
| `FastPrinter println(double d, int n)`<br>`FastPrinter print(double d, int n)`                                                                               | 小数点以下の桁数を指定します。               |

桁数 `n` が正なら小数部を最大18桁まで出力します。小数部に10のべき乗を掛けて整数に変換するため、切り捨てや浮動小数点の誤差が結果に影響します。`n` が0以下の場合は `Math.round` で整数に丸めます。

## 1次元配列

`l` と `r` は半開区間 `[l, r)` を指定します。`delimiter` は要素間に入れる文字です。連続した文字列として出力する場合は [printChars](#文字配列) を使います。

| 宣言                                                                                                                                                                                                                                                                                                                                                                                                              | 動作                                                   |
|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------------|
| `FastPrinter println(boolean[] a)`<br>`FastPrinter println(char[] a)`<br>`FastPrinter println(int[] a)`<br>`FastPrinter println(long[] a)`<br>`FastPrinter println(double[] a)`<br>`FastPrinter println(String[] a)`                                                                                                                                                                                              | 要素ごとに改行します。                                 |
| `FastPrinter println(Object... a)`                                                                                                                                                                                                                                                                                                                                                                                | 引数ごとに改行します。                                 |
| `FastPrinter println(boolean[] a, char delimiter)`<br>`FastPrinter println(char[] a, char delimiter)`<br>`FastPrinter println(int[] a, char delimiter)`<br>`FastPrinter println(long[] a, char delimiter)`<br>`FastPrinter println(double[] a, char delimiter)`<br>`FastPrinter println(String[] a, char delimiter)`                                                                                              | 指定した文字で区切り、末尾に改行を付けます。           |
| `FastPrinter println(boolean[] a, int l, int r)`<br>`FastPrinter println(char[] a, int l, int r)`<br>`FastPrinter println(int[] a, int l, int r)`<br>`FastPrinter println(long[] a, int l, int r)`<br>`FastPrinter println(double[] a, int l, int r)`<br>`FastPrinter println(String[] a, int l, int r)`                                                                                                          | 指定範囲を1要素ずつ改行して出力します。                |
| `FastPrinter println(boolean[] a, int l, int r, char delimiter)`<br>`FastPrinter println(char[] a, int l, int r, char delimiter)`<br>`FastPrinter println(int[] a, int l, int r, char delimiter)`<br>`FastPrinter println(long[] a, int l, int r, char delimiter)`<br>`FastPrinter println(double[] a, int l, int r, char delimiter)`<br>`FastPrinter println(String[] a, int l, int r, char delimiter)`          | 指定範囲を指定した文字で区切り、末尾に改行を付けます。 |
| `FastPrinter print(boolean[] a)`<br>`FastPrinter print(char[] a)`<br>`FastPrinter print(int[] a)`<br>`FastPrinter print(long[] a)`<br>`FastPrinter print(double[] a)`<br>`FastPrinter print(String[] a)`                                                                                                                                                                                                          | 空白で区切ります。                                     |
| `FastPrinter print(Object... a)`                                                                                                                                                                                                                                                                                                                                                                                  | 引数を空白で区切ります。                               |
| `FastPrinter print(boolean[] a, char delimiter)`<br>`FastPrinter print(char[] a, char delimiter)`<br>`FastPrinter print(int[] a, char delimiter)`<br>`FastPrinter print(long[] a, char delimiter)`<br>`FastPrinter print(double[] a, char delimiter)`<br>`FastPrinter print(String[] a, char delimiter)`                                                                                                          | 指定した文字で区切ります。                             |
| `FastPrinter print(boolean[] a, int l, int r)`<br>`FastPrinter print(char[] a, int l, int r)`<br>`FastPrinter print(int[] a, int l, int r)`<br>`FastPrinter print(long[] a, int l, int r)`<br>`FastPrinter print(double[] a, int l, int r)`<br>`FastPrinter print(String[] a, int l, int r)`                                                                                                                      | 指定範囲を空白で区切ります。                           |
| `FastPrinter print(boolean[] a, int l, int r, char delimiter)`<br>`FastPrinter print(char[] a, int l, int r, char delimiter)`<br>`FastPrinter print(int[] a, int l, int r, char delimiter)`<br>`FastPrinter print(long[] a, int l, int r, char delimiter)`<br>`FastPrinter print(double[] a, int l, int r, char delimiter)`<br>`FastPrinter print(String[] a, int l, int r, char delimiter)`                      | 指定範囲を指定した文字で区切ります。                   |
| `<T> FastPrinter println(boolean[] a, Function<Boolean, T> function)`<br>`<T> FastPrinter println(char[] a, IntFunction<T> function)`<br>`<T> FastPrinter println(int[] a, IntFunction<T> function)`<br>`<T> FastPrinter println(long[] a, LongFunction<T> function)`<br>`<T> FastPrinter println(double[] a, DoubleFunction<T> function)`<br>`<T> FastPrinter println(String[] a, Function<String, T> function)` | 各要素を変換し、要素ごとに改行します。                 |
| `<T> FastPrinter print(boolean[] a, Function<Boolean, T> function)`<br>`<T> FastPrinter print(char[] a, IntFunction<T> function)`<br>`<T> FastPrinter print(int[] a, IntFunction<T> function)`<br>`<T> FastPrinter print(long[] a, LongFunction<T> function)`<br>`<T> FastPrinter print(double[] a, DoubleFunction<T> function)`<br>`<T> FastPrinter print(String[] a, Function<String, T> function)`             | 各要素を変換し、空白で区切ります。                     |

## 行列

| 宣言                                                                                                                                                                                                                                                                                                                                                                                                                          | 動作                                             |
|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|--------------------------------------------------|
| `FastPrinter println(boolean[][] a)`<br>`FastPrinter println(char[][] a)`<br>`FastPrinter println(int[][] a)`<br>`FastPrinter println(long[][] a)`<br>`FastPrinter println(double[][] a)`<br>`FastPrinter println(String[][] a)`<br>`FastPrinter println(Object[][] a)`                                                                                                                                                       | 各行を空白区切りで出力し、行末に改行を付けます。 |
| `FastPrinter println(boolean[][] a, char delimiter)`<br>`FastPrinter println(char[][] a, char delimiter)`<br>`FastPrinter println(int[][] a, char delimiter)`<br>`FastPrinter println(long[][] a, char delimiter)`<br>`FastPrinter println(double[][] a, char delimiter)`<br>`FastPrinter println(String[][] a, char delimiter)`<br>`FastPrinter println(Object[][] a, char delimiter)`                                       | 各行の要素を指定した文字で区切ります。           |
| `<T> FastPrinter println(boolean[][] a, Function<Boolean, T> function)`<br>`<T> FastPrinter println(char[][] a, IntFunction<T> function)`<br>`<T> FastPrinter println(int[][] a, IntFunction<T> function)`<br>`<T> FastPrinter println(long[][] a, LongFunction<T> function)`<br>`<T> FastPrinter println(double[][] a, DoubleFunction<T> function)`<br>`<T> FastPrinter println(String[][] a, Function<String, T> function)` | 各要素を変換し、各行を空白区切りで出力します。   |

## 文字配列

| 宣言                                                                                                    | 動作                                               |
|---------------------------------------------------------------------------------------------------------|----------------------------------------------------|
| `FastPrinter printChars(char[] a)`<br>`FastPrinter printChars(char[] a, int l, int r)`                  | 全体または指定範囲の文字を区切りなしで出力します。 |
| `FastPrinter printChars(char[] a, IntUnaryOperator function)`                                           | 各文字を変換して続けて出力します。                 |
| `FastPrinter printChars(char[][] a)`<br>`FastPrinter printChars(char[][] a, IntUnaryOperator function)` | 各行を区切りなしで出力し、行末に改行を付けます。   |

## Iterable

| 宣言                                                                                                                                                               | 動作                                                                       |
|--------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------|
| `<T> FastPrinter println(Iterable<T> iter)`<br>`<T> FastPrinter println(Iterable<T> iter, char delimiter)`                                                         | 既定では改行で区切ります。区切り文字を指定した場合も末尾に改行を付けます。 |
| `<T> FastPrinter print(Iterable<T> iter)`<br>`<T> FastPrinter print(Iterable<T> iter, char delimiter)`                                                             | 空白または指定した文字で区切ります。                                       |
| `<T, U> FastPrinter println(Iterable<T> iter, Function<T, U> function)`<br>`<T, U> FastPrinter println(Iterable<T> iter, Function<T, U> function, char delimiter)` | 各要素を変換して区切り、末尾に改行を付けます。既定の区切りは改行です。     |
| `<T, U> FastPrinter print(Iterable<T> iter, Function<T, U> function)`<br>`<T, U> FastPrinter print(Iterable<T> iter, Function<T, U> function, char delimiter)`     | 各要素を変換し、空白または指定した文字で区切ります。                       |

## 繰り返しと逆順

| 宣言                                                                                                                                                                                                                                                                                                       | 動作                                                |
|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------|
| `FastPrinter printRepeat(char c, int cnt)`<br>`FastPrinter printRepeat(String s, int cnt)`                                                                                                                                                                                                                 | 文字または文字列を `cnt` 回続けて出力します。       |
| `FastPrinter printlnRepeat(char c, int cnt)`<br>`FastPrinter printlnRepeat(String s, int cnt)`                                                                                                                                                                                                             | 文字または文字列に改行を付けて `cnt` 回出力します。 |
| `FastPrinter printlnReverse(boolean[] a)`<br>`FastPrinter printlnReverse(char[] a)`<br>`FastPrinter printlnReverse(int[] a)`<br>`FastPrinter printlnReverse(long[] a)`<br>`FastPrinter printlnReverse(double[] a)`<br>`FastPrinter printlnReverse(String[] a)`<br>`FastPrinter printlnReverse(Object[] a)` | 配列を末尾から順に出力し、要素ごとに改行します。    |
| `FastPrinter printReverse(boolean[] a)`<br>`FastPrinter printReverse(char[] a)`<br>`FastPrinter printReverse(int[] a)`<br>`FastPrinter printReverse(long[] a)`<br>`FastPrinter printReverse(double[] a)`<br>`FastPrinter printReverse(String[] a)`<br>`FastPrinter printReverse(Object[] a)`               | 配列を末尾から順に空白区切りで出力します。          |

## 性能特性

出力する要素数を `n`、出力バイト数を `B`、拡張後のバッファ容量を `S` とします。プリミティブ配列の走査と書き込みは $\mathcal{O}(n + B)$ 時間で、内部バッファは $\mathcal{O}(S)$ の領域を使います。変換関数や `String.format` を使う場合は、その処理時間と一時領域も必要です。

## 利用例

- Java 24 版の [FastPrinterExample.java](../../test/example/io/FastPrinterExample.java)
- Java 17 互換版の [FastPrinterExample.java](../../test/example/io/compat17/FastPrinterExample.java)
