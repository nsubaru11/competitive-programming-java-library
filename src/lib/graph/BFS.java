package lib.graph;

import static java.util.Arrays.*;

/**
 * 辺の重みがすべて 1 のグラフの最短路を求めます。時間 O(V + E)。
 * solve は単一・複数始点からの距離と復元情報を返します。距離は到達不能なら {@link Long#MAX_VALUE} です。
 * path は両端を含む頂点列を返し、有限の最短路がなければ null を返します。
 */
public final class BFS {
	private static final long INF = Long.MAX_VALUE;

	private BFS() {}

	public static PathResult solve(final Graph graph, final int s) {
		return solveInternal(graph, new int[]{s});
	}

	public static PathResult solve(final Graph graph, final int... s) {
		return solveInternal(graph, s);
	}

	private static PathResult solveInternal(final Graph graph, final int[] s) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first;
		final int[] parent = new int[n];
		fill(parent, -1);
		final long[] dist = new long[n];
		fill(dist, INF);
		final int[] dq = new int[n];
		int tail = 0;
		for (final int si : s) {
			if (dist[si] == 0) continue;
			parent[si] = si;
			dist[si] = 0;
			dq[tail++] = si;
		}

		for (int head = 0; head < tail; head++) {
			final int u = dq[head];
			final long du = dist[u];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (dist[v] != INF) continue;
				dist[v] = du + 1;
				parent[v] = u;
				dq[tail++] = v;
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
		if (s == g) return 0;
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first;
		final long[] dist = new long[n];
		fill(dist, INF);
		dist[s] = 0;
		final int[] dq = new int[n];
		dq[0] = s;

		for (int head = 0, tail = 1; head < tail; head++) {
			final int u = dq[head];
			final long du = dist[u];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (dist[v] != INF) continue;
				dist[v] = du + 1;
				if (v == g) return dist[v];
				dq[tail++] = v;
			}
		}
		return dist[g];
	}

	public static int[] path(final Graph graph, final int s, final int g) {
		final PathResult res = solve(graph, s);
		return res.pathTo(g);
	}
}
