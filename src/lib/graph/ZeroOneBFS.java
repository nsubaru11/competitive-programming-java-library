package lib.graph;

import lib.ds.arrays.*;

import static java.util.Arrays.*;

/**
 * 辺の重みが 0 または 1 のグラフの最短路を求めます。時間 O(V + E)。
 * solve は単一・複数始点からの距離と復元情報を返します。距離は到達不能なら {@link Long#MAX_VALUE} です。
 * path は両端を含む頂点列を返し、有限の最短路がなければ null を返します。
 */
public final class ZeroOneBFS {
	private static final long INF = Long.MAX_VALUE;

	private ZeroOneBFS() {}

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
		final long[] dist = new long[n];
		fill(dist, INF);
		final IntArrayDeque dq = new IntArrayDeque(n);
		for (final int si : s) {
			parent[si] = si;
			dist[si] = 0;
			dq.addLast(si);
		}
		final boolean[] visited = new boolean[n];

		while (!dq.isEmpty()) {
			final int u = dq.removeFirst();
			if (visited[u]) continue;
			visited[u] = true;
			final long du = dist[u];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				final long c = cost[e];
				if (dist[v] > du + c) {
					dist[v] = du + c;
					parent[v] = u;
					if (c == 0) dq.addFirst(v);
					else dq.addLast(v);
				}
			}
		}
		return new PathResult(s, dist, parent);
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
		final long[] dist = new long[n];
		fill(dist, INF);
		dist[s] = 0;
		final IntArrayDeque dq = new IntArrayDeque(n);
		dq.addLast(s);
		final boolean[] visited = new boolean[n];

		while (!dq.isEmpty()) {
			final int u = dq.removeFirst();
			if (u == g) break;
			if (visited[u]) continue;
			visited[u] = true;
			final long du = dist[u];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				final long c = cost[e];
				if (dist[v] > du + c) {
					dist[v] = du + c;
					if (c == 0) dq.addFirst(v);
					else dq.addLast(v);
				}
			}
		}
		return dist[g];
	}

	public static int[] path(final Graph graph, final int s, final int g) {
		final PathResult res = solve(graph, s);
		return res.pathTo(g);
	}
}
