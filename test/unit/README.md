# ローカル検証

`lib` の公開 API を JUnit Jupiter で検査します。実行方法は [テスト・利用例の構成](../README.md#コマンドライン) を参照してください。作者は、解答用のリポジトリにある [Test.java](https://github.com/nsubaru11/competitive-programming/blob/main/templates/java/Test.java) を雛形に使っています。[ds/fenwick](./ds/fenwick) が以下の構成の見本です。

## 配置と命名

- `lib` の package に対応するフォルダへ置きます。例えば `lib.ds.map` のテストは `test/unit/ds/map/` に置き、package は `unit.ds.map` とします。
- `lib` の1クラスに対してテストも1クラス・1ファイルとし、クラス名は `<対象>Test` とします。例: `IntBITTest`。既存の `PriorityQueueTest` のように、Guide の単位で型別クラスをまとめたものもあります。
- クラス名を `Test` にしません。`@Test` が自分自身のクラスを指してコンパイルエラーになります。
- テストはバンドル対象外のため、`import static org.junit.jupiter.api.Assertions.*;` を使っても構いません。

| ファイル                   | 内容                                                                               |
|----------------------------|------------------------------------------------------------------------------------|
| `<対象>Test.java`          | 対象クラスのテスト。型別クラスでは契約テストを継承し、その型だけの性質を加えます。 |
| `<種類>Contract.java`      | 型別クラス（generic・`int`・`long`）に共通する振る舞いのテスト。抽象クラス         |
| `Naive.java`               | モジュールの愚直解。照合に使います。                                               |
| `support/RandomOperations` | 愚直解との照合で、操作をランダムに選んで実行する共通の仕組み                       |

## テストクラスの構成

テストクラスの中は、`@Nested` の内部クラスで API のグループに分けます。グループと並び順は [メソッドの並び順](../../docs/dev/MEMBER_ORDER.md)に合わせ、該当するメソッドがないグループは作りません。IntelliJ IDEA のテスト結果がこのグループのツリーで表示され、テストのないメソッドを見つけやすくなります。

| `@Nested` クラス | 対象                                                         |
|------------------|--------------------------------------------------------------|
| `Construction`   | コンストラクタ、コピーの独立性                               |
| `State`          | `size`・`isEmpty` などの状態                                 |
| `Access`         | `get` などの読み取り                                         |
| `Updates`        | `set`・`add`・`multiply`・`affine`・`apply` などの要素の更新 |
| `Bulk`           | `fill`・`setAll`・`clear`                                    |
| `Aggregation`    | `sum`・`query` などの集計                                    |
| `Search`         | `lowerBound`・`upperBound` などの探索                        |
| `Transformation` | `swap`・`reverse` などの変形                                 |
| `Conversion`     | `toArray`・`iterator`・`forEach*`・`toString`                |

範囲外の添字で投げる例外は、そのメソッドのグループに置きます。愚直解との照合（`matchesNaive`）は `@Nested` に入れず、テストクラスの直下に置きます。

## 型別クラスの契約テスト

generic・`int`・`long` 版に共通する振る舞いは、`<種類>Contract` の抽象クラスに1回だけ書きます。

- 契約テストは、値を `long` で受け渡す `Target` インターフェースと、`create` などの抽象メソッドを持ちます。各版のテストは `create` で対象を作り、`unit.support.Adapter.of(Target.class, 対象)` で `Target` につなぎます。`Adapter` は同じ名前のメソッドへ委譲し、`long` と `int`・`char`、配列、関数型インターフェースを相互に変換します。
- 次元やキーの成分数で引数の個数が変わる API（累積和・マップ・行列など）は、`Adapter.call`・`Adapter.callStatic` で名前を指定して呼び出します。
- `@Nested` クラスも契約テストに書きます。継承した各版のテストで、それぞれ実行されます。
- `int` 版は `Math.toIntExact` で変換し、範囲外の値を渡したら例外で気づけるようにします。
- 型に固有の性質（`int` 版の和が `long` になる、`long` 版が `int` の範囲を超える値を扱えるなど）は、各版のテストクラスの直下に書きます。
- 引数や戻り値の形が違い、共通化すると読みにくくなるクラス（例: 半開区間を使う `BIT`）は、契約テストを使わずに単独で書きます。

## テストの種類

| 種類           | JUnit の機能                                  | 方針                                                                                              |
|----------------|-----------------------------------------------|---------------------------------------------------------------------------------------------------|
| 境界値・具体例 | `@Test`、`@ParameterizedTest` と `@CsvSource` | 空区間、先頭・末尾、0 を含む値など、Guide に記載した前提条件の範囲内の境界を検査します。          |
| 愚直解との照合 | `@RepeatedTest` と `RandomOperations`         | 配列や `java.util` などの単純な実装と同じ操作列を適用して比べます。シードは繰り返し番号とします。 |
| TLE 検出       | `@Tag("slow")` と `@Timeout`                  | 最大制約の入力で実行時間を検査します。`./gradlew slowTest` だけが実行します。                     |

`RandomOperations` には、操作を名前と重みで登録します。失敗メッセージにはシード・操作番号・操作名が入ります。一度も選ばれなかった操作があると失敗するため、照合されていない操作を見逃しません。

ライブラリが検査しない不正入力のテストは書きません。テストするのは Guide と Javadoc に記載された振る舞いだけです。

## 網羅率

`./gradlew test` のあと、`build/reports/jacoco/test/html/index.html` で行と分岐の網羅率を確認します。網羅されていない行や分岐があれば、Guide と Javadoc に記載された振る舞いかを確かめ、記載があればテストを足します。記載のない使い方（例: `BIT` の単位元に `null` を渡す）のためだけにテストを足しません。
