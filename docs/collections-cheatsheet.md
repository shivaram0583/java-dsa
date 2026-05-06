# Java Collections Cheatsheet

## Interfaces to remember

| Interface | Typical implementations | What it represents |
|---|---|---|
| `Collection` | `ArrayList`, `HashSet`, `ArrayDeque` | Root interface for groups of elements |
| `List` | `ArrayList`, `LinkedList`, `Vector`, `Stack` | Ordered collection with index access |
| `Set` | `HashSet`, `LinkedHashSet`, `TreeSet` | Unique elements |
| `Queue` | `LinkedList`, `ArrayDeque`, `PriorityQueue` | FIFO or priority-based retrieval |
| `Deque` | `ArrayDeque`, `LinkedList` | Double-ended queue |
| `Map` | `HashMap`, `LinkedHashMap`, `TreeMap`, `Hashtable` | Key-value associations |

## Useful methods by family

- List: `add`, `get`, `set`, `remove`, `contains`, `indexOf`, `subList`
- Set: `add`, `contains`, `remove`, `retainAll`, `iterator`
- Queue: `offer`, `poll`, `peek`, `remove`, `element`
- Deque: `offerFirst`, `offerLast`, `pollFirst`, `pollLast`, `peekFirst`, `peekLast`
- Map: `put`, `get`, `getOrDefault`, `containsKey`, `computeIfAbsent`, `merge`, `remove`, `entrySet`

## Rule of thumb

- Use `ArrayList` for indexed reads and append-heavy code.
- Use `LinkedList` mainly when you specifically need deque behavior or node-based insertions.
- Use `HashSet` for uniqueness checks.
- Use `TreeSet` or `TreeMap` when order matters.
- Use `ArrayDeque` instead of legacy `Stack` for most stack and queue tasks.
- Use `PriorityQueue` when only the best element needs to be removed quickly.

## Comparable vs Comparator

- `Comparable` defines the natural order inside the class.
- `Comparator` defines external or alternate ordering.
- Interviews often expect both to be understood because heaps, sorting, and tree-based collections depend on ordering rules.