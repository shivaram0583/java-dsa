package strings;

/**
 * Compares StringBuilder and StringBuffer for mutable text operations.
 */
public class StringBuilderBufferGuide {

    /**
     * Creates a sentence efficiently using StringBuilder.
     */
    public static String buildSentenceWithBuilder() {
        // Use StringBuilder for single-threaded mutable text assembly.
        StringBuilder builder = new StringBuilder();
        builder.append("Learn");
        builder.append(' ');
        builder.append("DSA");
        builder.append(' ');
        builder.append("step");
        builder.append(' ');
        builder.append("by");
        builder.append(' ');
        builder.append("step");
        return builder.toString();
    }

    /**
     * Creates a sentence using StringBuffer to show the matching API.
     */
    public static String buildSentenceWithBuffer() {
        // Use StringBuffer when synchronized mutation is required.
        StringBuffer buffer = new StringBuffer("Thread-safe");
        buffer.append(' ');
        buffer.append("text");
        buffer.append(' ');
        buffer.append("build");
        return buffer.toString();
    }

    /**
     * Demonstrates append, insert, replace, delete, reverse, and print operations.
     */
    public static void main(String[] args) {
        // Build mutable text efficiently.
        StringBuilder builder = new StringBuilder("Java");
        builder.append(" collections");
        builder.insert(5, "17 ");
        builder.replace(0, 4, "Core");
        System.out.println("Builder after append/insert/replace: " + builder);

        // Delete a range and reverse the text.
        builder.delete(5, 8);
        System.out.println("Builder after delete: " + builder);
        System.out.println("Builder reversed: " + new StringBuilder(builder).reverse());

        // Show the helper outputs.
        System.out.println("Sentence with builder: " + buildSentenceWithBuilder());
        System.out.println("Sentence with buffer: " + buildSentenceWithBuffer());
    }
}