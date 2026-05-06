package collections.deque;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Covers Deque interface with ArrayDeque.
 */
public class DequeFrameworkGuide {

    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<>();
        deque.offerFirst("middle");
        deque.offerFirst("front");
        deque.offerLast("back");
        System.out.println("Deque: " + deque);
        System.out.println("Peek first: " + deque.peekFirst());
        System.out.println("Peek last: " + deque.peekLast());
    }
}