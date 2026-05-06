package queue;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Demonstrates normal queue operations, a custom circular queue, and priority queue usage.
 */
public class QueueGuide {

    /**
     * Fixed-capacity circular queue implementation.
     */
    public static class CircularQueue {
        private final int[] values;
        private int front;
        private int rear;
        private int size;

        public CircularQueue(int capacity) {
            values = new int[capacity];
        }

        public boolean offer(int value) {
            if (size == values.length) {
                return false;
            }

            values[rear] = value;
            rear = (rear + 1) % values.length;
            size++;
            return true;
        }

        public int poll() {
            if (size == 0) {
                throw new IllegalStateException("Queue is empty");
            }

            int removed = values[front];
            front = (front + 1) % values.length;
            size--;
            return removed;
        }

        public int peek() {
            if (size == 0) {
                throw new IllegalStateException("Queue is empty");
            }
            return values[front];
        }

        public int[] snapshot() {
            int[] result = new int[size];
            for (int count = 0; count < size; count++) {
                result[count] = values[(front + count) % values.length];
            }
            return result;
        }
    }

    public static void main(String[] args) {
        // Regular FIFO queue with ArrayDeque.
        Queue<String> queue = new ArrayDeque<>();
        queue.offer("A");
        queue.offer("B");
        queue.offer("C");
        System.out.println("Queue content: " + queue);
        System.out.println("Peek front: " + queue.peek());
        System.out.println("Poll front: " + queue.poll());
        System.out.println("After poll: " + queue);

        // Circular queue with fixed capacity.
        CircularQueue circularQueue = new CircularQueue(4);
        circularQueue.offer(10);
        circularQueue.offer(20);
        circularQueue.offer(30);
        System.out.println("Circular queue: " + Arrays.toString(circularQueue.snapshot()));
        circularQueue.poll();
        circularQueue.offer(40);
        System.out.println("After wrap-around: " + Arrays.toString(circularQueue.snapshot()));

        // Min-heap behavior through PriorityQueue.
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(50);
        minHeap.offer(10);
        minHeap.offer(30);
        System.out.println("PriorityQueue peek: " + minHeap.peek());
        System.out.println("PriorityQueue poll order: " + minHeap.poll() + ", " + minHeap.poll() + ", " + minHeap.poll());
    }
}