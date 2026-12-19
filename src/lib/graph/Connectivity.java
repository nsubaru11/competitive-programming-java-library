package lib.graph;

/** 無向グラフの橋と関節点をスタックによる DFS で求めます。 */
public final class Connectivity {
	// TODO: 二重辺連結成分分解（2-edge-connected components）の実装を行う
	// TODO: 二重頂点連結成分分解（2-vertex-connected components）の実装を行う
	private Connectivity() {}

	public static Result lowLink(final UndirectedGraph graph) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, edgeIter = graph.first.clone();
		final int[] stack = new int[n], parentEdge = new int[n], child = new int[n];
		final int[] ord = new int[n], low = new int[n];
		boolean[] bridge = new boolean[graph.edgeCount()], articulation = new boolean[n];
		for (int i = 0, order = 1; i < n; i++) {
			if (ord[i] != 0) continue;
			stack[0] = i;
			ord[i] = low[i] = order++;
			parentEdge[i] = -1;
			outer:
			for (int len = 1; len > 0; ) {
				final int u = stack[len - 1], pe = parentEdge[u];
				while (edgeIter[u] != -1) {
					final int e = edgeIter[u];
					edgeIter[u] = next[e];
					if (pe == e) continue;
					final int v = dest[e];
					if (ord[v] != 0) {
						if (ord[v] < low[u]) low[u] = ord[v];
						continue;
					}
					parentEdge[v] = e ^ 1;
					ord[v] = low[v] = order++;
					stack[len++] = v;
					continue outer;
				}
				len--;
				if (u == i) continue;
				final int pu = dest[pe];
				if (low[pu] > low[u]) low[pu] = low[u];
				if (low[u] > ord[pu]) bridge[pe >> 1] = true;
				if (low[u] >= ord[pu]) articulation[pu] = true;
				child[pu]++;
			}
			articulation[i] = child[i] >= 2;
		}
		return new Result(ord, low, bridge, articulation);
	}

	/** DFS 順 ord、low-link 値 low、関節点 articulation は頂点番号、橋 bridge は論理辺IDで直接参照します。 */
	public static class Result {
		public final int[] ord;
		public final int[] low;
		public final boolean[] bridge;
		public final boolean[] articulation;

		private Result(final int[] ord, final int[] low, final boolean[] bridge, final boolean[] articulation) {
			this.ord = ord;
			this.low = low;
			this.bridge = bridge;
			this.articulation = articulation;
		}

		public boolean isBridge(final int e) {
			return bridge[e];
		}

		public boolean isArticulation(final int u) {
			return articulation[u];
		}
	}
}
