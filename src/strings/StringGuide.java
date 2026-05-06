package strings;

import java.util.Arrays;

/**
 * Introduces immutable String operations used in day-one and interview settings.
 */
public class StringGuide {

    /**
     * Counts vowels in a string using a direct scan.
     */
    public static int countVowels(String text) {
        int count = 0;

        // Convert to lower case once so comparisons stay simple.
        String lower = text.toLowerCase();
        for (int index = 0; index < lower.length(); index++) {
            char current = lower.charAt(index);
            if (current == 'a' || current == 'e' || current == 'i' || current == 'o' || current == 'u') {
                count++;
            }
        }

        return count;
    }

    /**
     * Demonstrates initialization, lookup, slicing, splitting, and iteration for strings.
     */
    public static void main(String[] args) {
        // Initialize a string literal.
        String message = "Java data structures";

        // Access core details.
        System.out.println("Original string: " + message);
        System.out.println("Length: " + message.length());
        System.out.println("Character at index 5: " + message.charAt(5));

        // Search for a substring.
        System.out.println("Index of 'data': " + message.indexOf("data"));

        // Create derived strings because String is immutable.
        System.out.println("Uppercase: " + message.toUpperCase());
        System.out.println("Substring(5, 9): " + message.substring(5, 9));

        // Split the text into words.
        String[] parts = message.split(" ");
        System.out.println("Split words: " + Arrays.toString(parts));

        // Iterate over characters.
        System.out.print("Characters: ");
        for (char ch : message.toCharArray()) {
            System.out.print(ch + " ");
        }
        System.out.println();

        // Use a helper method for a common scan pattern.
        System.out.println("Vowel count: " + countVowels(message));
    }
}