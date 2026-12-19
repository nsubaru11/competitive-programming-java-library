package lib.ds.unionfind;

import java.util.*;

/** 連結成分ごとに頂点数 size と辺数 pathCount を管理します。辺数には多重辺・自己ループも含みます。 */
public final class UnionFind {
	private final int[] root, rank, size, path;
	private int cnt;

	public UnionFind(final int n) {
		cnt = n;
		root = new int[n];
		rank = new int[n];
		size = new int[n];
		path = new int[n];
		for (int i = 0; i < n; i++) {
			size[i] = 1;
			root[i] = i;
		}
	}

	public int find(final int i) {
		return i != root[i] ? root[i] = find(root[i]) : i;
	}

	public boolean isConnected(final int x, final int y) {
		return find(x) == find(y);
	}

	/** 辺を追加し、異なる成分を併合したときだけ true を返します。 */
	public boolean union(final int x, final int y) {
		int rx = find(x);
		int ry = find(y);
		path[rx]++;
		if (rx == ry) return false;
		if (rank[rx] < rank[ry]) {
			int tmp = rx;
			rx = ry;
			ry = tmp;
		}
		if (rank[rx] == rank[ry]) rank[rx]++;
		root[ry] = rx;
		path[rx] += path[ry];
		size[rx] += size[ry];
		cnt--;
		return true;
	}

	public int groupCount() {
		return cnt;
	}

	public int pathCount(final int i) {
		return path[find(i)];
	}

	public int size(final int i) {
		return size[find(i)];
	}

	/** 各代表元に所属頂点のリストを対応付けます。 */
	public Map<Integer, List<Integer>> groups() {
		Map<Integer, List<Integer>> groups = new HashMap<>(cnt);
		for (int i = 0; i < root.length; i++) {
			groups.computeIfAbsent(find(i), k -> new ArrayList<>()).add(i);
		}
		return groups;
	}
}
