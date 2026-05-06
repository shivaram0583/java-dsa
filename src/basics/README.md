# Basics Folder

This folder is the warm-up zone for Java data structure learning.
Before pointer-based or tree-based structures make sense, you need a clear model of memory, indexing, mutability, and binary representation.
The beginner mistake is to jump into advanced interview structures without understanding how Java stores values and references.
Use this folder together with `arrays/` and `strings/` as the complete basics module.

## Topic: Bit Manipulation Basics

### Theory

1. Bit manipulation works at the binary level of integers.
2. Every integer in Java is stored in binary using two's complement representation.
3. A bit can be `0` or `1`, and each position has a power-of-two weight.
4. Left shift multiplies by powers of two when overflow is ignored.
5. Right shift divides by powers of two while preserving sign for `>>`.
6. Unsigned right shift `>>>` moves in zeros from the left.
7. AND is used to test or mask bits.
8. OR is used to set bits.
9. XOR is used to toggle bits or detect differences.
10. NOT flips all bits and is rarely used alone in beginner code.
11. Bit manipulation is valuable when memory efficiency or fast state checks matter.
12. Interviews use it for subsets, flags, parity, and optimized math checks.

### Real-world analogy

Think of a row of light switches where each switch controls one feature.
Turning a switch on or off is like setting or clearing a bit in an integer mask.

### When to use it

- When representing multiple yes/no flags in one integer.
- When checking odd/even, powers of two, or compact state transitions.
- When solving subset or mask-based interview patterns.

### When not to use it

- When readability is more important than bit-level compactness.
- When a simple boolean array or set is easier to maintain.
- When the team is likely to misread low-level expressions.

### Java initialization and common operations

```java
int mask = 0;
mask = mask | (1 << 2);
boolean isSet = (mask & (1 << 2)) != 0;
mask = mask & ~(1 << 2);
mask = mask ^ (1 << 1);
```

### Important methods and helpers

- `Integer.bitCount(x)` counts set bits.
- `Integer.toBinaryString(x)` prints binary text.
- `x & 1` checks odd/even.
- `x << k`, `x >> k`, and `x >>> k` shift bits.

### Common mistakes

- Forgetting parentheses around `1 << position`.
- Confusing `>>` with `>>>`.
- Using bit hacks when a normal loop is clearer.
- Ignoring negative number behavior.

### Complexity table

| Operation | Time | Space |
|---|---:|---:|
| Set/clear/check one bit | O(1) | O(1) |
| Count set bits with helper | O(1) for fixed-width `int` | O(1) |
| Iterate all subset masks | O(2^n) | O(1) extra |

### Interview notes

Medium interview questions often combine bits with arrays or strings.
Harder versions use masks for dynamic programming, graph states, or subset compression.
First explain the bit meaning before writing expressions.