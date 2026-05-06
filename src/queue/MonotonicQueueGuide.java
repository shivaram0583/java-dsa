package queue;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Demonstrates a decreasing monotonic queue for sliding window maximum.
 */
public class MonotonicQueueGuide {

    public static int[] maxInWindow(int[] values, int windowSize) {
        if (windowSize <= 0 || windowSize > values.length) {
            throw new IllegalArgumentException("Invalid window size");
        }

        int[] result = new int[values.length - windowSize + 1];
        Deque<Integer> deque = new ArrayDeque<>();

        for (int index = 0; index < values.length; index++) {
            while (!deque.isEmpty() && deque.peekFirst() <= index - windowSize) {
                deque.pollFirst();
            }

            while (!deque.isEmpty() && values[deque.peekLast()] <= values[index]) {
                deque.pollLast();
            }

            deque.offerLast(index);

            if (index >= windowSize - 1) {
                result[index - windowSize + 1] = values[deque.peekFirst()];
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] values = {1, 3, -1, -3, 5, 3, 6, 7};
        System.out.println("Input:  " + Arrays.toString(values));
        System.out.println("Window max size 3: " + Arrays.toString(maxInWindow(values, 3)));
    }
}