package collections.queue;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

/**
 * Covers Queue interface implementations.
 */
public class QueueFrameworkGuide {

    public static void main(String[] args) {
        Queue<Integer> linkedListQueue = new LinkedList<>();
        linkedListQueue.offer(1);
        linkedListQueue.offer(2);
        System.out.println("LinkedList as queue: " + linkedListQueue);

        Queue<Integer> arrayDequeQueue = new ArrayDeque<>();
        arrayDequeQueue.offer(10);
        arrayDequeQueue.offer(20);
        System.out.println("ArrayDeque as queue: " + arrayDequeQueue);

        PriorityQueue<Integer> priorityQueue = new PriorityQueue<>();
        priorityQueue.offer(30);
        priorityQueue.offer(5);
        priorityQueue.offer(15);
        System.out.println("PriorityQueue peek: " + priorityQueue.peek());
    }
}