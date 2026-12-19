package lib.graph;

import static java.util.Arrays.*;

/** 全頂点対の最短距離を時間 O(n³)、追加領域 O(n²) で求めます。 */
public final class WarshallFloyd {
	private static final long INF = Long.MAX_VALUE;
	private static final long NINF = Long.MIN_VALUE;

	private WarshallFloyd() {}

	public static Result solve(final Graph graph) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first;
		final long[] cost = graph.cost;
		final long[][] dist = new long[n][n];
		for (int u = 0; u < n; u++) {
			fill(dist[u], INF);
			dist[u][u] = 0;
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				final long c = cost[e];
				if (c < dist[u][v]) dist[u][v] = c;
			}
		}

		for (int via = 0; via < n; via++) {
			final long[] viaRow = dist[via];
			for (int from = 0; from < n; from++) {
				final long[] fromRow = dist[from];
				final long fromToVia = fromRow[via];
				if (fromToVia == INF) continue;
				for (int to = 0; to < n; to++) {
					final long viaToTo = viaRow[to];
					if (viaToTo == INF) continue;
					final long candidate = fromToVia + viaToTo;
					if (candidate < fromRow[to]) fromRow[to] = candidate;
				}
			}
		}
		final boolean[] negative = new boolean[n];
		boolean hasNegCycle = false;
		for (int v = 0; v < n; v++) {
			if (dist[v][v] < 0) {
				negative[v] = true;
				hasNegCycle = true;
			}
		}
		for (int via = 0; via < n; via++) {
			if (!negative[via]) continue;
			final long[] viaRow = dist[via];
			for (int from = 0; from < n; from++) {
				final long[] fromRow = dist[from];
				if (fromRow[via] == INF) continue;
				for (int to = 0; to < n; to++) {
					if (viaRow[to] != INF) fromRow[to] = NINF;
				}
			}
		}
		return new Result(hasNegCycle, dist);
	}

	/** 距離は到達不能なら {@link Long#MAX_VALUE}、負閉路の影響下では {@link Long#MIN_VALUE} です。後者でも reachable は true です。 */
	public static final class Result {
		public final boolean hasNegCycle;
		public final long[][] dist;

		private Result(final boolean hasNegCycle, final long[][] dist) {
			this.hasNegCycle = hasNegCycle;
			this.dist = dist;
		}

		public long dist(final int u, final int v) {
			return dist[u][v];
		}

		public boolean reachable(final int u, final int v) {
			return dist[u][v] != INF;
		}

	}
}
