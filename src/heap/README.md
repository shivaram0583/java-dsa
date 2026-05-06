# Heap Folder

## Topic: Min Heap and Max Heap

1. A heap is a complete binary tree often stored in an array.
2. In a min heap, every parent is smaller than or equal to its children.
3. In a max heap, every parent is larger than or equal to its children.
4. The top element is easy to retrieve, but the full structure is not globally sorted.
5. `heapify` restores heap order after updates.
6. Insertion and removal are `O(log n)`.
7. Accessing the top is `O(1)`.
8. Java `PriorityQueue` is a min heap by default.
9. Interview patterns include top-k, merge k sorted lists, scheduling, and greedy selection.

### Real-world analogy

Think of a tournament bracket where the best current candidate is always surfaced at the top.

### Interview patterns

- K-way merge keeps one candidate from each source in a heap.
- Top-k keeps only the best `k` values seen so far.