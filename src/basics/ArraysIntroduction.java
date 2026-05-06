package basics;

import java.util.Arrays;

/**
 * Beginner-friendly entry point for learning one-dimensional arrays in Java.
 */
public class ArraysIntroduction {

    /**
     * Returns the sum of an integer array.
     *
     * @param values the values to add
     * @return the total sum
     */
    public static int sum(int[] values) {
        // Keep a running total while walking through each value.
        int total = 0;

        // Visit every element once.
        for (int value : values) {
            total += value;
        }

        return total;
    }

    /**
     * Demonstrates creation, update, traversal, and printing of arrays.
     *
     * @param args command-line arguments are not used here
     */
    public static void main(String[] args) {
        // Create a fixed-size integer array with initial values.
        int[] scores = {90, 75, 88, 96};

        // Update an element by index.
        scores[1] = 80;

        // Print the entire array in a readable form.
        System.out.println("Scores: " + Arrays.toString(scores));

        // Access a single element directly by index.
        System.out.println("First score: " + scores[0]);

        // Search manually using a loop.
        boolean foundNinetySix = false;
        for (int score : scores) {
            if (score == 96) {
                foundNinetySix = true;
                break;
            }
        }

        // Print the result of the search and the sum helper.
        System.out.println("Contains 96: " + foundNinetySix);
        System.out.println("Total score: " + sum(scores));
    }
}