package lib.graph;

import static java.util.Arrays.*;

/**
 * 負辺を許すグラフの最短路を求めます。時間 O(nm)、追加領域 O(n)。
 * solve は単一・複数始点からの距離と復元情報を返します。距離は到達不能なら {@link Long#MAX_VALUE}、負閉路の影響下では {@link Long#MIN_VALUE} です。
 * path は両端を含む頂点列を返し、有限の最短路がなければ null を返します。
 */
public final class BellmanFord {
	private static final long INF = Long.MAX_VALUE;
	private static final long NINF = Long.MIN_VALUE;

	private BellmanFord() {}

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
		for (final int si : s) {
			parent[si] = si;
			dist[si] = 0;
		}

		for (int k = 1; k < n; k++) {
			boolean updated = false;
			for (int u = 0; u < n; u++) {
				final long du = dist[u];
				if (du == INF) continue;
				for (int e = first[u]; e != -1; e = next[e]) {
					final int v = dest[e];
					final long c = cost[e];
					if (dist[v] > du + c) {
						dist[v] = du + c;
						parent[v] = u;
						updated = true;
					}
				}
			}
			if (!updated) break;
		}

		final boolean[] affected = new boolean[n];
		final int[] q = new int[n];
		int tail = 0;
		for (int u = 0; u < n; u++) {
			final long du = dist[u];
			if (du == INF) continue;
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (dist[v] > du + cost[e] && !affected[v]) {
					affected[v] = true;
					q[tail++] = v;
				}
			}
		}

		for (int head = 0; head < tail; head++) {
			final int u = q[head];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (affected[v]) continue;
				affected[v] = true;
				q[tail++] = v;
			}
		}

		for (int i = 0; i < tail; i++) {
			final int v = q[i];
			dist[v] = NINF;
			parent[v] = -1;
		}
		return new PathResult(s, tail > 0, dist, parent);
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
		final PathResult res = solve(graph, s);
		return res.dist[g];
	}

	public static int[] path(final Graph graph, final int s, final int g) {
		final PathResult res = solve(graph, s);
		return res.pathTo(g);
	}
}
