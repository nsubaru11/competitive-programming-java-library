package lib.ds.trie;

import java.util.*;

/**
 * 単語のトライ木。空でない単語を挿入し、search で完全一致を判定します。
 * countPrefix は指定した文字列で始まる単語を重複も含めて数えます。
 */
public final class Trie {
	private final Map<Character, TrieNode> children;

	public Trie() {
		children = new HashMap<>();
	}

	public Trie insert(final String word) {
		Map<Character, TrieNode> nodes = children;
		TrieNode node = null;
		for (int i = 0; i < word.length(); i++) {
			final char c = word.charAt(i);
			node = nodes.computeIfAbsent(c, _ -> new TrieNode());
			node.increment();
			nodes = node.getChildren();
		}
		node.setEnd();
		return this;
	}

	public boolean search(final String word) {
		final TrieNode node = findLastNode(word);
		return node != null && node.isEnd();
	}

	public int countPrefix(final String prefix) {
		final TrieNode node = findLastNode(prefix);
		return node != null ? node.frequency() : 0;
	}

	private TrieNode findLastNode(final String key) {
		Map<Character, TrieNode> nodes = children;
		TrieNode node = null;
		for (int i = 0; i < key.length(); i++) {
			final char c = key.charAt(i);
			node = nodes.get(c);
			if (node == null) return null;
			nodes = node.getChildren();
		}
		return node;
	}

	private static class TrieNode {
		private final Map<Character, TrieNode> children;
		private boolean end;
		private int frequency;

		public TrieNode() {
			this.end = false;
			this.frequency = 0;
			this.children = new HashMap<>();
		}

		public Map<Character, TrieNode> getChildren() {
			return children;
		}

		public int frequency() {
			return frequency;
		}

		public boolean isEnd() {
			return end;
		}

		public void setEnd() {
			this.end = true;
		}

		public void increment() {
			frequency++;
		}
	}
}
