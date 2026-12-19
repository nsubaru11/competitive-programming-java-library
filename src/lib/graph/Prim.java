package lib.graph;

import lib.ds.priorityqueue.*;

import static java.util.Arrays.*;

/**
 * 無向グラフの各連結成分で最小・最大全域木を求めます。各成分の最小番号の頂点から始めます。
 * minimum・maximum は総コスト、採用辺ID、成分数を返します。総コストだけを求める場合は採用辺と親辺の配列を確保しません。
 * 時間 O((V + E) log V)、追加領域 O(V)。
 */
public final class Prim {

	private Prim() {}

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
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first;
		final long[] cost = graph.cost;

		final int[] edgeIds = new int[n - 1], parentEdge = new int[n];
		fill(parentEdge, -1);

		int selected = 0, componentCount = 0;
		long total = 0;
		final LongIndexedPriorityQueue pq = new LongIndexedPriorityQueue(n, !isMinimum);
		for (int i = 0; i < n; i++) {
			if (pq.hasCost(i)) continue;
			componentCount++;
			pq.add(i, 0);
			while (!pq.isEmpty()) {
				final int u = pq.pollIndex();
				if (parentEdge[u] != -1) {
					total += pq.getCost(u);
					edgeIds[selected++] = parentEdge[u];
				}
				for (int e = first[u]; e != -1; e = next[e]) {
					final int v = dest[e];
					if (pq.relax(v, cost[e])) parentEdge[v] = e >> 1;
				}
			}
		}
		return new SpanningForestResult(total, selected == edgeIds.length ? edgeIds : copyOf(edgeIds, selected), componentCount);
	}

	private static long solveCost(final UndirectedGraph graph, final boolean isMinimum) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first;
		final long[] cost = graph.cost;

		long total = 0;
		final LongIndexedPriorityQueue pq = new LongIndexedPriorityQueue(n, !isMinimum);
		for (int i = 0; i < n; i++) {
			if (pq.hasCost(i)) continue;
			pq.add(i, 0);
			while (!pq.isEmpty()) {
				final int u = pq.pollIndex();
				total += pq.getCost(u);
				for (int e = first[u]; e != -1; e = next[e]) {
					pq.relax(dest[e], cost[e]);
				}
			}
		}
		return total;
	}
}
