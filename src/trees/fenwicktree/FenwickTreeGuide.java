package trees.fenwicktree;

import java.util.Arrays;

/**
 * Fenwick tree for prefix sums.
 */
public class FenwickTreeGuide {

    public static class FenwickTree {
        private final int[] tree;

        public FenwickTree(int size) {
            this.tree = new int[size + 1];
        }

        public void add(int index, int delta) {
            for (int current = index + 1; current < tree.length; current += current & -current) {
                tree[current] += delta;
            }
        }

        public int prefixSum(int index) {
            int result = 0;
            for (int current = index + 1; current > 0; current -= current & -current) {
                result += tree[current];
            }
            return result;
        }

        public int rangeSum(int left, int right) {
            return prefixSum(right) - (left == 0 ? 0 : prefixSum(left - 1));
        }

        public int[] debugTree() {
            return Arrays.copyOf(tree, tree.length);
        }
    }

    public static void main(String[] args) {
        int[] values = {2, 1, 5, 3, 4};
        FenwickTree tree = new FenwickTree(values.length);
        for (int index = 0; index < values.length; index++) {
            tree.add(index, values[index]);
        }
        System.out.println("Fenwick internal tree: " + Arrays.toString(tree.debugTree()));
        System.out.println("Prefix sum to index 3: " + tree.prefixSum(3));
        System.out.println("Range sum [1, 4]: " + tree.rangeSum(1, 4));
    }
}