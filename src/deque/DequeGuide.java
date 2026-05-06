package deque;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Demonstrates two-sided deque operations and printing.
 */
public class DequeGuide {

    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>();

        // Add values from both ends.
        deque.offerFirst(20);
        deque.offerFirst(10);
        deque.offerLast(30);
        deque.offerLast(40);
        System.out.println("Deque after inserts: " + deque);

        // Peek both ends without removing them.
        System.out.println("Front: " + deque.peekFirst());
        System.out.println("Back: " + deque.peekLast());

        // Remove one element from each side.
        System.out.println("Poll first: " + deque.pollFirst());
        System.out.println("Poll last: " + deque.pollLast());
        System.out.println("Deque after removals: " + deque);

        // Iterate naturally from front to back.
        System.out.print("Iteration: ");
        for (int value : deque) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}