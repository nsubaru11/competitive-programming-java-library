package lib.ds.trie;

import java.util.*;

/** 単語を末尾から登録するトライ木。空でない単語を挿入し、search で完全一致を判定します。 */
public final class SuffixTrie {
	private final Map<Character, TrieNode> children;

	public SuffixTrie() {
		children = new HashMap<>();
	}

	public SuffixTrie insert(final String word) {
		Map<Character, TrieNode> nodes = children;
		TrieNode node = null;
		for (int i = word.length() - 1; i >= 0; i--) {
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

	/** 指定した文字列で終わる単語を重複も含めて数えます。 */
	public int countPrefix(final String suffix) {
		final TrieNode node = findLastNode(suffix);
		return node != null ? node.frequency() : 0;
	}

	private TrieNode findLastNode(final String key) {
		Map<Character, TrieNode> nodes = children;
		TrieNode node = null;
		for (int i = key.length() - 1; i >= 0; i--) {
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
