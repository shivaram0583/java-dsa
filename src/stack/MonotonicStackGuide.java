package stack;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Shows how a monotonic stack helps answer next greater element questions efficiently.
 */
public class MonotonicStackGuide {

    public static int[] nextGreaterElements(int[] values) {
        int[] result = new int[values.length];
        Arrays.fill(result, -1);
        Deque<Integer> stack = new ArrayDeque<>();

        // Maintain indices whose next greater element has not been found yet.
        for (int index = 0; index < values.length; index++) {
            while (!stack.isEmpty() && values[index] > values[stack.peek()]) {
                int previousIndex = stack.pop();
                result[previousIndex] = values[index];
            }
            stack.push(index);
        }

        return result;
    }

    public static void main(String[] args) {
        int[] values = {2, 1, 2, 4, 3};
        System.out.println("Input:  " + Arrays.toString(values));
        System.out.println("NGE:    " + Arrays.toString(nextGreaterElements(values)));
    }
}