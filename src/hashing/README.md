# Hashing Folder

This folder covers both map/set usage in Java and the ideas behind custom hashing.

## Topic: HashMap and HashSet

1. Hash-based structures map keys to array buckets using a hash code.
2. The goal is near-constant average lookup, insert, and delete.
3. `HashSet` is usually backed by a `HashMap` internally.
4. Order is not guaranteed in normal hash structures.
5. Performance depends on good hashing and controlled load factor.
6. Resizing spreads entries into a larger bucket array.
7. Collisions happen when different keys land in the same bucket.
8. Collision handling uses chaining or other strategies.
9. In Java, `HashMap` may convert long collision chains into tree structures after certain thresholds.
10. Average-case performance is excellent, but worst-case still matters in interviews.

## Topic: LinkedHashMap and LinkedHashSet

These preserve insertion order using an extra linked structure.
They are useful when predictable iteration order matters.

## Topic: TreeMap and TreeSet

These store keys in sorted order, usually with balanced tree logic.
Operations are `O(log n)` instead of average `O(1)`.
Use them when order matters more than raw average lookup speed.

## Topic: Hashtable

`Hashtable` is synchronized and legacy.
Know it for interview awareness, but prefer `HashMap` in modern single-threaded or externally synchronized code.

## Topic: Frequency Map and Prefix Sum Map

Maps often become problem-solving helpers rather than end goals.
Frequency maps count occurrences.
Prefix maps remember cumulative states for subarray or substring reasoning.

### Common mistakes

- Forgetting `.equals` and `hashCode` for custom keys.
- Assuming `HashMap` iteration order is stable.
- Using `TreeMap` when hashing is enough, or vice versa.

### Complexity table

| Structure | Search | Insert | Delete | Order |
|---|---:|---:|---:|---|
| HashMap / HashSet | O(1) average | O(1) average | O(1) average | No |
| LinkedHashMap / LinkedHashSet | O(1) average | O(1) average | O(1) average | Insertion order |
| TreeMap / TreeSet | O(log n) | O(log n) | O(log n) | Sorted |
| Hashtable | O(1) average | O(1) average | O(1) average | No |