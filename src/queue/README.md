# Queue Folder

## Topic: Queue

1. A queue follows FIFO order: first in, first out.
2. `offer` adds at the rear.
3. `poll` removes from the front.
4. `peek` views the front without removal.
5. Queues model waiting lines, scheduling, BFS, and producer-consumer flows.
6. They are ideal when order of arrival matters.
7. `ArrayDeque` is a common Java choice for normal queue behavior.
8. `LinkedList` also implements `Queue`, but `ArrayDeque` is usually faster and cleaner.

## Topic: Circular Queue

1. A circular queue reuses freed positions in a fixed-size array.
2. Front and rear pointers wrap around with modulo arithmetic.
3. This avoids shifting during dequeue.
4. It is useful for bounded buffers and scheduling systems.

## Topic: Priority Queue

1. A priority queue removes the highest-priority or lowest-priority item first.
2. Java `PriorityQueue` is heap-based.
3. It is not FIFO unless priorities happen to align with insertion order.
4. It is useful for top-k, scheduling, and best-first processing.

## Topic: Monotonic Queue

1. A monotonic queue maintains candidates in monotonic order, usually through a deque.
2. It shines in sliding window maximum and minimum problems.
3. Like monotonic stack, it is a usage pattern, not a special standard class.

### Complexity table

| Structure | Insert | Remove | Peek | Notes |
|---|---:|---:|---:|---|
| Queue | O(1) | O(1) | O(1) | FIFO |
| Circular Queue | O(1) | O(1) | O(1) | Fixed capacity |
| PriorityQueue | O(log n) | O(log n) | O(1) | Heap-backed |
| Monotonic Queue | O(1) amortized | O(1) amortized | O(1) | Window candidates |