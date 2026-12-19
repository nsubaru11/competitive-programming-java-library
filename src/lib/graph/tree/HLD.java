package lib.graph.tree;

import java.util.function.*;

import lib.util.function.*;

/**
 * 根付き木の重軽分解。構築は O(n)、LCA とパス分解は O(log n) です。
 * 部分木は HLD 順の [enter(u), exit(u)) に対応し、vertexAt は enter の逆写像、top は重い辺で結んだ列の先頭です。
 * 区間処理には半開区間を渡します。頂点のパスは両端を含み、辺は深い側の頂点に対応させて LCA を除きます。
 * パスの集約には結合的かつ可換な op とその単位元 identity を指定します。
 */
public final class HLD {
	private final RootedTree tree;
	private final int[] enter, exit, top, rev;

	public HLD(final RootedTree tree) {
		tree.ensureBuild();
		this.tree = tree;
		final int n = tree.n, root = tree.root;

		enter = new int[n];
		exit = new int[n];
		top = new int[n];
		rev = new int[n];
		hld(root, root, root, 0);
	}

	public int vertexAt(final int i) {
		return rev[i];
	}

	public int enter(final int u) {
		return enter[u];
	}

	public int exit(final int u) {
		return exit[u];
	}

	public int top(final int u) {
		return top[u];
	}

	public int lca(int u, int v) {
		final int[] depth = tree.depth, parent = tree.parent;
		while (top[u] != top[v]) {
			if (depth[top[u]] < depth[top[v]]) {
				int tmp = u;
				u = v;
				v = tmp;
			}
			u = parent[top[u]];
		}
		return depth[u] < depth[v] ? u : v;
	}

	/** 辺の重みの和を返します。 */
	public long distance(final int u, final int v) {
		final long[] rootDistance = tree.rootDistance;
		return rootDistance[u] + rootDistance[v] - (rootDistance[lca(u, v)] << 1);
	}

	/** k 辺さかのぼった祖先を返します。存在しなければ -1 です。 */
	public int kthAncestor(int u, int k) {
		if (tree.depth[u] < k) return -1;
		while (true) {
			final int len = tree.depth[u] - tree.depth[top[u]];
			if (k <= len) return rev[enter[u] - k];
			k -= len + 1;
			u = tree.parent[top[u]];
		}
	}

	/** u から v へ k 辺進んだ頂点を返します。パス外なら -1 です。 */
	public int jump(final int u, final int v, final int k) {
		final int[] depth = tree.depth;
		final int lcaDepth = depth[lca(u, v)];
		final int du = depth[u] - lcaDepth, dv = depth[v] - lcaDepth;
		if (k <= du) return kthAncestor(u, k);
		else if (k <= du + dv) return kthAncestor(v, du + dv - k);
		else return -1;
	}

	public void updateSubtree(final int u, final IntBinaryConsumer action) {
		action.accept(enter[u], exit[u]);
	}

	public void updateEdge(final int e, final IntConsumer action) {
		final int[] dest = tree.dest(), depth = tree.depth;
		final int u = dest[e << 1], v = dest[e << 1 | 1];
		action.accept(enter[depth[u] > depth[v] ? u : v]);
	}

	public void updateEdge(int u, int v, final IntBinaryConsumer action) {
		final int[] depth = tree.depth, parent = tree.parent;
		while (top[u] != top[v]) {
			if (depth[top[u]] < depth[top[v]]) {
				action.accept(enter[top[v]], enter[v] + 1);
				v = parent[top[v]];
			} else {
				action.accept(enter[top[u]], enter[u] + 1);
				u = parent[top[u]];
			}
		}
		if (enter[u] > enter[v]) {
			final int tmp = u;
			u = v;
			v = tmp;
		}
		if (enter[u] < enter[v]) action.accept(enter[u] + 1, enter[v] + 1);
	}

	public void updateNode(final int u, final IntConsumer action) {
		action.accept(enter[u]);
	}

	public void updateNode(int u, int v, final IntBinaryConsumer action) {
		final int[] depth = tree.depth, parent = tree.parent;
		while (top[u] != top[v]) {
			if (depth[top[u]] < depth[top[v]]) {
				action.accept(enter[top[v]], enter[v] + 1);
				v = parent[top[v]];
			} else {
				action.accept(enter[top[u]], enter[u] + 1);
				u = parent[top[u]];
			}
		}
		if (enter[u] < enter[v]) action.accept(enter[u], enter[v] + 1);
		else action.accept(enter[v], enter[u] + 1);
	}

	public long querySubtree(final int u, final IntBinaryToLongFunction query) {
		return query.applyAsLong(enter[u], exit[u]);
	}

	public long queryEdge(int u, int v, final long identity, final IntBinaryToLongFunction query, final LongBinaryOperator op) {
		final int[] depth = tree.depth, parent = tree.parent;
		long res = identity;
		while (top[u] != top[v]) {
			if (depth[top[u]] < depth[top[v]]) {
				res = op.applyAsLong(res, query.applyAsLong(enter[top[v]], enter[v] + 1));
				v = parent[top[v]];
			} else {
				res = op.applyAsLong(res, query.applyAsLong(enter[top[u]], enter[u] + 1));
				u = parent[top[u]];
			}
		}
		if (enter[u] > enter[v]) {
			int tmp = u;
			u = v;
			v = tmp;
		}
		return enter[u] < enter[v] ? op.applyAsLong(res, query.applyAsLong(enter[u] + 1, enter[v] + 1)) : res;
	}

	public long queryNode(int u, int v, final long identity, final IntBinaryToLongFunction query, final LongBinaryOperator op) {
		final int[] depth = tree.depth, parent = tree.parent;
		long res = identity;
		while (top[u] != top[v]) {
			if (depth[top[u]] < depth[top[v]]) {
				res = op.applyAsLong(res, query.applyAsLong(enter[top[v]], enter[v] + 1));
				v = parent[top[v]];
			} else {
				res = op.applyAsLong(res, query.applyAsLong(enter[top[u]], enter[u] + 1));
				u = parent[top[u]];
			}
		}
		if (enter[u] > enter[v]) {
			final int tmp = u;
			u = v;
			v = tmp;
		}
		return op.applyAsLong(res, query.applyAsLong(enter[u], enter[v] + 1));
	}

	private void hld(final int u, final int p, final int t, final int i) {
		final int[] dest = tree.dest(), next = tree.next(), first = tree.first(), subtreeSize = tree.subtreeSize;
		top[u] = t;
		enter[u] = i;
		rev[i] = u;
		int mx = -1;
		for (int e = first[u]; e != -1; e = next[e]) {
			final int v = dest[e];
			if (v == p) continue;
			if (mx == -1 || subtreeSize[mx] < subtreeSize[v]) mx = v;
		}
		if (mx == -1) {
			exit[u] = i + 1;
			return;
		}
		hld(mx, u, t, i + 1);
		for (int e = first[u], k = i + subtreeSize[mx] + 1; e != -1; e = next[e]) {
			final int v = dest[e];
			if (v == p || v == mx) continue;
			hld(v, u, v, k);
			k += subtreeSize[v];
		}
		exit[u] = i + subtreeSize[u];
	}
}
