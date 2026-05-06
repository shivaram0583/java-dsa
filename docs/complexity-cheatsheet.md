# Complexity Cheatsheet

## Core operations

| Structure | Access | Search | Insert | Delete | Notes |
|---|---:|---:|---:|---:|---|
| Array | O(1) | O(n) | O(n) | O(n) | Fast indexing, expensive shifting |
| ArrayList | O(1) amortized | O(n) | O(1) amortized at end | O(n) | Resizes dynamically |
| Singly Linked List | O(n) | O(n) | O(1) at head | O(1) at head, O(n) elsewhere | Pointer-driven |
| Doubly Linked List | O(n) | O(n) | O(1) at ends with references | O(1) with node reference | Extra memory for `prev` |
| Stack | O(n) search only | O(n) | O(1) push | O(1) pop | LIFO |
| Queue | O(n) search only | O(n) | O(1) enqueue | O(1) dequeue | FIFO |
| Deque | O(n) search only | O(n) | O(1) ends | O(1) ends | Two-sided queue |
| HashMap | N/A | O(1) average | O(1) average | O(1) average | Worst-case O(n) |
| TreeMap | N/A | O(log n) | O(log n) | O(log n) | Ordered keys |
| Binary Search Tree | O(log n) average | O(log n) average | O(log n) average | O(log n) average | Can degrade to O(n) |
| AVL Tree | O(log n) | O(log n) | O(log n) | O(log n) | Strict balancing |
| Heap | O(1) top | O(n) | O(log n) | O(log n) | Priority structure |
| Trie | O(k) | O(k) | O(k) | O(k) | `k` is word length |
| Segment Tree | O(log n) query/update | O(log n) | O(n) build | O(log n) update | Range queries |
| Fenwick Tree | O(log n) prefix query/update | O(log n) | O(n) or O(n log n) build | O(log n) update | Compact range sums |
| Graph Adjacency List | O(1) edge add amortized | O(V + E) traversal | O(1) edge add | O(deg) edge remove | Sparse graphs |

## Space reminders

- Arrays use contiguous memory and minimal metadata.
- Linked lists trade pointer memory for flexible insertion.
- Hash tables need spare capacity to keep lookup fast.
- Trees add structural pointers or arrays to maintain hierarchy.
- Graph adjacency matrices cost `O(V^2)` space and are only worthwhile when the graph is dense.

## Interview interpretation

- `O(1)` average for hashing means you should still ask about collisions and resizing.
- `O(log n)` often points to balanced trees, heaps, or binary lifting of index ranges.
- `O(k)` in trie problems is usually better than scanning `n` strings when prefixes matter.
- If a question needs both ordering and lookup, a single structure is often not enough.