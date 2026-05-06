package arrays;

import java.util.Arrays;

/**
 * Covers initialization, update, search, iteration, printing, and simple resizing patterns for arrays.
 */
public class ArrayPlayground {

    /**
     * Returns the index of the target or -1 if it is not present.
     */
    public static int linearSearch(int[] values, int target) {
        // Scan from left to right until the target is found.
        for (int index = 0; index < values.length; index++) {
            if (values[index] == target) {
                return index;
            }
        }

        return -1;
    }

    /**
     * Simulates insertion by creating a larger array and shifting items.
     */
    public static int[] insertAt(int[] values, int index, int newValue) {
        // Create a new array because Java arrays have fixed size.
        int[] result = new int[values.length + 1];

        // Copy items before the insertion point.
        System.arraycopy(values, 0, result, 0, index);

        // Place the new value at the chosen slot.
        result[index] = newValue;

        // Copy the remaining values one position to the right.
        System.arraycopy(values, index, result, index + 1, values.length - index);
        return result;
    }

    /**
     * Demonstrates the core array operations beginners should know first.
     */
    public static void main(String[] args) {
        // Initialize an array using literal syntax.
        int[] marks = {72, 81, 95, 64};

        // Print the original content.
        System.out.println("Original marks: " + Arrays.toString(marks));

        // Access one element by index.
        System.out.println("Value at index 2: " + marks[2]);

        // Update one element in place.
        marks[3] = 70;
        System.out.println("After update: " + Arrays.toString(marks));

        // Search linearly in an unsorted array.
        int foundIndex = linearSearch(marks, 95);
        System.out.println("Index of 95: " + foundIndex);

        // Iterate with an enhanced for-loop.
        System.out.print("Iterating values: ");
        for (int mark : marks) {
            System.out.print(mark + " ");
        }
        System.out.println();

        // Simulate insertion because arrays are fixed-size.
        int[] resized = insertAt(marks, 2, 88);
        System.out.println("After conceptual insert at index 2: " + Arrays.toString(resized));

        // Sort and search using built-in helpers.
        Arrays.sort(resized);
        System.out.println("Sorted values: " + Arrays.toString(resized));
        System.out.println("Binary search for 88 gives index: " + Arrays.binarySearch(resized, 88));
    }
}