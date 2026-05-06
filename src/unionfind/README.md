# Union Find / Disjoint Set Union

Union find tracks which elements belong to the same connected component.
It supports two central operations: `find` and `union`.
With path compression and union by rank or size, the amortized cost becomes nearly constant.
It is common in connectivity, cycle detection, and minimum spanning tree workflows.