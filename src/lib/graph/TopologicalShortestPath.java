package lib.graph;

import static java.util.Arrays.*;

/**
 * DAG 上で1つ以上の始点からの最短経路を求めます。末尾が {@code Longest} のメソッドは最長経路を求めます。
 * 負辺を使えます。閉路があると {@code IllegalArgumentException} を投げます。
 * <p>{@code solve} 系は距離と経路復元情報、{@code dist} 系は距離、{@code path} 系は始点から終点への頂点列を返します。
 * 到達不能なら距離は {@link Long#MAX_VALUE}、経路は {@code null} です。
 * 頂点数 n、辺数 m に対し時間は O(n + m)、追加領域は O(n) です。
 */
public final class TopologicalShortestPath {
	private static final long INF = Long.MAX_VALUE;

	private TopologicalShortestPath() {}

	public static PathResult solve(final DirectedGraph graph, final int s) {
		return solveInternal(graph, new int[]{s}, false);
	}

	public static PathResult solve(final DirectedGraph graph, final int... s) {
		return solveInternal(graph, s, false);
	}

	public static PathResult solveLongest(final DirectedGraph graph, final int s) {
		return solveInternal(graph, new int[]{s}, true);
	}

	public static PathResult solveLongest(final DirectedGraph graph, final int... s) {
		return solveInternal(graph, s, true);
	}

	private static PathResult solveInternal(final DirectedGraph graph, final int[] s, final boolean longest) {
		final int[] order = GraphUtils.topologicalSort(graph);
		if (order == null) throw new IllegalArgumentException("graph has a cycle");

		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first;
		final long[] cost = graph.cost;
		final int[] parent = new int[n];
		fill(parent, -1);
		final long[] dist = new long[n];
		fill(dist, INF);
		for (final int si : s) {
			parent[si] = si;
			dist[si] = 0;
		}

		for (final int u : order) {
			final long du = dist[u];
			if (du == INF) continue;
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				final long dv = du + (longest ? -cost[e] : cost[e]);
				if (dv < dist[v]) {
					dist[v] = dv;
					parent[v] = u;
				}
			}
		}

		if (longest) {
			for (int v = 0; v < n; v++) {
				if (dist[v] != INF) dist[v] = -dist[v];
			}
		}
		return new PathResult(s, dist, parent);
	}

	public static long[] dist(final DirectedGraph graph, final int s) {
		final PathResult res = solve(graph, s);
		return res.dist;
	}

	public static long[] dist(final DirectedGraph graph, final int... s) {
		final PathResult res = solve(graph, s);
		return res.dist;
	}

	public static long[] distLongest(final DirectedGraph graph, final int s) {
		final PathResult res = solveLongest(graph, s);
		return res.dist;
	}

	public static long[] distLongest(final DirectedGraph graph, final int... s) {
		final PathResult res = solveLongest(graph, s);
		return res.dist;
	}

	public static long dist(final DirectedGraph graph, final int s, final int g) {
		final PathResult res = solve(graph, s);
		return res.dist[g];
	}

	public static long distLongest(final DirectedGraph graph, final int s, final int g) {
		final PathResult res = solveLongest(graph, s);
		return res.dist[g];
	}

	public static int[] path(final DirectedGraph graph, final int s, final int g) {
		final PathResult res = solve(graph, s);
		return res.pathTo(g);
	}

	public static int[] pathLongest(final DirectedGraph graph, final int s, final int g) {
		final PathResult res = solveLongest(graph, s);
		return res.pathTo(g);
	}
}
