package lib.ds.trie;

import java.util.*;

/** ダブル配列トライ。build は入力配列をその場でソートし、全単語を一括登録します。 */
public final class DoubleArrayTrie {
	private final int size;
	private int[] base;
	private int[] check;
	private boolean[] terminal;

	public DoubleArrayTrie(int capacity) {
		this.base = new int[capacity];
		this.check = new int[capacity];
		this.terminal = new boolean[capacity];
		// 親がルートなら 0 なので未使用は -1
		java.util.Arrays.fill(check, -1);
		this.size = 1;
	}

	public void build(String[] words) {
		java.util.Arrays.sort(words);

		Node root = buildTrie(words);

		base[0] = 1;
		allocate(root, 0);
	}

	private Node buildTrie(String[] words) {
		Node root = new Node();
		for (String word : words) {
			Node cur = root;
			for (char c : word.toCharArray()) {
				cur = cur.children.computeIfAbsent(c, _ -> new Node());
			}
			cur.end = true;
		}
		return root;
	}

	private void allocate(Node node, int parentIdx) {
		if (node.children.isEmpty()) return;

		int baseVal = findBase(node.children.keySet());
		base[parentIdx] = baseVal;

		// 再帰先に奪われないよう全ての子のスロットを先に確保する
		for (var entry : node.children.entrySet()) {
			int childIdx = baseVal + entry.getKey();
			ensureCapacity(childIdx + 1);
			check[childIdx] = parentIdx;
			terminal[childIdx] = entry.getValue().end;
		}

		for (var entry : node.children.entrySet()) {
			allocate(entry.getValue(), baseVal + entry.getKey());
		}
	}

	private int findBase(java.util.Set<Character> chars) {
		int base = 1;
		outer:
		while (true) {
			for (char c : chars) {
				ensureCapacity(base + c + 1);
				if (check[base + c] != -1) {
					base++;
					continue outer;
				}
			}
			return base;
		}
	}

	public boolean search(String word) {
		int idx = 0;
		for (char c : word.toCharArray()) {
			int nextIdx = base[idx] + c;
			if (nextIdx >= check.length || check[nextIdx] != idx) return false;
			idx = nextIdx;
		}
		return terminal[idx];
	}

	private void ensureCapacity(int required) {
		if (required >= base.length) {
			int oldLength = base.length;
			int newSize = Math.max(required + 1, oldLength * 2);
			base = java.util.Arrays.copyOf(base, newSize);
			check = java.util.Arrays.copyOf(check, newSize);
			terminal = java.util.Arrays.copyOf(terminal, newSize);
			java.util.Arrays.fill(check, oldLength, newSize, -1);
		}
	}

	private static class Node {
		Map<Character, Node> children = new HashMap<>();
		boolean end;
	}
}
