# MathUtils 利用ガイド

> `MathUtils`は、一回限りの整数演算、数論、階乗、組み合わせ計算を集約した静的ユーティリティです。

[← README: MathUtils](./README.md) · ソース: [MathUtils.java](../../../src/lib/math/MathUtils.java)

**目次**　[概要](#概要) · [特徴](#特徴) · [依存関係](#依存関係) · [API](#api) · [利用例](#利用例) · [制約・注意事項](#制約注意事項) · [性能特性](#性能特性) · [実装履歴](#実装履歴)

---

## 概要

繰り返し問い合わせ用の状態は保持しません。

## 特徴

- `int` / `long`の整数結果を返すべき乗、平方根、立方根、対数
- 2値・3値・可変長の最小値／最大値
- binary GCD、LCM、拡張Euclid、Eulerのトーシェント関数
- 前計算を作らない階乗・組み合わせ計算
- `PrimeUtils`へ委譲する素数判定

## 依存関係

- `java.lang.Math`
- `lib.math.PrimeUtils`

## API

### 基本整数演算

| メソッド                                   | 戻り値         | 説明                     |
|--------------------------------------------|----------------|--------------------------|
| `min(int/long a, b)`、3引数版、可変長版    | `int` / `long` | 最小値                   |
| `max(int/long a, b)`、3引数版、可変長版    | `int` / `long` | 最大値                   |
| `diff(int/long a, b)`                      | `int` / `long` | 差の絶対値               |
| `pow(long a, int b)`                       | `long`         | 整数乗                   |
| `floorSqrt(int/long n)`                    | `int` / `long` | 床平方根                 |
| `ceilSqrt(int/long n)`                     | `int` / `long` | 天井平方根               |
| `floorCbrt(int/long n)`                    | `int`          | 床立方根                 |
| `ceilCbrt(int/long n)`                     | `int`          | 天井立方根               |
| `floorLog2(int/long n)`、`ceilLog2(...)`   | `int`          | 2を底とする床・天井対数  |
| `floorLog10(int/long n)`、`ceilLog10(...)` | `int`          | 10を底とする床・天井対数 |
| `isSquare(int/long n)`                     | `boolean`      | 平方数判定               |
| `isCube(int/long n)`                       | `boolean`      | 立方数判定               |

### 剰余演算

| メソッド                           | 戻り値         | 説明                     |
|------------------------------------|----------------|--------------------------|
| `modPow(int a, int b, int mod)`    | `int`          | 繰り返し二乗法           |
| `modPow(long a, long b, long mod)` | `long`         | long版                   |
| `modInv(int/long a, mod)`          | `int` / `long` | Fermatの小定理による逆元 |

### 数論

| メソッド                         | 戻り値         | 説明                    |
|----------------------------------|----------------|-------------------------|
| `gcd(int/long a, b)`             | `int` / `long` | binary GCD              |
| `lcm(int/long a, b)`             | `int` / `long` | 最小公倍数              |
| `exgcd(int/long a, b, x, y)`     | `int` / `long` | Bézout係数を配列へ格納  |
| `eulerTotient(int/long n)`       | `int` / `long` | Eulerのトーシェント関数 |
| `isPrime(long n)`                | `boolean`      | 決定的な試し割り判定    |
| `isProbablePrime(long n, int k)` | `boolean`      | 確率的素数判定          |

### 階乗・組み合わせ

| メソッド                           | 戻り値         | 説明                     |
|------------------------------------|----------------|--------------------------|
| `fact(int n)`                      | `long`         | `0 <= n <= 20`の階乗     |
| `modFact(int n, int/long mod)`     | `int` / `long` | `n! mod mod`             |
| `invFact(int n, int/long mod)`     | `int` / `long` | 階乗のmod逆元            |
| `primeExponent(int/long n, prime)` | `int` / `long` | `n!`に含まれる素数の指数 |
| `nCr(long n, int r)`、mod版        | `long`         | 二項係数                 |
| `nPr(long n, int r)`、mod版        | `long`         | 順列数                   |
| `nHr(long n, int r)`、mod版        | `long`         | 重複組み合わせ           |
| `stirlingNumber2(int n, int k)`    | `long`         | Stirling数（第2種）      |
| `bellNumber(int n)`                | `long`         | Bell数                   |

## 利用例

- [MathUtilsExample.java](../../../test/example/math/MathUtilsExample.java)

## 制約・注意事項

- 整数演算のオーバーフローは呼び出し側の制約で避けます。
- mod なしの`nCr`は、途中の値 $\binom{n}{i-1} (n-i+1)$ が`long`に収まることを前提とします。
- `floorSqrt`、`ceilSqrt`、`floorCbrt`、`ceilCbrt`、各対数は `n > 0` の入力を前提とします。`n <= 0` では 0 を返します。
- `modInv`、`invFact`、mod付き`nCr`・`nHr`は素数modを前提とします。`modInv`の`a`は`mod`の倍数を除き、`invFact`は`n < mod`、mod付き`nCr`・`nHr`は`r < mod`とします。
- `modPow`、`modFact`、mod付き`nPr`自体は素数modを必要としません。
- 同じmodで多数の組み合わせを求める場合は`FactorialTable`を使用します。
- `stirlingNumber2`は`S(0, 0) = 1`、`S(n, 0) = 0 (n > 0)`として扱います。

## 性能特性

- 2値・3値の`min`、`max`と、`diff`、`fact`: $\mathcal{O}(1)$
- 可変長の`min`、`max`: 要素数を`n`として $\mathcal{O}(n)$
- `pow`、`modPow`、`gcd`、`exgcd`: $\mathcal{O}(\log N)$
- `modFact`: $\mathcal{O}(n)$
- `nCr`、`nPr`、`nHr`: $\mathcal{O}(r)$
- `eulerTotient`、`isPrime`: $\mathcal{O}(\sqrt{n})$
- `stirlingNumber2`: $\mathcal{O}(nk)$時間、$\mathcal{O}(n^2)$空間
- `bellNumber`: $\mathcal{O}(n^2)$時間・空間

## 実装履歴

| バージョン番号     | 年月日     | 詳細                                                                                                                            |
|--------------------|------------|---------------------------------------------------------------------------------------------------------------------------------|
| **バージョン 1.0** | 2026-08-01 | 整数演算・組み合わせ・数論の静的APIを実装                                                                                       |
| **バージョン 1.1** | 2026-11-10 | 修正: mod なしの`nCr`が結果の小さい場合にも途中であふれる不具合と、`invFact(int, int)`が`int`のまま乗算してあふれる不具合を修正 |
| **バージョン 1.2** | 2026-12-19 | 法・指数・中間値の前提をまとめ、型ごとの重複を削減                                                                              |
