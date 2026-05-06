package basics;

/**
 * Demonstrates common bit operations used in beginner and interview settings.
 */
public class BitManipulationBasics {

    /**
     * Sets the bit at the requested position.
     */
    public static int setBit(int value, int position) {
        return value | (1 << position);
    }

    /**
     * Clears the bit at the requested position.
     */
    public static int clearBit(int value, int position) {
        return value & ~(1 << position);
    }

    /**
     * Toggles the bit at the requested position.
     */
    public static int toggleBit(int value, int position) {
        return value ^ (1 << position);
    }

    /**
     * Checks whether the bit at the requested position is on.
     */
    public static boolean isBitSet(int value, int position) {
        return (value & (1 << position)) != 0;
    }

    /**
     * Prints a decimal value together with a binary view.
     */
    public static void printBinary(String label, int value) {
        // Show the label, decimal value, and binary form together.
        System.out.println(label + " = " + value + " (binary " + Integer.toBinaryString(value) + ")");
    }

    /**
     * Walks through the most common bit operations.
     */
    public static void main(String[] args) {
        // Start with an empty mask where all bits are zero.
        int mask = 0;
        printBinary("Initial mask", mask);

        // Turn on bit position 1.
        mask = setBit(mask, 1);
        printBinary("After setting bit 1", mask);

        // Turn on bit position 3.
        mask = setBit(mask, 3);
        printBinary("After setting bit 3", mask);

        // Check whether bit 1 is currently on.
        System.out.println("Is bit 1 set? " + isBitSet(mask, 1));

        // Toggle bit 1 so it becomes off.
        mask = toggleBit(mask, 1);
        printBinary("After toggling bit 1", mask);

        // Clear bit 3 explicitly.
        mask = clearBit(mask, 3);
        printBinary("After clearing bit 3", mask);

        // Demonstrate quick odd/even check using the last bit.
        int number = 13;
        System.out.println(number + " is odd: " + ((number & 1) == 1));

        // Count how many bits are on in the number.
        System.out.println("Set bits in " + number + ": " + Integer.bitCount(number));
    }
}