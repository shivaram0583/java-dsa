# Java DSA Complete

This repository is a structured Java 17 learning path for data structures and the Java Collections Framework.
It starts with beginner-friendly syntax and memory models, then moves toward custom implementations, internal working, and interview design patterns.
The goal is understanding first, not competitive programming speed.

## What this repository contains

- Theory notes for each major topic.
- Runnable Java examples with a `main` method.
- Custom implementations for core interview structures.
- JUnit tests for important custom data structures.
- Cheatsheets for complexity and Java collections.
- Interview usage patterns explained before full problem solving.

## Repository layout

```text
.
├── README.md
├── docs/
├── src/
└── tests/
```

The `src/` directory is configured as the Maven source root so the learning folders stay close to the requested structure.
The `tests/` directory is configured as the Maven test source root.

## How to compile

```bash
mvn clean compile
```

## How to run a single example

```bash
mvn -q exec:java -Dexec.mainClass=basics.ArraysIntroduction
```

You can replace the class name with any other example class in the repository, such as:

```bash
mvn -q exec:java -Dexec.mainClass=linkedlist.singly.SinglyLinkedListDemo
mvn -q exec:java -Dexec.mainClass=hashing.HashMapGuide
mvn -q exec:java -Dexec.mainClass=graph.GraphTraversalGuide
```

## How to run tests

```bash
mvn test
```

## Learning order

1. Start with `docs/learning-path.md`.
2. Finish the `basics`, `arrays`, and `strings` folders first.
3. Move into linear data structures and hashing.
4. Learn trees, heaps, graphs, and disjoint set.
5. End with cache design, interview-only structures, and collections mastery.

## Teaching style used in this repository

- Start with real-world intuition.
- Show Java initialization and built-in APIs.
- Explain the internal idea in plain language.
- Build a custom version where it matters.
- End with interview notes, pitfalls, and complexity summaries.

## Suggested weekly plan

- Week 1: Arrays, strings, bit basics, Java iteration patterns.
- Week 2: Linked lists, stack, queue, deque.
- Week 3: Hashing, maps, sets, collision handling.
- Week 4: Trees, heaps, tries.
- Week 5: Graphs, union find, shortest path and MST structures.
- Week 6: LRU, LFU, randomized design questions, collections framework revision.

## ASCII mental model

```text
Syntax -> Operations -> Internal Working -> Custom Implementation -> Interview Pattern
```

If you follow that order, medium and hard questions become design extensions rather than memorized tricks.