# Arrays Folder

This folder covers one-dimensional arrays and two-dimensional matrices.
Arrays are the most important starting point because almost every other data structure question eventually reduces to indexing, traversal, and memory layout.

## Topic: Arrays

### Theory

1. Arrays store elements of the same type in contiguous memory.
2. The size is fixed once the array is created.
3. Direct indexing works in constant time because the address can be computed from the base position and the index.
4. Insertion in the middle is expensive because elements must shift.
5. Deletion from the middle has the same shifting cost.
6. Arrays are cache-friendly and fast for traversal.
7. Java arrays know their length through the `length` field.
8. Primitive arrays store values directly, while object arrays store references.
9. Arrays are the base for heaps, hash buckets, dynamic arrays, and many interview techniques.
10. They are best when random access matters more than structural updates.
11. Sorting and binary search are naturally array-centered topics.
12. Interviews use arrays for prefix sums, sliding windows, two pointers, and in-place transformations.

### Real-world analogy

Think of numbered lockers in a straight hallway.
Accessing locker 7 is immediate because its position is known in advance.
Adding a new locker in the middle forces many lockers to shift.

### When to use it

- When you need fast index-based access.
- When the number of items is known or close to known.
- When you need compact memory layout.

### When not to use it

- When inserts and deletes happen frequently in the middle.
- When the size changes unpredictably and a dynamic structure is better.

### Java initialization

```java
int[] values = {3, 1, 4, 1, 5};
int[] empty = new int[5];
String[] names = new String[3];
```

### Important methods

- `Arrays.toString(array)`
- `Arrays.sort(array)`
- `Arrays.binarySearch(array, key)`
- `Arrays.copyOf(array, newLength)`
- `System.arraycopy(...)`

### Complexity table

| Operation | Time | Space |
|---|---:|---:|
| Access by index | O(1) | O(1) |
| Search unsorted | O(n) | O(1) |
| Insert/delete in middle | O(n) | O(1) extra |
| Traverse | O(n) | O(1) |

### Interview notes

Medium questions combine arrays with prefix state or two-pointer logic.
Harder questions ask for in-place updates, partitioning, cyclic indexing, or monotonic support structures.

## Topic: 2D Arrays / Matrix

### Theory

1. A matrix is an array of arrays in Java.
2. Rows can be rectangular or jagged because each inner array is independent.
3. Access uses `matrix[row][col]`.
4. Traversal order matters for printing, path problems, and matrix transformations.
5. Many graph problems start as matrix traversal problems.
6. Space is `O(rows * cols)` for rectangular storage.
7. Matrix operations often involve boundary checks.
8. Rotation and transpose depend on row-column relationships.
9. Dynamic programming tables are usually matrices.
10. Interview problems use matrices for BFS, DFS, prefix sums, and simulation.
11. A matrix can represent images, grids, seating charts, or board games.
12. Readability improves when direction arrays are used for neighbor movement.

### Real-world analogy

Think of spreadsheet cells with row and column coordinates.
You locate a cell by moving to one row and one column, just like matrix indexing.

### When to use it

- Grid traversal problems.
- Tabular data.
- Dynamic programming tables.

### When not to use it

- When the data is very sparse and an adjacency list or map is cheaper.
- When relationships are not naturally row-column based.

### Complexity table

| Operation | Time | Space |
|---|---:|---:|
| Access one cell | O(1) | O(1) |
| Traverse all cells | O(r * c) | O(1) extra |
| Build prefix matrix | O(r * c) | O(r * c) |

### Common mistakes

- Mixing up row count and column count.
- Forgetting that Java supports jagged arrays.
- Missing boundary checks during traversal.