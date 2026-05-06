package trees;

import java.util.Arrays;

/**
 * Explains heap as a tree while showing the equivalent array mapping.
 */
public class HeapTreeGuide {

    public static int leftChild(int index) {
        return index * 2 + 1;
    }

    public static int rightChild(int index) {
        return index * 2 + 2;
    }

    public static int parent(int index) {
        return (index - 1) / 2;
    }

    public static void main(String[] args) {
        int[] minHeapArray = {3, 5, 8, 9, 12, 14, 20};
        System.out.println("Heap array: " + Arrays.toString(minHeapArray));
        System.out.println("Tree view using array indices:");

        for (int index = 0; index < minHeapArray.length; index++) {
            int left = leftChild(index);
            int right = rightChild(index);
            System.out.print("Node " + minHeapArray[index]);
            if (index > 0) {
                System.out.print(" parent=" + minHeapArray[parent(index)]);
            }
            if (left < minHeapArray.length) {
                System.out.print(" left=" + minHeapArray[left]);
            }
            if (right < minHeapArray.length) {
                System.out.print(" right=" + minHeapArray[right]);
            }
            System.out.println();
        }

        System.out.println("Interview note: a heap tree only guarantees local parent-child order, not full sorted order.");
    }
}