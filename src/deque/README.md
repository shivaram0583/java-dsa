# Deque Folder

Deque means double-ended queue.
It supports insertion and removal from both ends.
This makes it the natural foundation for stacks, queues, sliding windows, and some scheduling patterns.
`ArrayDeque` is the standard built-in choice in Java for most deque tasks.

### Real-world analogy

Think of a line where people may enter or leave from both the front and the back.

### When to use it

- When both ends must stay active.
- When you want one structure that can behave like a stack or queue.
- When maintaining window candidates.

### When not to use it

- When strict key ordering or hashing behavior is required.