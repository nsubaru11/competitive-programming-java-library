package lib.graph.tree;

/**
 * 根付き木の入退場を長さ 2N の列に記録します。構築時間・追加領域は O(N) です。
 * enter・exit は入退場の位置、eventAt はその位置の頂点を返します。LCA 用の往復列とは異なります。
 */
public final class EulerTour {
	final int[] event;
	private final RootedTree tree;

	public EulerTour(final RootedTree tree) {
		tree.ensureBuild();
		this.tree = tree;
		final int n = tree.n;
		event = new int[n << 1];
		final int[] in = tree.in, out = tree.out, depth = tree.depth;
		for (final int u : tree.preorder) {
			event[(in[u] << 1) - depth[u]] = u;
			event[(out[u] << 1) - depth[u] - 1] = u;
		}
	}

	public int length() {
		return event.length;
	}

	public int eventAt(final int i) {
		return event[i];
	}

	public int enter(final int u) {
		return (tree.in[u] << 1) - tree.depth[u];
	}

	public int exit(final int u) {
		return (tree.out[u] << 1) - tree.depth[u] - 1;
	}
}
