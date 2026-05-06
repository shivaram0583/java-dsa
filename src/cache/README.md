# Cache Folder

This folder focuses on interview cache design structures.

## LRU Cache

Use a hash map plus doubly linked list.
The map gives `O(1)` lookup and the list keeps recency order.

## LFU Cache

Use a hash map plus frequency buckets.
This is harder because both frequency and recency must be maintained.

Cache design interviews mainly test invariants, not syntax.