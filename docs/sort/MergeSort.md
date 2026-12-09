# MergeSort

`sort(int[] a)`・`sort(long[] a)`は、配列を昇順に並べ替えます。入力配列を直接変更し、マージ時に等値要素を左側から選ぶため安定です。時間計算量は`O(N log N)`、作業用の配列のため追加領域は`O(N)`です。

`sort(a, left, right)`は半開区間`[left, right)`だけを並べ替えます。区間の外は変更しません。

再帰を使わないボトムアップ方式です。まず[InsertionSort](InsertionSort.md)で16要素ごとのブロックを整列し、ブロックの幅を2倍にしながら、隣り合う2つのブロックを併合します。併合の前に、左のブロックの最後が右のブロックの先頭以下なら、すでに整列済みとして飛ばします。

`inversionCount(a)`・`inversionCount(a, left, right)`は、区間の転倒数（`i < j && a[i] > a[j]`を満たす組の個数）を`long`で返します。区間をコピーして`sortAndCount`を呼ぶため、入力配列は変更しません。

`sortAndCount(a)`・`sortAndCount(a, left, right)`は、区間を昇順に並べ替え、並べ替え前の転倒数を返します。併合で右の要素を先に取るたびに、左に残っている要素の個数を足します。

通常は、入口の[Sorter](Sorter.md)の`inversionCount`を使います。
