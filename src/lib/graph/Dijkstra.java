package lib.graph;

import lib.ds.priorityqueue.*;

import static java.util.Arrays.*;

/**
 * 非負重み付きグラフの最短路を求めます。時間 O((n + m) log n)、追加領域 O(n)。
 * solve は単一・複数始点からの距離と復元情報を返します。距離は到達不能なら {@link Long#MAX_VALUE} です。
 * path は両端を含む頂点列を返し、有限の最短路がなければ null を返します。
 */
public final class Dijkstra {
	private static final long INF = Long.MAX_VALUE;

	private Dijkstra() {}

	public static PathResult solve(final Graph graph, final int s) {
		return solveInternal(graph, new int[]{s});
	}

	public static PathResult solve(final Graph graph, final int... s) {
		return solveInternal(graph, s);
	}

	private static PathResult solveInternal(final Graph graph, final int[] s) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first;
		final long[] cost = graph.cost;
		final int[] parent = new int[n];
		fill(parent, -1);
		final LongIndexedPriorityQueue dist = new LongIndexedPriorityQueue(n);
		for (final int si : s) {
			parent[si] = si;
			dist.add(si, 0);
		}

		while (!dist.isEmpty()) {
			final int u = dist.peekIndex();
			final long du = dist.poll();
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				final long c = cost[e];
				if (dist.relax(v, du + c)) parent[v] = u;
			}
		}
		final long[] res = new long[graph.n];
		setAll(res, i -> dist.getCostOrDefault(i, INF));
		return new PathResult(s, res, parent);
	}

	public static long[] dist(final Graph graph, final int s) {
		final PathResult res = solve(graph, s);
		return res.dist;
	}

	public static long[] dist(final Graph graph, final int... s) {
		final PathResult res = solve(graph, s);
		return res.dist;
	}

	public static long dist(final Graph graph, final int s, final int g) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first;
		final long[] cost = graph.cost;
		final LongIndexedPriorityQueue dist = new LongIndexedPriorityQueue(n);
		dist.add(s, 0);

		while (!dist.isEmpty()) {
			final int u = dist.peekIndex();
			if (u == g) break;
			final long du = dist.poll();
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				final long c = cost[e];
				dist.relax(v, du + c);
			}
		}
		return dist.getCostOrDefault(g, INF);
	}

	public static int[] path(final Graph graph, final int s, final int g) {
		final PathResult res = solve(graph, s);
		return res.pathTo(g);
	}
}
