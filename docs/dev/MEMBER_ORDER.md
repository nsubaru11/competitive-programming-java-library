# メンバーとメソッドの並び順

クラスのメンバーやメソッドを追加する、並べ替えるときに読む。IntelliJ IDEA の既定の「Rearrange entries」の並びに合わせている。

## クラスのメンバー

次の順に宣言する。

1. static 定数
2. フィールド（`public final`、`private final`、変更可能なものの順）
3. コンストラクタ
4. static メソッド（公開の static ファクトリ、private の static ヘルパーの順）
5. 公開インスタンスメソッド
6. package-private のインスタンスメソッド
7. private のインスタンスメソッド
8. 入れ子の型

IDEA の既定の並びでは、static メソッドがコンストラクタの直後に置かれる。

## コンストラクタ

引数の種類の順に並べる。空またはサイズ、サイズと初期値、配列、コレクション、コピー、private の順。同じ種類の中では、引数が少ないものを先に置く。

## 公開メソッド

次のグループの順に並べる。

1. 状態：`size`、`isEmpty`、`capacity`、`indexCount`、次元の取得（`h` / `w` など）、`rotation`、`getDefaultValue` / `setDefaultValue`
2. 参照：先に所属の確認（`inRange`、`containsKey`、`containsIndex`、`hasCost`）、次に `get`、`getOrDefault`、`getFirst`、`getCost`、`peek` などの読み取り
3. 要素の更新：`set`、`add`、`multiply`、`affine`、`apply`、`addFirst` / `addLast`、`removeFirst` / `removeLast`、`put`、`putIfAbsent`、`computeIfAbsent`、`remove`、`increment`、`merge`、`poll`、`replaceTop`、`relax`
4. 一括の更新：`fill`、`setAll`、`clear`
5. 集計：`sum`、`sumAll`、`query`、`queryAll`
6. 探索：`lowerBound`、`upperBound`、`maxRight`、`minLeft`、`indexOf`、`rankOfValue`、`count`
7. 変形：`swap`、`reverse`、`rotate*`、`transpose`、`flip*`
8. 変換と走査：`restore`、`toArray`、`toArray2D`、`keys` / `values` / `entries`、`forEach*`、`reduce*`、`iterator`、`spliterator`
9. `Object` のメソッド：`toString`

グループの中では、次の順にする。

- 同じ名前のオーバーロードは隣に置き、引数が少ないものを先にする。
- `OrDefault` の版は、元のメソッドの直後に置く。
- 関連する操作は、単純なものから一般的なものへ並べる。
    - `add`、`multiply`、`affine`、`apply`
    - `put`、`putIfAbsent`、`computeIfAbsent`
    - `increment`、`decrement`、`add`、`addOrDefault`
    - `mergeMin`、`mergeMax`、`merge`

## private のインスタンスメソッド

`build` を先頭に置く。残りの補助メソッドは、呼び出す側から呼ばれる側の順に並べる。
