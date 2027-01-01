import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Kahn's algorithm for topological sorting of a directed acyclic graph (DAG).
 *
 * Vertices are numbered from 0 to vertexCount - 1. Each edge is {from, to}.
 * A min-priority queue makes the returned valid ordering deterministic.
 */
public final class TopologicalSortKahn {
    private TopologicalSortKahn() {}

    public static int[] sort(int vertexCount, int[][] edges) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException("vertexCount must be non-negative");
        }
        if (edges == null) {
            throw new IllegalArgumentException("edges must not be null");
        }

        List<List<Integer>> graph = new ArrayList<>(vertexCount);
        int[] indegree = new int[vertexCount];
        for (int i = 0; i < vertexCount; i++) {
            graph.add(new ArrayList<>());
        }

        for (int[] edge : edges) {
            if (edge == null || edge.length != 2) {
                throw new IllegalArgumentException("each edge must contain {from, to}");
            }
            int from = edge[0];
            int to = edge[1];
            if (from < 0 || from >= vertexCount || to < 0 || to >= vertexCount) {
                throw new IllegalArgumentException("edge endpoint out of range");
            }
            graph.get(from).add(to);
            indegree[to]++;
        }

        PriorityQueue<Integer> ready = new PriorityQueue<>();
        for (int vertex = 0; vertex < vertexCount; vertex++) {
            if (indegree[vertex] == 0) {
                ready.offer(vertex);
            }
        }

        int[] order = new int[vertexCount];
        int count = 0;
        while (!ready.isEmpty()) {
            int current = ready.poll();
            order[count++] = current;
            for (int next : graph.get(current)) {
                if (--indegree[next] == 0) {
                    ready.offer(next);
                }
            }
        }

        if (count != vertexCount) {
            throw new IllegalArgumentException("graph contains a directed cycle");
        }
        return order;
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    private static void expectIllegalArgument(Runnable action, String message) {
        try {
            action.run();
            throw new AssertionError(message);
        } catch (IllegalArgumentException expected) {
            // Expected invalid input or cycle.
        }
    }

    public static void main(String[] args) {
        int[][] edges = {{0, 2}, {1, 2}, {1, 3}, {2, 4}, {3, 4}};
        int[] order = sort(5, edges);
        check(Arrays.equals(order, new int[]{0, 1, 2, 3, 4}),
                "deterministic ordering for a DAG");

        int[] disconnected = sort(4, new int[][]{{0, 1}});
        check(Arrays.equals(disconnected, new int[]{0, 2, 3, 1}),
                "disconnected vertices are included");

        check(sort(0, new int[0][]).length == 0, "empty graph");
        check(Arrays.equals(sort(3, new int[][]{{0, 1}, {0, 1}}),
                new int[]{0, 2, 1}), "parallel edges");

        expectIllegalArgument(() -> sort(2, new int[][]{{0, 1}, {1, 0}}),
                "cycle must be rejected");
        expectIllegalArgument(() -> sort(1, new int[][]{{0, 0}}),
                "self-loop must be rejected");
        expectIllegalArgument(() -> sort(2, new int[][]{{0, 2}}),
                "out-of-range vertex must be rejected");
        expectIllegalArgument(() -> sort(2, null), "null edges must be rejected");
        expectIllegalArgument(() -> sort(-1, new int[0][]),
                "negative vertex count must be rejected");

        System.out.println("All TopologicalSortKahn checks passed.");
    }
}
