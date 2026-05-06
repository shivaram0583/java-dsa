# Interview Data Structure Patterns

## Frequency counting

Use a map when the question asks how many times something appears.
Typical structures: `HashMap`, `int[]` frequency table, or `TreeMap` when sorted output is needed.

## Sliding window with support structure

Use a deque, frequency map, or both when a window moves across an array or string.
The support structure maintains the invariant while the left and right pointers move.

## Two structures together

LRU uses a hash map plus a doubly linked list.
Median finder uses two heaps.
All O(1) data structure uses a map plus linked buckets.
These are composition problems, not isolated new ideas.

## Prefix accumulation

Prefix sums, prefix XOR, and prefix hash maps appear when the question asks about subarray totals or repeated cumulative states.

## Ordered retrieval

Use heaps for repeated best-choice extraction.
Use balanced trees when you need both order and updates.
Use deques when the order of candidates matters and old values must expire.

## Connectivity tracking

Union find is the fast answer when edges are added and you repeatedly ask whether two nodes are connected.

## Design interview checklist

1. State the operations and their expected complexity.
2. Pick the invariant before writing code.
3. Explain why one structure alone is insufficient if you combine multiple structures.
4. Mention stale state handling, duplicate handling, and empty-state behavior.
5. Talk about tradeoffs, not just the happy path.