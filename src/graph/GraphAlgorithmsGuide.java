package graph;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import unionfind.UnionFindGuide;

/**
 * Dedicated guide for shortest-path and MST support structures.
 */
public class GraphAlgorithmsGuide {

    static class WeightedEdge {
        int to;
        int weight;

        WeightedEdge(int to, int weight) {
            this.to = to;
            this.weight = weight;
        }
    }

    static class MstEdge {
        int from;
        int to;
        int weight;

        MstEdge(int from, int to, int weight) {
            this.from = from;
            this.to = to;
            this.weight = weight;
        }
    }

    public static int[] dijkstra(Map<Integer, List<WeightedEdge>> graph, int totalNodes, int start) {
        int[] distance = new int[totalNodes];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[start] = 0;

        PriorityQueue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(state -> state[1]));
        minHeap.offer(new int[] {start, 0});

        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            int node = current[0];
            int currentDistance = current[1];

            if (currentDistance > distance[node]) {
                continue;
            }

            for (WeightedEdge edge : graph.getOrDefault(node, List.of())) {
                int nextDistance = currentDistance + edge.weight;
                if (nextDistance < distance[edge.to]) {
                    distance[edge.to] = nextDistance;
                    minHeap.offer(new int[] {edge.to, nextDistance});
                }
            }
        }

        return distance;
    }

    public static int kruskalMstWeight(List<MstEdge> edges, int totalNodes) {
        List<MstEdge> sortedEdges = new ArrayList<>(edges);
        sortedEdges.sort(Comparator.comparingInt(edge -> edge.weight));

        UnionFindGuide.UnionFind unionFind = new UnionFindGuide.UnionFind(totalNodes);
        int mstWeight = 0;
        int usedEdges = 0;

        for (MstEdge edge : sortedEdges) {
            if (unionFind.union(edge.from, edge.to)) {
                mstWeight += edge.weight;
                usedEdges++;
                if (usedEdges == totalNodes - 1) {
                    break;
                }
            }
        }

        return mstWeight;
    }

    public static void main(String[] args) {
        Map<Integer, List<WeightedEdge>> weightedGraph = new HashMap<>();
        weightedGraph.put(0, List.of(new WeightedEdge(1, 4), new WeightedEdge(2, 1)));
        weightedGraph.put(2, List.of(new WeightedEdge(1, 2), new WeightedEdge(3, 5)));
        weightedGraph.put(1, List.of(new WeightedEdge(3, 1)));
        weightedGraph.put(3, Collections.emptyList());
        System.out.println("Dijkstra distances from 0: " + Arrays.toString(dijkstra(weightedGraph, 4, 0)));

        List<MstEdge> edges = List.of(
            new MstEdge(0, 1, 4),
            new MstEdge(0, 2, 3),
            new MstEdge(1, 2, 1),
            new MstEdge(1, 3, 2),
            new MstEdge(2, 3, 4)
        );
        System.out.println("Kruskal MST total weight: " + kruskalMstWeight(edges, 4));
        System.out.println("Interview note: shortest path chooses cheapest route from a source, while MST connects all nodes with minimum total edge cost.");
    }
}