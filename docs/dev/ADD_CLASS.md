# クラスの追加

`src/lib/` に新しいクラスを追加する、中身が TODO だけのクラスを実装するときの手順。規則の詳細は、各手順のリンク先にある。

## 手順

1. [実装状況](../STATUS.md) と `src/lib/` で既存のクラスを調べる。同じ機能のクラスが TODO だけのクラスとして用意されていないかを確かめる。TODO だけのクラスは、削除せず、実装する（未作成のクラスを示すために、意図して残している）。
2. `src/lib/<package>/<ClassName>.java` に置く。パス、`package` 宣言、public 型、ファイル名を一致させる。メンバーの並びは [MEMBER_ORDER.md](MEMBER_ORDER.md) に従う。
3. 実装の規則を守る。
    - 圧縮版以外の公開クラスに Javadoc を書く。公開メソッドには、名前と引数から分からないものだけ書き、共通の前提や注意はクラスの Javadoc にまとめる。
    - 実装状況と詳細な作業内容は `docs/` に書く。ソースの TODO は [AGENTS.md](../../AGENTS.md) に従い、実装を終えたクラスやメソッドから削除する。
    - 依存は標準ライブラリと `lib.*` だけにする。通常の import を使い、`import static lib...` とメソッド本文中の完全修飾名を使わない。
    - 標準ライブラリを包むだけの API を足さない。
    - 型別の版（generic、`int`、`long`）が要るかを判断する。要るときは、版ごとにクラスを分ける。
4. テストを `test/unit/<area>/<Target>Test.java` に書く。構成は [test/unit/README.md](../../test/unit/README.md) に従う。Guide と Javadoc に書いた振る舞いだけを検査する。
5. 利用例を `test/example/<area>/<ClassName>Example.java` に書く。配置とコマンドは [test/README.md](../../test/README.md) にある。
6. Guide を [GuideTemplate.md](../GuideTemplate.md) に沿って書く。書き方は [DOC_WRITING.md](DOC_WRITING.md) にある。
7. モジュールの README（`docs/<package>/README.md`）に、クラスの行を足す。「利用例」と「テスト」の列のリンクが、実在するファイルを指すかを確かめる。
8. 参考にした資料があれば、参考資料の文書を [ReferenceTemplate.md](../ReferenceTemplate.md) に沿って書き、モジュールの README と Guide からリンクする。
9. `docs/STATUS.md` の件数を更新する。実装したクラスが TODO だけだったなら、「未実装のクラス」の表からも外し、README に付けた「未実装」の印を消す。
10. ルートの `README.md` に影響があれば更新する。

## 検証

- `./gradlew test` を実行する。`lib.io.compat17` に触れたなら、代わりに `./gradlew check` を実行する（`test` と、Java 17 との互換の検査を含む）。
- 本文中に `import static lib` と完全修飾名（`lib.ds.unionfind.UnionFind` のような参照）が残っていないかを、grep で確かめる。
- 作業で作った一時のビルド成果物と編集スクリプトは、削除する。`out/` に残さない。

## コミット

[COMMIT_MESSAGE_TEMPLATE.md](../../.github/COMMIT_MESSAGE_TEMPLATE.md) に従う。メッセージは日本語で、`feat: 概要` の形にする。
