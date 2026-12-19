# FastScanner と InteractiveScanner の使い方

[← `lib.io`](./README.md) · [Java 24 の実装と履歴](./java24/FastScannerGuide.md) · [Java 17 互換の実装と履歴](./java17/FastScannerGuide.md)

どちらのクラスも同じ読み取りメソッドを使えます。違いは入力を取り込むタイミング、バッファのサイズ指定、入力元を閉じる操作です。

[トークンと行](#トークンと行) · [配列と添字](#配列と添字) · [行列と3次元配列](#行列と3次元配列) · [整列・累積和・逆写像](#整列累積和逆写像) · [コレクションと出現回数](#コレクションと出現回数)

## 入力元とバッファ

**FastScanner** はコンストラクタで `in.available() + 64` バイトを確保し、`read` を1回だけ呼びます。読み取れた範囲だけが対象です。入力が後から届く場合や、1回で全量を読める保証がない場合は `InteractiveScanner` を使ってください。

| 宣言                          | 動作                           |
|-------------------------------|--------------------------------|
| `FastScanner()`               | 標準入力を読み込みます。       |
| `FastScanner(InputStream in)` | 指定した入力元を読み込みます。 |

**InteractiveScanner** は必要に応じて読み足します。既定のバッファは 1 MiB です。サイズを指定する場合は正のバイト数を渡します。

| 宣言                                                 | 動作                                   |
|------------------------------------------------------|----------------------------------------|
| `InteractiveScanner()`                               | 標準入力を使います。                   |
| `InteractiveScanner(InputStream in)`                 | 指定した入力元を使います。             |
| `InteractiveScanner(int bufferSize)`                 | 標準入力でバッファサイズを指定します。 |
| `InteractiveScanner(InputStream in, int bufferSize)` | 入力元とバッファサイズを指定します。   |
| `void close()`                                       | 入力元を閉じます。                     |

## トークンと行

ASCII 入力を前提とし、トークンの先頭では文字コードが32以下の文字を読み飛ばします。必要な個数の値が残っていることを前提に読み取ります。`hasNext()` は空白を消費するので、空行や行頭の空白を残す場合はそのまま `nextLine()` を使います。

| 宣言                                                                                                                      | 動作                                                                                        |
|---------------------------------------------------------------------------------------------------------------------------|---------------------------------------------------------------------------------------------|
| `boolean hasNext()`                                                                                                       | 次のトークンがあれば `true` を返します。逐次入力では読み込みを待つことがあります。          |
| `boolean nextBoolean()`                                                                                                   | `true` / `false` を読みます。先頭が `t` または `T` なら4文字、それ以外は5文字を消費します。 |
| `boolean nextBoolean(char c)`<br>`boolean nextBoolean(int i)`<br>`boolean nextBoolean(long l)`                            | 文字・整数・長整数を1つ読み、指定した値と比較します。                                       |
| `boolean nextBoolean(CharPredicate p)`<br>`boolean nextBoolean(IntPredicate p)`<br>`boolean nextBoolean(LongPredicate p)` | 読み取った値を述語で判定します。                                                            |
| `char nextChar()`                                                                                                         | 次の非空白文字を1文字読みます。                                                             |
| `int nextInt()`<br>`long nextLong()`                                                                                      | 10進整数を読みます。                                                                        |
| `double nextDouble()`                                                                                                     | 整数部を持つ10進数を読みます。指数表記には対応しません。                                    |
| `String next()`<br>`StringBuilder nextStringBuilder()`                                                                    | 次のトークンを文字列として読みます。                                                        |
| `String nextLine()`                                                                                                       | 現在位置から行末までを返します。改行は結果に含めず、CRLF はまとめて消費します。             |
| `BigInteger nextBigInteger()`<br>`BigDecimal nextBigDecimal()`                                                            | 次のトークンから多倍長の整数・小数を作ります。                                              |

`CharPredicate` は各クラスの入れ子の関数型インターフェースで、メソッドは `boolean test(char value)` です。`IntPredicate` と `LongPredicate` は `java.util.function` の型です。

`nextLine()` は先頭の空白を読み飛ばしません。トークンを読んだ直後は、区切り文字の消費状況によって空文字列を返すことがあります。`FastScanner` は入力末尾で空文字列を返します。`InteractiveScanner` は行の読み始めに入力を補充できないと `NoSuchElementException` を投げます。

## 配列と添字

| 宣言                                                                                                                                                 | 動作                                                                        |
|------------------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------|
| `boolean[] nextBoolean(int n, char c)`<br>`boolean[] nextBoolean(int n, int i)`<br>`boolean[] nextBoolean(int n, long l)`                            | `n` 個の値を指定値と比較します。                                            |
| `boolean[] nextBoolean(int n, CharPredicate p)`<br>`boolean[] nextBoolean(int n, IntPredicate p)`<br>`boolean[] nextBoolean(int n, LongPredicate p)` | `n` 個の値を述語で判定します。                                              |
| `int[] nextInt(int n)`<br>`long[] nextLong(int n)`<br>`double[] nextDouble(int n)`                                                                   | 数値を `n` 個読みます。                                                     |
| `int nextInt0()`<br>`long nextLong0()`                                                                                                               | 整数を1つ読み、1を引きます。                                                |
| `int[] nextInt0(int n)`<br>`long[] nextLong0(int n)`                                                                                                 | `n` 個の整数を読み、各要素から1を引きます。                                 |
| `char[] nextChars()`                                                                                                                                 | 次のトークン全体を文字配列にします。                                        |
| `char[] nextChars(int n)`                                                                                                                            | 空白を飛ばしながら `n` 文字を読みます。複数のトークンにまたがって読めます。 |
| `String[] nextStrings(int n)`                                                                                                                        | トークンを `n` 個読みます。                                                 |

## 行列と3次元配列

行列は `h` 行 `w` 列の入力を行ごとに読みます。`Inv` は転置した `w` 行 `h` 列の配列を返します。末尾に `0` が付くメソッドは各要素から1を引きます。

| 宣言                                                                                                                                                                                     | 動作                                                                             |
|------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|----------------------------------------------------------------------------------|
| `boolean[][] nextBooleanMat(int h, int w, char c)`<br>`boolean[][] nextBooleanMat(int h, int w, int i)`<br>`boolean[][] nextBooleanMat(int h, int w, long l)`                            | 各要素を指定値と比較します。                                                     |
| `boolean[][] nextBooleanMat(int h, int w, CharPredicate p)`<br>`boolean[][] nextBooleanMat(int h, int w, IntPredicate p)`<br>`boolean[][] nextBooleanMat(int h, int w, LongPredicate p)` | 各要素を述語で判定します。                                                       |
| `int[][] nextIntMat(int h, int w)`<br>`int[][] nextIntMat0(int h, int w)`                                                                                                                | 整数の行列を読みます。                                                           |
| `int[][] nextIntMatInv(int h, int w)`<br>`int[][] nextIntMatInv0(int h, int w)`                                                                                                          | 整数の行列を転置します。                                                         |
| `long[][] nextLongMat(int h, int w)`<br>`long[][] nextLongMat0(int h, int w)`                                                                                                            | 長整数の行列を読みます。                                                         |
| `long[][] nextLongMatInv(int h, int w)`<br>`long[][] nextLongMatInv0(int h, int w)`                                                                                                      | 長整数の行列を転置します。                                                       |
| `double[][] nextDoubleMat(int h, int w)`                                                                                                                                                 | 小数の行列を読みます。                                                           |
| `char[][] nextCharMat(int n)`                                                                                                                                                            | トークンを `n` 個読み、各トークンを1行にします。行の長さは異なっても構いません。 |
| `char[][] nextCharMat(int h, int w)`                                                                                                                                                     | 非空白文字を各行 `w` 文字ずつ読みます。                                          |
| `String[][] nextStringMat(int h, int w)`                                                                                                                                                 | 各要素を1トークンとして読みます。                                                |
| `int[][][] nextInt3D(int x, int y, int z)`<br>`int[][][] nextInt3D0(int x, int y, int z)`                                                                                                | 整数を `x × y × z` 個読み、最後の添字から順に進めます。                          |
| `long[][][] nextLong3D(int x, int y, int z)`<br>`long[][][] nextLong3D0(int x, int y, int z)`                                                                                            | 長整数を同じ順に読みます。                                                       |

## 整列・累積和・逆写像

| 宣言                                                                                                     | 動作                                                                                                  |
|----------------------------------------------------------------------------------------------------------|-------------------------------------------------------------------------------------------------------|
| `int[] nextSortedInt(int n)`<br>`long[] nextSortedLong(int n)`<br>`double[] nextSortedDouble(int n)`     | 数値を `n` 個読み、昇順に並べます。                                                                   |
| `char[] nextSortedChars()`<br>`char[] nextSortedChars(int n)`                                            | 1トークンまたは非空白文字 `n` 個を読み、文字を昇順に並べます。                                        |
| `String[] nextSortedStrings(int n)`                                                                      | `n` 個の文字列を辞書順に並べます。                                                                    |
| `int[] nextIntPrefixSum(int n)`<br>`long[] nextLongPrefixSum(int n)`                                     | 正の `n` に対して長さ `n` の配列を返します。添字 `i` の値は先頭から `i` 番目までの和です（0始まり）。 |
| `int[][] nextIntPrefixSum(int h, int w)`<br>`long[][] nextLongPrefixSum(int h, int w)`                   | 先頭の行と列をゼロにした `(h + 1) × (w + 1)` の累積和を返します。                                     |
| `int[][][] nextIntPrefixSum(int x, int y, int z)`<br>`long[][][] nextLongPrefixSum(int x, int y, int z)` | 各軸の先頭にゼロの面を追加した `(x + 1) × (y + 1) × (z + 1)` の累積和を返します。                     |
| `int[] nextIntInverseMapping(int n)`                                                                     | 1から `n` の順列を読み、0始まりの位置 `i` に値 `v` があれば `res[v - 1] = i` とします。               |

## コレクションと出現回数

`AL` は入力順を保ちます。`HS` と `TS` は重複を除き、`TS` は値の昇順で列挙できます。`HM` と `TM` は値ごとの出現回数を保持し、`TM` はキーの昇順で列挙できます。

| 宣言                                                                                                                                        | 動作                                                                              |
|---------------------------------------------------------------------------------------------------------------------------------------------|-----------------------------------------------------------------------------------|
| `ArrayList<Integer> nextIntAL(int n)`<br>`HashSet<Integer> nextIntHS(int n)`<br>`TreeSet<Integer> nextIntTS(int n)`                         | 整数を `n` 個読みます。                                                           |
| `ArrayList<Long> nextLongAL(int n)`<br>`HashSet<Long> nextLongHS(int n)`<br>`TreeSet<Long> nextLongTS(int n)`                               | 長整数を `n` 個読みます。                                                         |
| `ArrayList<Character> nextCharacterAL(int n)`<br>`HashSet<Character> nextCharacterHS(int n)`<br>`TreeSet<Character> nextCharacterTS(int n)` | 非空白文字を `n` 個読みます。                                                     |
| `ArrayList<String> nextStringAL(int n)`<br>`HashSet<String> nextStringHS(int n)`<br>`TreeSet<String> nextStringTS(int n)`                   | 文字列を `n` 個読みます。                                                         |
| `HashMap<Integer, Integer> nextIntMultisetHM(int n)`<br>`TreeMap<Integer, Integer> nextIntMultisetTM(int n)`                                | 整数の出現回数を数えます。                                                        |
| `HashMap<Long, Integer> nextLongMultisetHM(int n)`<br>`TreeMap<Long, Integer> nextLongMultisetTM(int n)`                                    | 長整数の出現回数を数えます。                                                      |
| `HashMap<Character, Integer> nextCharMultisetHM(int n)`<br>`TreeMap<Character, Integer> nextCharMultisetTM(int n)`                          | 非空白文字の出現回数を数えます。                                                  |
| `HashMap<String, Integer> nextStringMultisetHM(int n)`<br>`TreeMap<String, Integer> nextStringMultisetTM(int n)`                            | 文字列の出現回数を数えます。                                                      |
| `int[] nextIntMultiset(int n, int m)`                                                                                                       | `[0, m)` の整数を `n` 個読み、値を添字にして数えます。                            |
| `int[] nextIntMultiset0(int n, int m)`                                                                                                      | `[1, m]` の整数を `n` 個読み、値から1を引いた添字に数えます。                     |
| `int[] nextUpperCharMultiset(int n)`<br>`int[] nextLowerCharMultiset(int n)`                                                                | 英大文字または英小文字を `n` 個読み、アルファベット順の頻度表を返します。         |
| `int[] nextCharMultiset(int n, char i, char j)`                                                                                             | 閉区間 `[i, j]` の文字を `n` 個読み、文字 `c` の回数を添字 `c - i` に格納します。 |

## 性能特性

入力のバイト数を `B`、逐次入力のバッファサイズを `S` とします。通常の数値と文字列の読み取り時間は、読み飛ばした空白を含むバイト数に比例します。整列、多倍長数の変換、コレクションへの挿入には各処理の時間もかかります。

入力バッファは、全入力を一括で読む場合は $\mathcal{O}(B)$、逐次入力では $\mathcal{O}(S)$ です。これに加えて、読み取った行や配列などの領域が必要です。

## 利用例

- Java 24 版の [FastScannerExample.java](../../test/example/io/FastScannerExample.java) と [InteractiveScannerExample.java](../../test/example/io/InteractiveScannerExample.java)
- Java 17 互換版の [FastScannerExample.java](../../test/example/io/compat17/FastScannerExample.java) と [InteractiveScannerExample.java](../../test/example/io/compat17/InteractiveScannerExample.java)
