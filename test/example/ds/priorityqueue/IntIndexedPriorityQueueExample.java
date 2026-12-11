package example.ds.priorityqueue;

import lib.ds.priorityqueue.*;

public final class IntIndexedPriorityQueueExample {

	public static void main(final String[] args) {
		// 追加
		IntIndexedPriorityQueue pq = new IntIndexedPriorityQueue(5);
		pq.add(0, 30);
		pq.add(1, 10);
		pq.add(2, 20);
		System.out.println(pq.size());
		System.out.println();

		// 先頭
		System.out.println(pq.peekIndex());
		System.out.println(pq.peek());
		System.out.println();

		// コストの更新
		pq.relax(0, 5);
		pq.relax(2, 25);
		pq.set(3, 15);
		System.out.println(pq.get(0));
		System.out.println(pq.get(2));
		System.out.println();

		// 添字の状態
		System.out.println(pq.containsIndex(4));
		System.out.println(pq.hasCost(3));
		System.out.println();

		// 取り出し
		while (!pq.isEmpty()) {
			int i = pq.pollIndex();
			System.out.println(i + " " + pq.getCost(i));
		}
		System.out.println();

		// 取り出し済み
		System.out.println(pq.containsIndex(1));
		System.out.println(pq.hasCost(1));
		System.out.println();

		// 加算（出現回数の管理など。キュー内になければ、加えた値で登録する）
		pq = new IntIndexedPriorityQueue(4, true);
		pq.increment(2);
		pq.increment(2);
		pq.addCost(1, 5);
		pq.decrement(1);
		System.out.println(pq.get(2));
		System.out.println(pq.get(1));
		System.out.println(pq.peekIndex());
		System.out.println();

		// 先頭の置き換え
		System.out.println(pq.replaceTop(0));
		System.out.println(pq.peekIndex());
		System.out.println();

		// 添字も見る比較関数（コストが同じなら添字の大きい方を先に取り出す）
		pq = new IntIndexedPriorityQueue(4, (int a, int i, int b, int j) -> a != b ? Integer.compare(a, b) : Integer.compare(j, i));
		pq.fill(7);
		System.out.println(pq.pollIndex());
		System.out.println(java.util.Arrays.toString(pq.getCosts(-1)));
	}
}
