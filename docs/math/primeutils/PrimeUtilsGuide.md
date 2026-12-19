# PrimeUtils 利用ガイド

> `PrimeUtils`は、テーブルを保持せず、一回限りの素数判定・個数計算・列挙を行う静的ユーティリティです。

[← README: PrimeUtils](./README.md) · ソース: [PrimeUtils.java](../../../src/lib/math/PrimeUtils.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

`PrimeUtils`は、テーブルを保持せず、一回限りの素数判定・個数計算・列挙を行う静的ユーティリティです。

## 特徴

- 6k±1の試し割りによる決定的判定
- `BigInteger.isProbablePrime`による確率的判定
- `BitSet`を使った範囲篩
- 配列版とSupplier指定Collection版

## 依存関係

- `java.math.BigInteger`
- `java.util.ArrayList`、`BitSet`、`Collection`
- `java.util.function.Supplier`

## API

| メソッド                                  | 戻り値                          | 説明                               |
|-------------------------------------------|---------------------------------|------------------------------------|
| `isPrime(long n)`                         | `boolean`                       | 試し割りによる素数判定             |
| `isProbablePrime(long n, int k)`          | `boolean`                       | certaintyを指定した確率的判定      |
| `primeCount(int n)`                       | `int`                           | `[2, n]`の素数個数                 |
| `primeCount(int i, int j)`                | `int`                           | `[i, j]`の素数個数                 |
| `eratosthenes(int i, int j)`              | `int[]`                         | 範囲内の素数を昇順配列で返します。 |
| `eratosthenes(int i, int j, Supplier<T>)` | `T extends Collection<Integer>` | 指定Collectionへ追加               |

## 利用例

[PrimeUtilsExample.java](../../../test/example/math/PrimeUtilsExample.java)

## 制約・注意事項

- 範囲メソッドは`j`が非負かつ`i <= j`であることを前提とします。
- `isPrime`は大きな素数ほど時間がかかります。
- 同じ上限で判定・検索を繰り返す場合は`PrimeTable`を使用します。
- Collection版の反復順序はCollection実装に依存します。

## 性能特性

- `isPrime`: $\mathcal{O}(\sqrt{n})$時間、$\mathcal{O}(1)$空間
- `primeCount`、`eratosthenes`: $\mathcal{O}(N \log \log N)$時間、$\mathcal{O}(N)$ビット空間

## 実装履歴

| バージョン番号     | 年月日     | 詳細                                               |
|--------------------|------------|----------------------------------------------------|
| **バージョン 1.0** | 2026-08-01 | 素数判定・個数計算・篩の配列版とCollection版を実装 |
| **バージョン 1.1** | 2026-12-19 | 判定方法と列挙の範囲・順序を Javadoc に集約        |
| **バージョン 1.2** | 2026-12-19 | 素数の計数・列挙の閉区間を `i, j` に統一           |
