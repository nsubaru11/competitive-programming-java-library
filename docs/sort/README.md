# Sort

## 概要

整列と、整列に関する操作を置くモジュールです。整列と関連操作の入口は [`Sorter`](./Sorter.md) です。単一の `char[]`・`int[]`・`long[]` を昇順に並べるには、`Sorter.sort` を使います。`double[]` やオブジェクトの配列は、Java の標準ライブラリの `Arrays.sort` を使ってください。

## 共通の規則

- メソッド名は `sort` です。同じクラスに別の版があるときは、`doubleEndedSort` や、複数の配列を連動させる `sortLinked` のように区別します。
- 1つの配列を受け取るメソッドの引数は `a`、範囲の引数は `l`、`r` で、範囲は半開区間 `[l, r)` です。
- `sort` は入力配列を直接変更します。
- 範囲指定と `long[]` に対応するのは、`InsertionSort`、`MergeSort`、`RadixSort` です。`CountingSort` は `int[]` と `char[]` の範囲指定に対応します。`InsertionSort` は `char[]` にも対応します。`QuickSort` は `int[]` の範囲指定に対応します。`HeapSort` は `int[]` と `long[]` の配列全体に対応します。ほかの比較用のクラスは、`int[]` の配列全体だけを扱います。

## クラス一覧

| クラス          | 主なメソッド                                                     | 用途                           | Guide                               | ソース                                                 | 利用例                                                       | テスト                                              |
|-----------------|------------------------------------------------------------------|--------------------------------|-------------------------------------|--------------------------------------------------------|--------------------------------------------------------------|-----------------------------------------------------|
| `Sorter`        | `sort` `sortLinked` `descendingSort` `isSorted` `inversionCount` | 整列と、整列に関する操作の入口 | [Sorter](./Sorter.md)               | [Sorter](../../src/lib/sort/Sorter.java)               | [Example](../../test/example/sort/SorterExample.java)        | [Unit](../../test/unit/sort/SorterTest.java)        |
| `InsertionSort` | `sort` `sortLinked` `sortAndCount`                               | 小さい配列、ほぼ整列済みの配列 | [InsertionSort](./InsertionSort.md) | [InsertionSort](../../src/lib/sort/InsertionSort.java) | [Example](../../test/example/sort/InsertionSortExample.java) | [Unit](../../test/unit/sort/InsertionSortTest.java) |
| `MergeSort`     | `sort` `sortLinked` `inversionCount` `sortAndCount`              | 安定な整列、転倒数             | [MergeSort](./MergeSort.md)         | [MergeSort](../../src/lib/sort/MergeSort.java)         | [Example](../../test/example/sort/MergeSortExample.java)     | [Unit](../../test/unit/sort/MergeSortTest.java)     |
| `QuickSort`     | `sort`                                                           | 分割による整列の比較           | [QuickSort](./QuickSort.md)         | [QuickSort](../../src/lib/sort/QuickSort.java)         | [Example](../../test/example/sort/QuickSortExample.java)     | [Unit](../../test/unit/sort/QuickSortTest.java)     |
| `RadixSort`     | `sort`                                                           | 大きい整数配列の整列           | [RadixSort](./RadixSort.md)         | [RadixSort](../../src/lib/sort/RadixSort.java)         | [Example](../../test/example/sort/RadixSortExample.java)     | [Unit](../../test/unit/sort/RadixSortTest.java)     |
| `CountingSort`  | `sort`                                                           | 値の幅が小さい整数配列の整列   | [CountingSort](./CountingSort.md)   | [CountingSort](../../src/lib/sort/CountingSort.java)   | [Example](../../test/example/sort/CountingSortExample.java)  | [Unit](../../test/unit/sort/CountingSortTest.java)  |
| `HeapSort`      | `sort`                                                           | 追加の配列を使わない整列の比較 | [HeapSort](./HeapSort.md)           | [HeapSort](../../src/lib/sort/HeapSort.java)           | [Example](../../test/example/sort/HeapSortExample.java)      | [Unit](../../test/unit/sort/HeapSortTest.java)      |
| `ShellSort`     | `sort`                                                           | 間隔列による挿入ソートの比較   | [ShellSort](./ShellSort.md)         | [ShellSort](../../src/lib/sort/ShellSort.java)         | [Example](../../test/example/sort/ShellSortExample.java)     | [Unit](../../test/unit/sort/ShellSortTest.java)     |
| `CombSort`      | `sort`                                                           | 間隔を縮める交換ソート         | [CombSort](./CombSort.md)           | [CombSort](../../src/lib/sort/CombSort.java)           | [Example](../../test/example/sort/CombSortExample.java)      | [Unit](../../test/unit/sort/CombSortTest.java)      |
| `BubbleSort`    | `sort`                                                           | 隣り合う要素の交換             | [BubbleSort](./BubbleSort.md)       | [BubbleSort](../../src/lib/sort/BubbleSort.java)       | [Example](../../test/example/sort/BubbleSortExample.java)    | [Unit](../../test/unit/sort/BubbleSortTest.java)    |
| `ShakerSort`    | `sort`                                                           | 双方向の交換                   | [ShakerSort](./ShakerSort.md)       | [ShakerSort](../../src/lib/sort/ShakerSort.java)       | [Example](../../test/example/sort/ShakerSortExample.java)    | [Unit](../../test/unit/sort/ShakerSortTest.java)    |
| `GnomeSort`     | `sort`                                                           | 1つの位置を前後に動かす整列    | [GnomeSort](./GnomeSort.md)         | [GnomeSort](../../src/lib/sort/GnomeSort.java)         | [Example](../../test/example/sort/GnomeSortExample.java)     | [Unit](../../test/unit/sort/GnomeSortTest.java)     |
| `SelectionSort` | `sort` `doubleEndedSort`                                         | 交換の回数が少ない整列         | [SelectionSort](./SelectionSort.md) | [SelectionSort](../../src/lib/sort/SelectionSort.java) | [Example](../../test/example/sort/SelectionSortExample.java) | [Unit](../../test/unit/sort/SelectionSortTest.java) |
| `OddEvenSort`   | `sort`                                                           | 偶数と奇数の組を交互に比較     | [OddEvenSort](./OddEvenSort.md)     | [OddEvenSort](../../src/lib/sort/OddEvenSort.java)     | [Example](../../test/example/sort/OddEvenSortExample.java)   | [Unit](../../test/unit/sort/OddEvenSortTest.java)   |

## 未実装のクラス

| クラス                  | 用途                               | ソース                                             |
|-------------------------|------------------------------------|----------------------------------------------------|
| `FordJohnson`（未実装） | 比較の回数が少ないマージ挿入ソート | [FordJohnson](../../src/lib/sort/FordJohnson.java) |

## 計算量の比較

`n` は要素数、`k` は値の幅です。安定は、同じ値の要素の順序が保たれることを指します。

| クラス                              | 安定 | 最良                    | 平均                    | 最悪                    | 追加の空間       |
|-------------------------------------|------|-------------------------|-------------------------|-------------------------|------------------|
| [InsertionSort](./InsertionSort.md) | ○    | $\mathcal{O}(n)$        | $\mathcal{O}(n^2)$      | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$ |
| [MergeSort](./MergeSort.md)         | ○    | $\mathcal{O}(n)$        | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n)$ |
| [RadixSort](./RadixSort.md)         | ○    | $\mathcal{O}(n)$        | $\mathcal{O}(n)$        | $\mathcal{O}(n)$        | $\mathcal{O}(n)$ |
| [CountingSort](./CountingSort.md)   | —    | $\mathcal{O}(n + k)$    | $\mathcal{O}(n + k)$    | $\mathcal{O}(n + k)$    | $\mathcal{O}(k)$ |
| [QuickSort](./QuickSort.md)         | ×    | $\mathcal{O}(n)$        | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n^2)$      | $\mathcal{O}(n)$ |
| [HeapSort](./HeapSort.md)           | ×    | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n \log n)$ | $\mathcal{O}(1)$ |
| [ShellSort](./ShellSort.md)         | ×    | $\mathcal{O}(n \log n)$ | —                       | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$ |
| [CombSort](./CombSort.md)           | ×    | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n \log n)$ | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$ |
| [BubbleSort](./BubbleSort.md)       | ○    | $\mathcal{O}(n)$        | $\mathcal{O}(n^2)$      | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$ |
| [ShakerSort](./ShakerSort.md)       | ○    | $\mathcal{O}(n)$        | $\mathcal{O}(n^2)$      | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$ |
| [GnomeSort](./GnomeSort.md)         | ○    | $\mathcal{O}(n)$        | $\mathcal{O}(n^2)$      | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$ |
| [SelectionSort](./SelectionSort.md) | ×    | $\mathcal{O}(n^2)$      | $\mathcal{O}(n^2)$      | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$ |
| [OddEvenSort](./OddEvenSort.md)     | ○    | $\mathcal{O}(n)$        | $\mathcal{O}(n^2)$      | $\mathcal{O}(n^2)$      | $\mathcal{O}(1)$ |
