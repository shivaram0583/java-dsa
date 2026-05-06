package graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/**
 * Dedicated topological sort example using Kahn's algorithm.
 */
public class TopologicalSortGuide {

    public static List<Integer> topologicalSort(Map<Integer, List<Integer>> graph, int totalNodes) {
        int[] indegree = new int[totalNodes];
        for (List<Integer> neighbors : graph.values()) {
            for (int neighbor : neighbors) {
                indegree[neighbor]++;
            }
        }

        Queue<Integer> queue = new ArrayDeque<>();
        for (int node = 0; node < totalNodes; node++) {
            if (indegree[node] == 0) {
                queue.offer(node);
            }
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int neighbor : graph.getOrDefault(node, List.of())) {
                indegree[neighbor]--;
                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return order;
    }

    public static void main(String[] args) {
        Map<Integer, List<Integer>> dag = new HashMap<>();
        dag.put(0, List.of(1, 2));
        dag.put(1, List.of(3));
        dag.put(2, List.of(3, 4));
        dag.put(3, List.of(5));
        dag.put(4, List.of(5));

        System.out.println("Topological order: " + topologicalSort(dag, 6));
        System.out.println("Interview note: if the output size is smaller than node count, the graph contains a cycle.");
    }
}