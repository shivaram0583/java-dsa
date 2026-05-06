# Stack Folder

## Topic: Stack

1. A stack follows LIFO order: last in, first out.
2. `push` adds to the top.
3. `pop` removes from the top.
4. `peek` reads the top without removal.
5. Stacks model undo, recursion, backtracking, and expression parsing.
6. A stack can be built with an array, list, or deque.
7. In Java, `ArrayDeque` is preferred over the legacy `Stack` class in most cases.
8. Stack operations are constant time at the active end.
9. Search is still linear because stacks are not built for arbitrary lookup.
10. Interviews use stacks for next greater element, parentheses, histograms, and DFS-like simulation.

### Real-world analogy

Think of plates stacked vertically.
You add and remove from the same top side.

### When not to use it

- When FIFO order is needed.
- When arbitrary middle access is important.

## Topic: Monotonic Stack

1. A monotonic stack stores elements in increasing or decreasing order.
2. It is not a different library type; it is a stack usage pattern.
3. While processing new values, invalid older values are removed.
4. This makes next greater, next smaller, and span-style problems efficient.
5. The power comes from preserving only useful candidates.

### Complexity table

| Operation | Time | Space |
|---|---:|---:|
| Push/pop/peek | O(1) | O(1) |
| Monotonic scan over array | O(n) total | O(n) |