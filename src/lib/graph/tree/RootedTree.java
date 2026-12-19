package lib.graph.tree;

import lib.util.function.*;

import static java.util.Arrays.*;

/**
 * 根付き木の DFS 情報。全辺を追加してから参照します。初回参照時に O(n) で構築し、以後は木を変更しないでください。
 * 根の親は根自身、親辺IDは -1、深さは 0 です。rootDistance は重み付き距離、isAncestor は自身も祖先に含めます。
 * 部分木の更新・集約には行きがけ順の [in(u), out(u)) を渡します。preorderAt は in の逆写像です。
 */
public final class RootedTree extends Tree {
	public final int root;
	int[] depth, parent, parentEdge, subtreeSize, preorder, in, out;
	long[] rootDistance;
	private boolean init = false;

	public RootedTree(final int n, final int r) {
		super(n);
		this.root = r;
	}

	public int parent(final int u) {
		ensureBuild();
		return parent[u];
	}

	public int parentEdge(final int u) {
		ensureBuild();
		return parentEdge[u];
	}

	public int depth(final int u) {
		ensureBuild();
		return depth[u];
	}

	public int subtreeSize(final int u) {
		ensureBuild();
		return subtreeSize[u];
	}

	public int preorderAt(final int i) {
		ensureBuild();
		return preorder[i];
	}

	public int in(final int u) {
		ensureBuild();
		return in[u];
	}

	public int out(final int u) {
		ensureBuild();
		return out[u];
	}

	public long rootDistance(final int u) {
		ensureBuild();
		return rootDistance[u];
	}

	public boolean isAncestor(final int u, final int v) {
		ensureBuild();
		return in[u] <= in[v] && in[v] < out[u];
	}

	public void updateSubtree(final int u, final IntBinaryConsumer action) {
		ensureBuild();
		action.accept(in[u], out[u]);
	}

	public long querySubtree(final int u, final IntBinaryToLongFunction query) {
		ensureBuild();
		return query.applyAsLong(in[u], out[u]);
	}

	void ensureBuild() {
		if (init) return;
		depth = new int[n];
		parent = new int[n];
		parentEdge = new int[n];
		subtreeSize = new int[n];
		in = new int[n];
		out = new int[n];
		preorder = new int[n];
		rootDistance = new long[n];
		dfs();
		init = true;
	}

	private void dfs() {
		int[] stack = new int[n], edgeIter = first.clone();
		stack[0] = root;
		fill(in, -1);
		fill(parent, -1);
		fill(subtreeSize, 1);
		parent[root] = root;
		parentEdge[root] = -1;
		outer:
		for (int len = 1, counter = 0; len > 0; ) {
			final int u = stack[len - 1];
			if (in[u] == -1) preorder[in[u] = counter++] = u;
			while (edgeIter[u] != -1) {
				final int e = edgeIter[u], v = dest[e];
				edgeIter[u] = next[e];
				if (v == parent[u]) continue;
				parent[v] = u;
				parentEdge[v] = e >> 1;
				depth[v] = depth[u] + 1;
				rootDistance[v] = rootDistance[u] + cost[e];
				stack[len++] = v;
				continue outer;
			}
			out[u] = counter;
			len--;
		}
		for (int i = n - 1; i > 0; i--) {
			final int u = preorder[i];
			subtreeSize[parent[u]] += subtreeSize[u];
		}
	}
}
