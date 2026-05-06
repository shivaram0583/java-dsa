# Strings Folder

This folder explains immutable strings and mutable text builders in Java.
Text questions appear simple, but they often test mutability, copying cost, indexing, hashing, and window-based logic.

## Topic: String

### Theory

1. `String` is immutable in Java.
2. Once created, its content cannot be changed.
3. Operations that appear to modify a string actually create a new object.
4. Immutability makes strings safe for sharing and hashing.
5. This is why strings work well as keys in maps.
6. Repeated concatenation in loops can be expensive.
7. Strings store characters and expose many helper methods.
8. Equality must use `.equals`, not `==`, for content comparison.
9. Many interview questions treat strings as character arrays plus constraints.
10. Sliding window, frequency counting, and prefix logic appear often.
11. Converting to `char[]` may help when repeated updates are needed.
12. Understanding substring and concatenation costs prevents accidental slow solutions.

### Real-world analogy

Treat a `String` like a printed label.
If the text changes, you print a new label instead of rewriting the old one in place.

### When to use it

- When text should stay stable after creation.
- When using text as keys in maps or set members.
- When convenient built-in methods matter.

### When not to use it

- When appending inside a long loop.
- When many small edits are required.

### Important methods

- `length`, `charAt`, `substring`, `indexOf`
- `contains`, `startsWith`, `endsWith`
- `split`, `trim`, `toLowerCase`, `toUpperCase`
- `toCharArray`

## Topic: StringBuilder

### Theory

1. `StringBuilder` is mutable.
2. It is designed for efficient single-threaded text modification.
3. Appending usually avoids creating new objects each time.
4. It stores characters in a resizable buffer.
5. Its methods return the builder so chaining is natural.
6. Use it for loops, generated text, and reversible edits.
7. It is the default choice over `StringBuffer` when thread safety is not required.
8. Interview answers often improve immediately when repeated concatenation becomes builder append operations.
9. It supports `append`, `insert`, `delete`, `replace`, and `reverse`.
10. Capacity growth is implementation-driven, which is why append is amortized efficient.

### Real-world analogy

It is like writing on a whiteboard where you can erase and append without printing a new board each time.

## Topic: StringBuffer

### Theory

1. `StringBuffer` is also mutable.
2. It is synchronized, so its operations are thread-safe.
3. That safety adds overhead compared with `StringBuilder`.
4. Modern interview and application code usually prefers `StringBuilder` unless shared mutation across threads is truly needed.
5. The API is almost identical to `StringBuilder`.
6. Its main value is historical compatibility and thread-aware mutation.

### Common mistakes

- Using `==` for string comparison.
- Building text with `+` inside a large loop.
- Forgetting that substring boundaries are end-exclusive.
- Choosing `StringBuffer` without an actual thread-safety requirement.

### Complexity table

| Topic | Access | Append/Update | Notes |
|---|---:|---:|---|
| `String` | O(1) char access | O(n) for rebuild-style updates | Immutable |
| `StringBuilder` | O(1) char access | O(1) amortized append | Mutable, not synchronized |
| `StringBuffer` | O(1) char access | O(1) amortized append | Mutable, synchronized |

### Interview notes

Medium string questions often become array, map, or deque questions after the text layer is stripped away.
Hard questions usually require a clean invariant more than advanced library knowledge.