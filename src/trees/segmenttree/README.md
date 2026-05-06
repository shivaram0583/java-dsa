# Segment Tree

Segment tree stores range summaries such as sums, minimums, or maximums.
It is useful when many range queries and point updates happen on the same array.
Build time is usually `O(n)`, while range query and point update are `O(log n)`.

Real-world analogy: a manager hierarchy where each manager stores the total result of a segment of employees.