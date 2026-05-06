# Linked List Folder

This folder covers the general linked list idea plus singly, doubly, and circular variants.

## Topic: Linked List

1. A linked list stores elements in nodes connected by references.
2. Elements are not required to sit in contiguous memory.
3. This removes the shifting cost seen in arrays during some insertions and deletions.
4. Access by index becomes slower because traversal must follow links.
5. The main tradeoff is pointer flexibility versus random-access speed.
6. Lists are useful when structure changes frequently.
7. They are less cache-friendly than arrays.
8. Many interview design structures use linked lists internally.
9. A node usually stores data plus one or two references.
10. The invariant of the links matters more than the node data itself.
11. Edge cases include empty list, one-node list, head updates, and tail updates.
12. If you cannot draw the pointers after an operation, the implementation is not yet solid.

### Real-world analogy

Think of train carriages where each carriage knows which carriage comes next, and sometimes which one comes before it.

### When to use it

- Frequent insertions or deletions near known nodes.
- Structure composition such as LRU cache internals.
- Queue or deque internals when pointer movement is natural.

### When not to use it

- Frequent indexed access.
- Situations where memory locality matters strongly.

### Complexity table

| Structure | Access | Search | Insert near known node | Delete near known node |
|---|---:|---:|---:|---:|
| Singly | O(n) | O(n) | O(1) | O(1) |
| Doubly | O(n) | O(n) | O(1) | O(1) |
| Circular | O(n) | O(n) | O(1) at tracked tail/head | O(1) at tracked tail/head |

### Interview notes

Medium linked list questions usually test pointer updates and boundary handling.
Harder questions add multiple pointers, cycle logic, or integration with a map.