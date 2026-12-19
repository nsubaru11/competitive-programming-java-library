package lib.graph;

import java.util.function.*;

import static java.util.Arrays.*;

/**
 * 前方スター形式の隣接リストです。頂点数 n と内部辺の容量は固定で、無向辺は内部辺2本で表します。
 * <p>{@code setAll} は辺を消去して m 本読み込み、{@code addAll} は count 本を追加します。重みの既定値は1です。
 * 現在の論理辺数は {@code edgeCount()} で取得します。{@code cost} は論理辺の ID を受け取ります。
 * <p>有向グラフの {@code degree} は入次数と出次数の和です。{@code adj} と {@code adjEdgeIds} は出辺だけを扱います。
 */
public abstract class Graph {
	public final int n, m;
	protected final int[] dest, next, first;
	protected final long[] cost;
	protected int edgePtr = 0;

	protected Graph(final int n, final int m, final int edgeCapacity) {
		this.n = n;
		this.m = m;
		dest = new int[edgeCapacity];
		next = new int[edgeCapacity];
		first = new int[n];
		fill(first, -1);
		cost = new long[edgeCapacity];
	}

	public void setAll(final IntSupplier u, final IntSupplier v) {
		clear();
		addAll(m, u, v);
	}

	public void setAll(final IntSupplier u, final IntSupplier v, final LongSupplier c) {
		clear();
		addAll(m, u, v, c);
	}

	public void add(final int u, final int v) {
		add(u, v, 1);
	}

	public abstract void add(final int u, final int v, final long c);

	/** 内部辺を1本追加します。 */
	protected final void addEdge(final int u, final int v, final long c) {
		dest[edgePtr] = v;
		next[edgePtr] = first[u];
		cost[edgePtr] = c;
		first[u] = edgePtr++;
	}

	public void addAll(int count, final IntSupplier u, final IntSupplier v) {
		while (count-- > 0) add(u.getAsInt(), v.getAsInt(), 1);
	}

	public void addAll(int count, final IntSupplier u, final IntSupplier v, final LongSupplier c) {
		while (count-- > 0) add(u.getAsInt(), v.getAsInt(), c.getAsLong());
	}

	public void clear() {
		if (edgePtr == 0) return;
		fill(first, -1);
		edgePtr = 0;
	}

	public abstract int edgeCount();

	public abstract long cost(final int e);

	public abstract int degree(final int v);

	public abstract int[] adj(final int u);

	public abstract int[] adjEdgeIds(final int u);
}
