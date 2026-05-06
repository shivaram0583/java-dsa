# Learning Path

## Phase 1: Java foundations for data structures

Start with arrays, matrices, strings, `StringBuilder`, `StringBuffer`, and bit manipulation basics.
These topics teach indexing, mutability, memory layout, and the cost of operations.
You should learn how fixed-size containers differ from dynamic structures before moving forward.
At this stage, focus on initialization, traversal, update operations, and printing.
Also pay attention to how Java stores primitives and object references.
If indexing and loops still feel shaky, delay linked lists and trees until these are comfortable.

## Phase 2: Linear structures

Study linked lists, stack, queue, circular queue, deque, and priority queue next.
These structures train you to think about insertion order, access order, and restricted interfaces.
Monotonic stack and monotonic queue should come only after normal stack and queue behavior is clear.
Ask two questions for each topic: where is the newest element, and how do we remove stale elements?

## Phase 3: Hashing and ordered maps

Move to `HashMap`, `HashSet`, `LinkedHashMap`, `LinkedHashSet`, `TreeMap`, `TreeSet`, and `Hashtable`.
Then learn frequency maps, prefix sum maps, collision handling, and a custom hash map implementation.
This is the stage where average-case versus worst-case thinking becomes important.
Understand hashing as a lookup strategy, not as magic constant-time behavior.

## Phase 4: Hierarchical structures

Binary trees, BST, AVL, heap, trie, segment tree, Fenwick tree, and N-ary tree build recursive thinking.
Red-black tree and B-tree can stay theory-first because Java already exposes some of that power through library classes.
The goal is to understand why balancing exists and what query/update tradeoffs each tree makes.

## Phase 5: Connectivity structures

Graphs and union find come next.
Start with adjacency list and adjacency matrix representation.
Then add BFS, DFS, topological sort, shortest path structures, and minimum spanning tree structures.
Do not memorize named algorithms too early.
First understand what kind of question each structure answers.

## Phase 6: Interview design structures

Finish with LRU, LFU, min stack, max stack, queue using stack, stack using queue, median finder, randomized set, snapshot array, and similar design problems.
These topics combine two or more simpler structures.
They are interview favorites because they test composition, invariants, and operation guarantees.

## Phase 7: Collections revision

Revisit the Java Collections Framework after implementing custom versions.
At this point, methods such as `offer`, `poll`, `peek`, `computeIfAbsent`, `subMap`, and `descendingSet` become much easier to remember because the underlying behavior is already familiar.

## Rule of thumb

```text
If you cannot explain the invariant, you do not fully know the data structure yet.
```