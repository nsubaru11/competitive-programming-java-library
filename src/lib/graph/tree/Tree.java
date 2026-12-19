package lib.graph.tree;

import lib.graph.*;

/**
 * 連結な木。diameter は辺数、diameterCost は非負の辺重みの和で直径を求めます。ともに O(n) です。
 */
public class Tree extends UndirectedGraph {

	public Tree(final int n) {
		super(n, n - 1);
	}

	public int diameter() {
		final int[] qV = new int[n], qL = new int[n], qF = new int[n];
		for (int head = 0, tail = 1; tail < n; head++) {
			final int u = qV[head], nl = qL[head] + 1, from = qF[head];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (from == v) continue;
				qV[tail] = v;
				qL[tail] = nl;
				qF[tail++] = u;
			}
		}
		qV[0] = qV[n - 1];
		qL[0] = 0;
		qF[0] = -1;
		for (int head = 0, tail = 1; tail < n; head++) {
			final int u = qV[head], nl = qL[head] + 1, from = qF[head];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (from == v) continue;
				qV[tail] = v;
				qL[tail] = nl;
				qF[tail++] = u;
			}
		}
		return qL[n - 1];
	}

	public long diameterCost() {
		final int[] qV = new int[n], qF = new int[n];
		final long[] qL = new long[n];
		int mx = 0;
		for (int head = 0, tail = 1; tail < n; head++) {
			final int u = qV[head], from = qF[head];
			final long l = qL[head];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (from == v) continue;
				qV[tail] = v;
				qL[tail] = l + cost[e];
				if (qL[tail] > qL[mx]) mx = tail;
				qF[tail++] = u;
			}
		}
		qV[0] = qV[mx];
		qL[0] = 0;
		qF[0] = -1;
		mx = 0;
		for (int head = 0, tail = 1; tail < n; head++) {
			final int u = qV[head], from = qF[head];
			final long l = qL[head];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (from == v) continue;
				qV[tail] = v;
				qL[tail] = l + cost[e];
				if (qL[tail] > qL[mx]) mx = tail;
				qF[tail++] = u;
			}
		}
		return qL[mx];
	}

	int[] dest() {
		return dest;
	}

	int[] next() {
		return next;
	}

	int[] first() {
		return first;
	}

	long[] cost() {
		return cost;
	}

	public Diameter findDiameter() {
		// TODO: 木の直径を求める
		final int[] qV = new int[n], qF = new int[n];
		final long[] qL = new long[n];
		int mx = 0;
		for (int head = 0, tail = 1; tail < n; head++) {
			final int u = qV[head], from = qF[head];
			final long l = qL[head];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (from == v) continue;
				qV[tail] = v;
				qL[tail] = l + cost[e];
				if (qL[tail] > qL[mx]) mx = tail;
				qF[tail++] = u;
			}
		}
		qV[0] = qV[mx];
		qL[0] = 0;
		qF[0] = -1;
		mx = 0;
		for (int head = 0, tail = 1; tail < n; head++) {
			final int u = qV[head], from = qF[head];
			final long l = qL[head];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (from == v) continue;
				qV[tail] = v;
				qL[tail] = l + cost[e];
				if (qL[tail] > qL[mx]) mx = tail;
				qF[tail++] = u;
			}
		}
		return null;
	}

	/** 直径上で edges[i] は vertices[i] と vertices[i + 1] を結びます。length は頂点数です。 */
	public record Diameter(int[] vertices, int[] edges, long cost) {
		public int length() {
			return vertices.length;
		}

		public long cost() {
			// TODO: 直径の総コストを返す
			return vertices.length;
		}
	}
}
