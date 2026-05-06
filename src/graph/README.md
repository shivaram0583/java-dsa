# Graph Folder

## Topic summary

1. A graph models relationships between nodes and edges.
2. It may be directed or undirected.
3. Edges may be weighted or unweighted.
4. Sparse graphs usually prefer adjacency lists.
5. Dense graphs sometimes justify adjacency matrices.
6. BFS is level-based traversal.
7. DFS explores depth-first.
8. Topological sort applies to directed acyclic graphs.
9. Shortest path and MST questions often depend on the chosen support structure.
10. Union find complements graph processing when connectivity checks repeat.

### Real-world analogy

Cities connected by roads, flights, or one-way dependencies.

## Shortest path structures

For unweighted graphs, BFS is the first structure-aware shortest path tool because every edge has equal cost.
For weighted graphs with non-negative weights, the usual support structure is a min heap or priority queue that always expands the cheapest known frontier first.
The important interview skill is not memorizing names alone, but identifying whether edge weights change the frontier rule.

## Minimum spanning tree structures

For MST-style questions, two common structural choices appear.
Kruskal-style processing uses an edge list, sorting, and union find to avoid cycles.
Prim-style processing uses an adjacency list plus a min heap to repeatedly grow the tree with the cheapest connecting edge.
The structure choice depends on whether the input is easier to reason about as edges or neighbor lists.

### Common mistakes

- Forgetting whether the graph is directed.
- Marking visited nodes too late.
- Choosing matrix storage for a sparse graph.