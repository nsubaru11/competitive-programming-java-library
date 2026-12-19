package lib.graph.tree;

import lib.util.function.*;

/**
 * 全方位木 DP の走査。子孫から順に (子, 親, 論理辺ID) を渡した後、根から順に (親, 子, 論理辺ID) を渡します。
 * 状態の結合や辺をまたぐ変換は呼び出し側で行います。
 */
public final class RerootingDP {
	private RerootingDP() {}

	public static void run(final RootedTree tree, final IntTernaryConsumer bottomUpConsumer, final IntTernaryConsumer topDownConsumer) {
		tree.ensureBuild();
		bottomUp(tree, bottomUpConsumer);
		topDown(tree, topDownConsumer);
	}

	private static void bottomUp(final RootedTree tree, final IntTernaryConsumer bottomUpConsumer) {
		final int[] preorder = tree.preorder, parent = tree.parent, parentEdge = tree.parentEdge;
		for (int i = tree.n - 1; i > 0; i--) {
			final int u = preorder[i];
			bottomUpConsumer.accept(u, parent[u], parentEdge[u]);
		}
	}

	private static void topDown(final RootedTree tree, final IntTernaryConsumer topDownConsumer) {
		final int[] preorder = tree.preorder, dest = tree.dest(), next = tree.next(), first = tree.first(), parent = tree.parent;
		for (int i = 0; i < tree.n; i++) {
			final int u = preorder[i], p = parent[u];
			for (int e = first[u]; e != -1; e = next[e]) {
				final int v = dest[e];
				if (v == p) continue;
				topDownConsumer.accept(u, v, e >> 1);
			}
		}
	}
}
