package lib.graph;

import static java.util.Arrays.*;

/**
 * 自己ループを含まない前方スター形式の無向グラフ。m 本の辺を内部で 2m 本分確保します。
 * 辺IDは追加順に 0 から振り、両端で共有します。to(u, e) は辺 e の u と反対側の端点を返します。
 */
public class UndirectedGraph extends Graph {
	private final int[] degree;

	public UndirectedGraph(final int n, final int m) {
		super(n, m, m << 1);
		degree = new int[n];
	}

	public void add(final int u, final int v, final long c) {
		addEdge(u, v, c);
		degree[u]++;
		addEdge(v, u, c);
		degree[v]++;
	}

	public int to(final int u, final int e) {
		final int v1 = dest[e << 1];
		final int v2 = dest[e << 1 | 1];
		return u != v1 ? v1 : v2;
	}

	public int edgeCount() {
		return edgePtr >> 1;
	}

	public long cost(final int e) {
		return cost[e << 1];
	}

	public int degree(final int i) {
		return degree[i];
	}

	public int[] adj(final int u) {
		final int[] adj = new int[degree[u]];
		for (int e = first[u], i = 0; e != -1; e = next[e], i++) {
			adj[i] = dest[e];
		}
		return adj;
	}

	public int[] adjEdgeIds(final int u) {
		final int[] ids = new int[degree[u]];
		for (int e = first[u], i = 0; e != -1; e = next[e], i++) {
			ids[i] = e >> 1;
		}
		return ids;
	}

	public void clear() {
		if (edgePtr == 0) return;
		fill(degree, 0);
		super.clear();
	}
}
