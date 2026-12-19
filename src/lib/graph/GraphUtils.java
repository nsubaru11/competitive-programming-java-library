package lib.graph;

import static java.util.Arrays.*;

/**
 * グラフの探索・閉路検出・強連結成分分解を行います。
 * {@code findCycle} は有向・無向ともに最初に見つけた閉路を返し、閉路がなければ {@code null} を返します。
 */
public final class GraphUtils {

	private GraphUtils() {}

	public static boolean isBipartite(final UndirectedGraph graph) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first;
		final int[] q = new int[n], color = new int[n];
		int tail = 0;
		for (int i = 0; i < n; i++) {
			if (color[i] != 0) continue;
			q[tail++] = i;
			color[i] = 1;
			for (int head = tail - 1; head < tail; head++) {
				final int u = q[head], cu = color[u];
				for (int e = first[u]; e != -1; e = next[e]) {
					final int v = dest[e];
					if (color[v] == cu) return false;
					if (color[v] != 0) continue;
					q[tail++] = v;
					color[v] = -cu;
				}
			}
		}
		return true;
	}

	/** 幅優先探索の訪問順に頂点を返します。同じ始点を複数回指定しても1回だけ訪問します。 */
	public static int[] bfs(final Graph graph, final int s) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first;
		final int[] q = new int[n];
		final boolean[] visited = new boolean[n];
		q[0] = s;
		visited[s] = true;
		int tail = 1;
		for (int head = 0; head < tail; head++) {
			final int u = q[head];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (visited[v]) continue;
				q[tail++] = v;
				visited[v] = true;
			}
		}
		return copyOfRange(q, 0, tail);
	}

	public static int[] bfs(final Graph graph, final int... s) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first;
		final int[] q = new int[n];
		final boolean[] visited = new boolean[n];
		int tail = 0;
		for (final int si : s) {
			if (visited[si]) continue;
			q[tail++] = si;
			visited[si] = true;
		}
		for (int head = 0; head < tail; head++) {
			final int u = q[head];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (visited[v]) continue;
				q[tail++] = v;
				visited[v] = true;
			}
		}
		return copyOfRange(q, 0, tail);
	}

	/** トポロジカル順に頂点を返します。閉路があれば {@code null} を返します。 */
	public static int[] topologicalSort(final DirectedGraph graph) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first, inDegree = graph.inDegree;
		final int[] degree = new int[n];
		System.arraycopy(inDegree, 0, degree, 0, n);
		final int[] q = new int[n];
		int tail = 0;
		for (int i = 0; i < n; i++) if (degree[i] == 0) q[tail++] = i;
		for (int head = 0; head < tail; head++) {
			final int u = q[head];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (--degree[v] == 0) q[tail++] = v;
			}
		}
		return tail == n ? q : null;
	}

	public static boolean hasCycle(final DirectedGraph graph) {
		return topologicalSort(graph) == null;
	}

	public static Cycle findCycle(final DirectedGraph graph) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, edgeIter = graph.first.clone();
		final int[] stack = new int[n], state = new int[n], parent = new int[n], parentEdge = new int[n];
		for (int i = 0; i < n; i++) {
			if (state[i] != 0) continue;
			stack[0] = i;
			state[i] = 1;
			parentEdge[i] = -1;
			outer:
			for (int len = 1; len > 0; ) {
				final int u = stack[len - 1];
				while (edgeIter[u] != -1) {
					final int e = edgeIter[u], v = dest[e];
					edgeIter[u] = next[e];
					if (state[v] == 1) {
						final int[] vertices = new int[len], edges = new int[len];
						int head = len;
						edges[head - 1] = e;
						for (int vi = u; vi != v; vi = parent[vi]) {
							vertices[--head] = vi;
							edges[head - 1] = parentEdge[vi];
						}
						vertices[--head] = v;
						return new Cycle(copyOfRange(vertices, head, len), copyOfRange(edges, head, len));
					}
					if (state[v] == 2) continue;
					stack[len++] = v;
					state[v] = 1;
					parent[v] = u;
					parentEdge[v] = e;
					continue outer;
				}
				state[u] = 2;
				len--;
			}
		}
		return null;
	}

	public static Cycle findCycle(final UndirectedGraph graph) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, edgeIter = graph.first.clone();
		final int[] state = new int[n], stack = new int[n], parentEdge = new int[n];
		for (int i = 0; i < n; i++) {
			if (state[i] != 0) continue;
			stack[0] = i;
			state[i] = 1;
			parentEdge[i] = -1;
			outer:
			for (int len = 1; len > 0; ) {
				final int u = stack[len - 1], pe = parentEdge[u];
				while (edgeIter[u] != -1) {
					final int e = edgeIter[u];
					edgeIter[u] = next[e];
					if (pe == e) continue;
					final int v = dest[e];
					if (state[v] == 1) {
						final int[] vertices = new int[len], edges = new int[len];
						int head = len;
						edges[head - 1] = e >> 1;
						for (int vi = u; vi != v; vi = dest[parentEdge[vi]]) {
							vertices[--head] = vi;
							edges[head - 1] = parentEdge[vi] >> 1;
						}
						vertices[--head] = v;
						return new Cycle(copyOfRange(vertices, head, len), copyOfRange(edges, head, len));
					}
					if (state[v] == 2) continue;
					stack[len++] = v;
					state[v] = 1;
					parentEdge[v] = e ^ 1;
					continue outer;
				}
				state[u] = 2;
				len--;
			}
		}
		return null;
	}

	public static boolean hasCycle(final UndirectedGraph graph) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, first = graph.first;
		final int[] parentEdge = new int[n], q = new int[n];
		fill(parentEdge, -1);
		for (int i = 0; i < n; i++) {
			if (parentEdge[i] != -1) continue;
			q[0] = i;
			parentEdge[i] = -2;
			for (int head = 0, tail = 1; head < tail; head++) {
				final int u = q[head], pe = parentEdge[u];
				for (int e = first[u]; e != -1; e = next[e]) {
					if (pe == e) continue;
					final int v = dest[e];
					if (parentEdge[v] != -1) return true;
					parentEdge[v] = e ^ 1;
					q[tail++] = v;
				}
			}
		}
		return false;
	}

	/** 強連結成分ごとの頂点配列を縮約グラフのトポロジカル順に返します。成分内の順序は DFS に依存します。 */
	public static int[][] scc(final DirectedGraph graph) {
		final int n = graph.n;
		final int[] dest = graph.dest, next = graph.next, edgeIter = graph.first.clone();
		final int[] stack = new int[n], sccStack = new int[n];
		final int[] sccList = new int[n], sep = new int[n + 1];
		final boolean[] onSccStack = new boolean[n];
		final int[] ord = new int[n], low = new int[n];
		int sepPtr = 1;
		for (int i = 0, stackPtr = 0, sccPtr = 0, order = 1, listPtr = 0; i < n; i++) {
			if (ord[i] != 0) continue;
			stack[stackPtr++] = i;
			outer:
			while (stackPtr > 0) {
				final int u = stack[stackPtr - 1];
				if (ord[u] == 0) {
					ord[u] = low[u] = order++;
					sccStack[sccPtr++] = u;
					onSccStack[u] = true;
				}
				while (edgeIter[u] != -1) {
					final int e = edgeIter[u], v = dest[e];
					edgeIter[u] = next[e];
					if (ord[v] == 0) {
						stack[stackPtr++] = v;
						continue outer;
					}
					if (onSccStack[v] && ord[v] < low[u]) low[u] = ord[v];
				}
				if (stackPtr > 1) {
					final int p = stack[stackPtr - 2];
					if (low[u] < low[p]) low[p] = low[u];
				}
				if (low[u] == ord[u]) {
					int v;
					do {
						v = sccStack[--sccPtr];
						onSccStack[v] = false;
						sccList[listPtr++] = v;
					} while (u != v);
					sep[sepPtr++] = listPtr;
				}
				stackPtr--;
			}
		}
		final int groupCount = sepPtr - 1;
		final int[][] res = new int[groupCount][];
		for (int i = 0, r = sep[groupCount]; i < groupCount; i++) {
			final int l = sep[groupCount - i - 1], len = r - l;
			final int[] grp = new int[len];
			System.arraycopy(sccList, l, grp, 0, len);
			res[i] = grp;
			r = l;
		}
		return res;
	}

	/** 辺 {@code edges[i]} は頂点 {@code vertices[i]} から次の頂点へ進み、最後の辺で先頭に戻ります。 */
	public record Cycle(int[] vertices, int[] edges) {
		public int size() {
			return vertices.length;
		}
	}
}
