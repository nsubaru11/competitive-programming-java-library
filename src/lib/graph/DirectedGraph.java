package lib.graph;

import static java.util.Arrays.*;

/**
 * 前方スター形式の有向グラフ。m は確保する辺数であり、setAll で読み込む辺数です。
 * 辺IDは追加順で 0 から始まり、to(e) は終点を返します。degree は入次数と出次数の和で、自己ループを 2 回数えます。
 */
public final class DirectedGraph extends Graph {
	final int[] inDegree, outDegree;

	public DirectedGraph(final int n, final int m) {
		super(n, m, m);
		inDegree = new int[n];
		outDegree = new int[n];
	}

	public void add(final int u, final int v, final long c) {
		addEdge(u, v, c);
		outDegree[u]++;
		inDegree[v]++;
	}

	public int to(final int e) {
		return dest[e];
	}

	public int edgeCount() {
		return edgePtr;
	}

	public long cost(final int e) {
		return cost[e];
	}

	public int degree(final int i) {
		return inDegree[i] + outDegree[i];
	}

	public int inDegree(final int i) {
		return inDegree[i];
	}

	public int outDegree(final int i) {
		return outDegree[i];
	}

	public int[] adj(final int u) {
		final int[] adj = new int[outDegree[u]];
		for (int e = first[u], i = 0; e != -1; e = next[e], i++) {
			adj[i] = dest[e];
		}
		return adj;
	}

	public int[] adjEdgeIds(final int u) {
		final int[] ids = new int[outDegree[u]];
		for (int e = first[u], i = 0; e != -1; e = next[e], i++) {
			ids[i] = e;
		}
		return ids;
	}

	public void clear() {
		if (edgePtr == 0) return;
		fill(inDegree, 0);
		fill(outDegree, 0);
		super.clear();
	}
}
