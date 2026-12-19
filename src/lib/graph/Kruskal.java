package lib.graph;

import lib.ds.unionfind.*;

import static java.lang.Math.*;
import static java.util.Arrays.*;

/**
 * 無向グラフの各連結成分で最小・最大全域木を求めます。
 * minimum・maximum は総コスト、採用辺ID、成分数を返します。総コストだけを求める場合は採用辺の配列を確保しません。
 * 時間 O(E log E)、追加領域 O(V + E)。
 */
public final class Kruskal {
	private Kruskal() {}

	private static void sortEdges(final int[] edges, final long[] cost, final int l, final int r) {
		final int size = r - l;

		if (size < 47) {
			for (int i = l + 1; i < r; i++) {
				final int pivotEdge = edges[i];
				final long pivotCost = cost[pivotEdge];
				int j = i - 1;
				while (j >= l && cost[edges[j]] > pivotCost) {
					edges[j + 1] = edges[j];
					j--;
				}
				edges[j + 1] = pivotEdge;
			}
			return;
		}

		final int step = (size >> 3) * 3 + 3;
		final int e1 = l + step, e5 = r - 1 - step, e3 = (l + r) >>> 1, e2 = (e1 + e3) >>> 1, e4 = (e3 + e5) >>> 1;

		if (cost[edges[e5]] < cost[edges[e2]]) swap(edges, e2, e5);
		if (cost[edges[e4]] < cost[edges[e1]]) swap(edges, e1, e4);
		if (cost[edges[e5]] < cost[edges[e4]]) swap(edges, e4, e5);
		if (cost[edges[e2]] < cost[edges[e1]]) swap(edges, e1, e2);
		if (cost[edges[e4]] < cost[edges[e2]]) swap(edges, e2, e4);

		final int p1 = edges[e2], p2 = edges[e4];
		final long v1 = cost[p1], v2 = cost[p2];

		int less = l, greater = r - 2;

		edges[e2] = edges[l];
		edges[e4] = edges[r - 1];
		edges[l] = p1;
		edges[r - 1] = p2;

		for (int k = l + 1; k <= greater; k++) {
			if (cost[edges[k]] < v1) {
				swap(edges, k, ++less);
			} else if (cost[edges[k]] > v2) {
				while (k < greater && cost[edges[greater]] > v2) greater--;
				swap(edges, k, greater--);
				if (cost[edges[k]] >= v1) continue;
				swap(edges, k, ++less);
			}
		}

		edges[l] = edges[less];
		edges[less] = p1;
		edges[r - 1] = edges[greater + 1];
		edges[greater + 1] = p2;

		sortEdges(edges, cost, l, less);
		if (v1 < v2) sortEdges(edges, cost, less + 1, greater + 1);
		sortEdges(edges, cost, greater + 2, r);
	}

	private static void swap(final int[] a, final int i, final int j) {
		int t = a[i];
		a[i] = a[j];
		a[j] = t;
	}

	public static SpanningForestResult minimum(final UndirectedGraph graph) {
		return solve(graph, true);
	}

	public static SpanningForestResult maximum(final UndirectedGraph graph) {
		return solve(graph, false);
	}

	public static long minimumCost(final UndirectedGraph graph) {
		return solveCost(graph, true);
	}

	public static long maximumCost(final UndirectedGraph graph) {
		return solveCost(graph, false);
	}

	private static SpanningForestResult solve(final UndirectedGraph graph, final boolean isMinimum) {
		final int n = graph.n, edgeCnt = graph.edgeCount();
		final long[] cost = graph.cost;
		final int[] dest = graph.dest;

		final int[] edges = new int[edgeCnt];
		setAll(edges, i -> i << 1);
		sortEdges(edges, cost, 0, edgeCnt);

		final UnionFind uf = new UnionFind(n);
		final int[] edgeIds = new int[min(n - 1, edgeCnt)];
		int selected = 0;
		long total = 0;
		for (int i = 0; selected < n - 1 && i < edgeCnt; i++) {
			final int j = isMinimum ? i : edgeCnt - i - 1;
			final int e = edges[j], u = dest[e], v = dest[e + 1];
			if (uf.union(u, v)) {
				edgeIds[selected++] = e >> 1;
				total += cost[e];
			}
		}
		return new SpanningForestResult(total, selected == edgeIds.length ? edgeIds : copyOf(edgeIds, selected), uf.groupCount());
	}

	private static long solveCost(final UndirectedGraph graph, final boolean isMinimum) {
		final int n = graph.n, edgeCnt = graph.edgeCount();
		final long[] cost = graph.cost;
		final int[] dest = graph.dest;

		final int[] edges = new int[edgeCnt];
		setAll(edges, i -> i << 1);
		sortEdges(edges, cost, 0, edgeCnt);

		final UnionFind uf = new UnionFind(n);
		int selected = 0;
		long total = 0;
		for (int i = 0; selected < n - 1 && i < edgeCnt; i++) {
			final int j = isMinimum ? i : edgeCnt - i - 1;
			final int e = edges[j], u = dest[e], v = dest[e + 1];
			if (uf.union(u, v)) {
				total += cost[e];
				selected++;
			}
		}
		return total;
	}
}
