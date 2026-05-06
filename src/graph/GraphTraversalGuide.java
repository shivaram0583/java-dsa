package graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * Demonstrates adjacency list, adjacency matrix, BFS, DFS, topological sort idea, and weighted edges.
 */
public class GraphTraversalGuide {

    static class Edge {
        int to;
        int weight;

        Edge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    public static List<Integer> bfs(Map<Integer, List<Integer>> graph, int start) {
        List<Integer> order = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> visited = new HashSet<>();

        queue.offer(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int neighbor : graph.getOrDefault(node, List.of())) {
                if (visited.add(neighbor)) {
                    queue.offer(neighbor);
                }
            }
        }

        return order;
    }

    public static void dfs(Map<Integer, List<Integer>> graph, int node, Set<Integer> visited, List<Integer> order) {
        if (!visited.add(node)) {
            return;
        }
        order.add(node);
        for (int neighbor : graph.getOrDefault(node, List.of())) {
            dfs(graph, neighbor, visited, order);
        }
    }

    public static void main(String[] args) {
        Map<Integer, List<Integer>> undirectedGraph = new HashMap<>();
        undirectedGraph.put(1, Arrays.asList(2, 3));
        undirectedGraph.put(2, Arrays.asList(1, 4));
        undirectedGraph.put(3, Arrays.asList(1, 4));
        undirectedGraph.put(4, Arrays.asList(2, 3, 5));
        undirectedGraph.put(5, List.of(4));

        System.out.println("Adjacency list BFS from 1: " + bfs(undirectedGraph, 1));

        List<Integer> dfsOrder = new ArrayList<>();
        dfs(undirectedGraph, 1, new HashSet<>(), dfsOrder);
        System.out.println("Adjacency list DFS from 1: " + dfsOrder);

        int[][] adjacencyMatrix = {
            {0, 1, 1, 0},
            {1, 0, 0, 1},
            {1, 0, 0, 1},
            {0, 1, 1, 0}
        };
        System.out.println("Adjacency matrix row for node 0: " + Arrays.toString(adjacencyMatrix[0]));

        Map<Integer, List<Edge>> weightedDirectedGraph = new HashMap<>();
        weightedDirectedGraph.put(0, List.of(new Edge(1, 4), new Edge(2, 1)));
        weightedDirectedGraph.put(1, List.of(new Edge(3, 1)));
        weightedDirectedGraph.put(2, List.of(new Edge(1, 2), new Edge(3, 5)));
        System.out.println("Weighted graph example from node 0: ");
        for (Edge edge : weightedDirectedGraph.get(0)) {
            System.out.println("0 -> " + edge.to + " weight " + edge.weight);
        }

        System.out.println("Topological sort structure: use indegree array plus queue for DAGs.");
        System.out.println("Shortest path structures: queue for BFS on unweighted graphs, priority queue for weighted best-first exploration.");
        System.out.println("MST structures: edge list plus union find or adjacency list plus min heap.");
    }
}