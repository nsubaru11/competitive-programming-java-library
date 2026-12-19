package lib.graph;

import java.util.*;

/**
 * 単一・複数始点の最短路。距離は到達不能なら {@link Long#MAX_VALUE}、負閉路の影響下では {@link Long#MIN_VALUE} です。後者でも reachable は true です。
 * 有限の最短路があれば pathTo は両端を含む頂点列を返し、始点の親は自身です。なければ parent は -1、pathTo は null です。
 */
public final class PathResult {
	private static final long INF = Long.MAX_VALUE, NINF = Long.MIN_VALUE;

	public final int[] s;
	public final boolean hasNegCycle;
	public final long[] dist;
	public final int[] parent;

	PathResult(final int s, final long[] dist, final int[] parent) {
		this(new int[]{s}, false, dist, parent);
	}

	PathResult(final int[] s, final long[] dist, final int[] parent) {
		this(s, false, dist, parent);
	}

	PathResult(final int s, final boolean hasNegCycle, final long[] dist, final int[] parent) {
		this(new int[]{s}, hasNegCycle, dist, parent);
	}

	PathResult(final int[] s, final boolean hasNegCycle, final long[] dist, final int[] parent) {
		this.s = s;
		this.hasNegCycle = hasNegCycle;
		this.dist = dist;
		this.parent = parent;
	}

	public long distTo(final int v) {
		return dist[v];
	}

	public boolean reachable(final int v) {
		return dist[v] != INF;
	}

	public int parent(final int v) {
		return parent[v];
	}

	public int[] pathTo(final int v) {
		final long d = distTo(v);
		if (d == INF || d == NINF) return null;
		final int[] tmp = new int[dist.length];
		int len = 0, p = v;
		for (; p != parent[p]; p = parent[p]) tmp[len++] = p;
		tmp[len++] = p;
		final int[] res = new int[len];
		for (int i = 0; i < len; i++) res[i] = tmp[len - i - 1];
		return res;
	}

	@Override
	public String toString() {
		return "s: " + Arrays.toString(s) + '\n' + "hasNegCycle: " + hasNegCycle + '\n' + "dist: " + Arrays.toString(dist) + '\n' + "parent: " + Arrays.toString(parent);
	}
}
