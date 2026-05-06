package trees.segmenttree;

import java.util.Arrays;

/**
 * Segment tree for range sum queries and point updates.
 */
public class SegmentTreeGuide {

    public static class SegmentTree {
        private final int[] tree;
        private final int size;

        public SegmentTree(int[] values) {
            this.size = values.length;
            this.tree = new int[size * 4];
            build(1, 0, size - 1, values);
        }

        private void build(int node, int left, int right, int[] values) {
            if (left == right) {
                tree[node] = values[left];
                return;
            }
            int mid = (left + right) / 2;
            build(node * 2, left, mid, values);
            build(node * 2 + 1, mid + 1, right, values);
            tree[node] = tree[node * 2] + tree[node * 2 + 1];
        }

        public int query(int queryLeft, int queryRight) {
            return query(1, 0, size - 1, queryLeft, queryRight);
        }

        private int query(int node, int left, int right, int queryLeft, int queryRight) {
            if (queryRight < left || right < queryLeft) {
                return 0;
            }
            if (queryLeft <= left && right <= queryRight) {
                return tree[node];
            }
            int mid = (left + right) / 2;
            return query(node * 2, left, mid, queryLeft, queryRight)
                + query(node * 2 + 1, mid + 1, right, queryLeft, queryRight);
        }

        public void update(int index, int newValue) {
            update(1, 0, size - 1, index, newValue);
        }

        private void update(int node, int left, int right, int index, int newValue) {
            if (left == right) {
                tree[node] = newValue;
                return;
            }
            int mid = (left + right) / 2;
            if (index <= mid) {
                update(node * 2, left, mid, index, newValue);
            } else {
                update(node * 2 + 1, mid + 1, right, index, newValue);
            }
            tree[node] = tree[node * 2] + tree[node * 2 + 1];
        }

        public int[] debugTreeArray() {
            return Arrays.copyOf(tree, tree.length);
        }
    }

    public static void main(String[] args) {
        int[] values = {2, 1, 5, 3, 4};
        SegmentTree tree = new SegmentTree(values);
        System.out.println("Query [1, 3]: " + tree.query(1, 3));
        tree.update(2, 10);
        System.out.println("After update index 2 to 10, query [1, 3]: " + tree.query(1, 3));
    }
}