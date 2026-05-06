# Doubly Linked List

Use a doubly linked list when movement in both directions matters.
Each node stores `prev` and `next`, which increases memory usage but makes removals from the middle cleaner when the node reference is already known.
This structure is common in LRU cache implementations.