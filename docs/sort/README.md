# Sort

## 概要

基本ソートの実装例・比較用コードを置くモジュールです。通常の問題で単一配列を並べ替える用途では、まずJava標準ライブラリの`Arrays.sort`を使用してください。
整列と整列に関する操作は[`Sorter`](./Sorter.md)にまとめます。連動ソートなどは未実装です。

## 実装クラス

### [Sorter](../../src/lib/sort/Sorter.java)（一部未実装）

- **用途**: 整列と、整列に関する操作をまとめたユーティリティ
- **実装済み**: 降順ソート、整列済みの判定、転倒数
- **未実装**: 昇順ソート、連動ソート、添字順、重複の除去、最小交換回数（TODO）
- **詳細ガイド**: [Sorter.md](./Sorter.md)
- **利用例**: [SorterExample.java](../../test/example/sort/SorterExample.java)
- **単体テスト**: [SorterTest.java](../../test/unit/sort/SorterTest.java)

### [BubbleSort](../../src/lib/sort/BubbleSort.java)

- **用途**: 隣接する要素を比較して交換する単純なソートアルゴリズム
- **特徴**:
    - 実装が非常に簡単
    - 小さな配列に適したアルゴリズム
    - 安定ソート（同じ値の要素の相対的な順序が保持される）
- **時間計算量**: $\mathcal{O}(n^2)$
- **空間計算量**: $\mathcal{O}(1)$（追加のメモリを使用しない）
- **利用例**: [BubbleSortExample.java](../../test/example/sort/BubbleSortExample.java)
- **単体テスト**: [BubbleSortTest.java](../../test/unit/sort/BubbleSortTest.java)

### [SelectionSort](../../src/lib/sort/SelectionSort.java)

- **用途**: 最小（または最大）の要素を見つけて適切な位置に配置するソートアルゴリズム
- **特徴**:
    - 実装が簡単
    - 少ない交換回数
    - 不安定ソート
- **時間計算量**: $\mathcal{O}(n^2)$
- **空間計算量**: $\mathcal{O}(1)$
- **利用例**: [SelectionSortExample.java](../../test/example/sort/SelectionSortExample.java)
- **単体テスト**: [SelectionSortTest.java](../../test/unit/sort/SelectionSortTest.java)

### [InsertionSort](../../src/lib/sort/InsertionSort.java)

- **用途**: 要素を一つずつ適切な位置に挿入するソートアルゴリズム
- **特徴**:
    - 小さな配列や、ほぼソート済みの配列に効率的
    - オンラインアルゴリズム（データが逐次的に到着する場合に適している）
    - 安定ソート
    - 転倒数を数える`inversionCount`と、並べ替えも行う`sortAndCount`がある
- **時間計算量**: $\mathcal{O}(n^2)$（最悪）、$\mathcal{O}(n)$（ほぼソート済みの場合）
- **空間計算量**: $\mathcal{O}(1)$（`inversionCount`はコピーのため$\mathcal{O}(n)$）
- **利用例**: [InsertionSortExample.java](../../test/example/sort/InsertionSortExample.java)
- **単体テスト**: [InsertionSortTest.java](../../test/unit/sort/InsertionSortTest.java)

### [MergeSort](../../src/lib/sort/MergeSort.java)

- **用途**: 分割統治法に基づくソートアルゴリズム
- **特徴**:
    - 安定ソート
    - 大きな配列に効率的
    - 予測可能なパフォーマンス（最悪でも$\mathcal{O}(n \log n)$）
    - 転倒数を数える`inversionCount`と、並べ替えも行う`sortAndCount`がある
- **時間計算量**: $\mathcal{O}(n \log n)$（最悪）、$\mathcal{O}(n)$（整列済みの場合）
- **空間計算量**: $\mathcal{O}(n)$
- **利用例**: [MergeSortExample.java](../../test/example/sort/MergeSortExample.java)
- **単体テスト**: [MergeSortTest.java](../../test/unit/sort/MergeSortTest.java)

### [QuickSort](../../src/lib/sort/QuickSort.java)

- **用途**: 分割統治法に基づく高速なソートアルゴリズム
- **特徴**:
    - 平均的に非常に高速
    - 不安定ソート
    - ピボット選択が重要
- **時間計算量**: $\mathcal{O}(n \log n)$（平均）、$\mathcal{O}(n^2)$（最悪）
- **空間計算量**: $\mathcal{O}(\log n)$（再帰のスタック）
- **利用例**: [QuickSortExample.java](../../test/example/sort/QuickSortExample.java)
- **単体テスト**: [QuickSortTest.java](../../test/unit/sort/QuickSortTest.java)

### [HeapSort](../../src/lib/sort/HeapSort.java)

- **用途**: ヒープデータ構造を使用するソートアルゴリズム
- **特徴**:
    - 不安定ソート
    - 最悪の場合でも$\mathcal{O}(n \log n)$の計算量保証
    - 追加メモリ不要
- **時間計算量**: $\mathcal{O}(n \log n)$
- **空間計算量**: $\mathcal{O}(1)$
- **利用例**: [HeapSortExample.java](../../test/example/sort/HeapSortExample.java)
- **単体テスト**: [HeapSortTest.java](../../test/unit/sort/HeapSortTest.java)

### [ShellSort](../../src/lib/sort/ShellSort.java)

- **用途**: 挿入ソートを改良したソートアルゴリズム
- **特徴**:
    - 不安定ソート
    - ギャップシーケンスの選択が重要
    - 中規模の配列に効率的
- **時間計算量**: $\mathcal{O}(n \log^2 n)$〜$\mathcal{O}(n^2)$（ギャップシーケンスによる）
- **空間計算量**: $\mathcal{O}(1)$
- **利用例**: [ShellSortExample.java](../../test/example/sort/ShellSortExample.java)
- **単体テスト**: [ShellSortTest.java](../../test/unit/sort/ShellSortTest.java)

### [CombSort](../../src/lib/sort/CombSort.java)

- **用途**: バブルソートを改良したソートアルゴリズム
- **特徴**:
    - 不安定ソート
    - 「ウサギとカメ」問題を解決
    - 縮小率の選択が重要
- **時間計算量**: $\mathcal{O}(n \log n)$（平均）、$\mathcal{O}(n^2)$（最悪）
- **空間計算量**: $\mathcal{O}(1)$
- **利用例**: [CombSortExample.java](../../test/example/sort/CombSortExample.java)
- **単体テスト**: [CombSortTest.java](../../test/unit/sort/CombSortTest.java)

### [ShakerSort](../../src/lib/sort/ShakerSort.java)

- **用途**: バブルソートの双方向版（カクテルソートとも呼ばれる）
- **特徴**:
    - 安定ソート
    - バブルソートよりやや効率的
    - 小さな配列に適したアルゴリズム
- **時間計算量**: $\mathcal{O}(n^2)$
- **空間計算量**: $\mathcal{O}(1)$
- **利用例**: [ShakerSortExample.java](../../test/example/sort/ShakerSortExample.java)
- **単体テスト**: [ShakerSortTest.java](../../test/unit/sort/ShakerSortTest.java)

### [GnomeSort](../../src/lib/sort/GnomeSort.java)

- **用途**: 挿入ソートに似た単純なソートアルゴリズム
- **特徴**:
    - 安定ソート
    - 実装が非常に簡単
    - 小さな配列に適したアルゴリズム
- **時間計算量**: $\mathcal{O}(n^2)$
- **空間計算量**: $\mathcal{O}(1)$
- **利用例**: [GnomeSortExample.java](../../test/example/sort/GnomeSortExample.java)
- **単体テスト**: [GnomeSortTest.java](../../test/unit/sort/GnomeSortTest.java)

### [OddEvenSort](../../src/lib/sort/OddEvenSort.java)

- **用途**: 奇数インデックスと偶数インデックスを交互に処理するソートアルゴリズム
- **特徴**:
    - 安定ソート
    - 並列処理に適したアルゴリズム
    - バブルソートの変種
- **時間計算量**: $\mathcal{O}(n^2)$
- **空間計算量**: $\mathcal{O}(1)$
- **利用例**: [OddEvenSortExample.java](../../test/example/sort/OddEvenSortExample.java)
- **単体テスト**: [OddEvenSortTest.java](../../test/unit/sort/OddEvenSortTest.java)

### [FordJohnson](../../src/lib/sort/FordJohnson.java)（未実装）

- **用途**: マージ挿入ソート。比較回数を理論下限近くに抑えるソートアルゴリズム（TODO）

### [CountingSort](../../src/lib/sort/CountingSort.java)（未実装）

- **用途**: 小さい整数値域に対する $\mathcal{O}(n+k)$ の安定ソート（TODO）

### [RadixSort](../../src/lib/sort/RadixSort.java)（未実装）

- **用途**: int / long を固定基数の複数パスで処理する線形時間ソート（TODO）

## アルゴリズムの選択ガイド

| アルゴリズム     | 安定性 | 最良時間                | 平均時間                  | 最悪時間                | 空間                  | 適した用途                         |
|------------------|--------|-------------------------|---------------------------|-------------------------|-----------------------|------------------------------------|
| バブルソート     | ○      | $\mathcal{O}(n)$        | $\mathcal{O}(n^2)$        | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$      | 教育用、小さな配列                 |
| 選択ソート       | ×      | $\mathcal{O}(n^2)$      | $\mathcal{O}(n^2)$        | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$      | 交換回数を最小化したい場合         |
| 挿入ソート       | ○      | $\mathcal{O}(n)$        | $\mathcal{O}(n^2)$        | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$      | 小さな配列、ほぼソート済みの配列   |
| マージソート     | ○      | $\mathcal{O}(n)$        | $\mathcal{O}(n \log n)$   | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n)$      | 安定性が必要な場合、大きな配列     |
| クイックソート   | ×      | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n \log n)$   | $\mathcal{O}(n^2)$      | $\mathcal{O}(\log n)$ | 一般的な用途、平均的に高速         |
| ヒープソート     | ×      | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n \log n)$   | $\mathcal{O}(n \log n)$ | $\mathcal{O}(1)$      | 最悪の場合の保証が必要な場合       |
| シェルソート     | ×      | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n \log^2 n)$ | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$      | 中規模の配列                       |
| コムソート       | ×      | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n \log n)$   | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$      | バブルソートの改良版が必要な場合   |
| シェイカーソート | ○      | $\mathcal{O}(n)$        | $\mathcal{O}(n^2)$        | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$      | バブルソートの改良版が必要な場合   |
| ノームソート     | ○      | $\mathcal{O}(n)$        | $\mathcal{O}(n^2)$        | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$      | 実装が簡単なソートが必要な場合     |
| 奇偶ソート       | ○      | $\mathcal{O}(n)$        | $\mathcal{O}(n^2)$        | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$      | 並列処理に適したソートが必要な場合 |

## 注意事項

- 小さな配列（数十要素程度）では、単純なアルゴリズム（挿入ソートなど）が実際には高速な場合があります。
- 安定性が重要な場合は、安定ソートを選択してください。
- 単一配列を並べ替える実戦用途では、原則としてJava標準ライブラリの`Arrays.sort()`を優先してください。
- このモジュールの基本ソートは、アルゴリズムの実装・比較・改変を主目的とします。
- 複数配列の連動ソートなど、標準ライブラリだけでは表現しにくい競技向け操作は`Sorter`に追加します。
- 実際のパフォーマンスは、データの分布や実装の詳細によって大きく異なる場合があります。
