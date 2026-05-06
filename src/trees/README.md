# Trees Folder

This folder covers hierarchical data structures from binary trees to range-query trees.

## Core theory

1. Trees model parent-child relationships.
2. A tree with `n` nodes has `n - 1` edges when connected and acyclic.
3. Rooted trees give direction to the structure.
4. Traversal order matters because each order answers different questions.
5. Balanced trees protect logarithmic behavior.
6. Range trees trade memory for query speed.
7. Prefix trees trade alphabet branching for prefix lookup speed.
8. Heaps are trees optimized for top-element retrieval, not sorted traversal.
9. Interview tree questions often reduce to recursion, invariants, and subtree summaries.
10. A tree structure is only as correct as its insert, delete, and rebalance rules.

## Heap tree note

Heap is often taught in the heap category, but it is also a tree topic because the mental model is a complete binary tree.
The parent-child relationship matters even when the implementation uses an array.
If an interview asks about a heap tree, explain both views: tree order property and array index mapping.