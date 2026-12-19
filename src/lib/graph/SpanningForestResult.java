package lib.graph;

import java.util.*;

/** 全域森の総コスト、採用した入力グラフの論理辺ID、連結成分数を保持します。入力が連結なら isSpanningTree は true です。 */
public final class SpanningForestResult {
	public final long cost;

	public final int[] edgeIds;

	public final int componentCount;

	SpanningForestResult(final long cost, final int[] edgeIds, final int componentCount) {
		this.cost = cost;
		this.edgeIds = edgeIds;
		this.componentCount = componentCount;
	}

	public int edgeCount() {
		return edgeIds.length;
	}

	public boolean isSpanningTree() {
		return componentCount == 1;
	}

	@Override
	public String toString() {
		return "cost: " + cost + '\n' + "edgeIds: " + Arrays.toString(edgeIds) + '\n' + "componentCount: " + componentCount;
	}
}
