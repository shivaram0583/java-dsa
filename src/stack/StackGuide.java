package stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

/**
 * Demonstrates stack behavior using both the legacy Stack class and ArrayDeque.
 */
public class StackGuide {

    /**
     * Simple custom array-backed stack for interview understanding.
     */
    public static class ArrayStack {
        private final int[] values;
        private int top = -1;

        public ArrayStack(int capacity) {
            this.values = new int[capacity];
        }

        public void push(int value) {
            if (top + 1 == values.length) {
                throw new IllegalStateException("Stack overflow");
            }
            values[++top] = value;
        }

        public int pop() {
            if (isEmpty()) {
                throw new IllegalStateException("Stack underflow");
            }
            return values[top--];
        }

        public int peek() {
            if (isEmpty()) {
                throw new IllegalStateException("Stack is empty");
            }
            return values[top];
        }

        public boolean isEmpty() {
            return top == -1;
        }
    }

    public static void main(String[] args) {
        // Legacy Stack example.
        Stack<Integer> legacyStack = new Stack<>();
        legacyStack.push(10);
        legacyStack.push(20);
        legacyStack.push(30);
        System.out.println("Legacy Stack peek: " + legacyStack.peek());
        System.out.println("Legacy Stack pop: " + legacyStack.pop());

        // Recommended modern stack behavior with ArrayDeque.
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(100);
        stack.push(200);
        stack.push(300);
        System.out.println("ArrayDeque as stack: " + stack);
        System.out.println("Peek top: " + stack.peek());
        System.out.println("Pop top: " + stack.pop());

        // Custom implementation for interview understanding.
        ArrayStack customStack = new ArrayStack(5);
        customStack.push(7);
        customStack.push(8);
        customStack.push(9);
        System.out.println("Custom stack peek: " + customStack.peek());
        System.out.println("Custom stack pop: " + customStack.pop());
    }
}