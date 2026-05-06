package unionfind;

import java.util.Arrays;

/**
 * Union find with path compression and union by rank.
 */
public class UnionFindGuide {

    public static class UnionFind {
        private final int[] parent;
        private final int[] rank;

        public UnionFind(int size) {
            parent = new int[size];
            rank = new int[size];
            for (int index = 0; index < size; index++) {
                parent[index] = index;
            }
        }

        public int find(int value) {
            if (parent[value] != value) {
                parent[value] = find(parent[value]);
            }
            return parent[value];
        }

        public boolean union(int first, int second) {
            int rootFirst = find(first);
            int rootSecond = find(second);

            if (rootFirst == rootSecond) {
                return false;
            }

            if (rank[rootFirst] < rank[rootSecond]) {
                parent[rootFirst] = rootSecond;
            } else if (rank[rootFirst] > rank[rootSecond]) {
                parent[rootSecond] = rootFirst;
            } else {
                parent[rootSecond] = rootFirst;
                rank[rootFirst]++;
            }

            return true;
        }

        public boolean connected(int first, int second) {
            return find(first) == find(second);
        }

        public int[] parentSnapshot() {
            return Arrays.copyOf(parent, parent.length);
        }
    }

    public static void main(String[] args) {
        UnionFind unionFind = new UnionFind(6);
        unionFind.union(0, 1);
        unionFind.union(1, 2);
        unionFind.union(3, 4);
        System.out.println("Connected 0 and 2: " + unionFind.connected(0, 2));
        System.out.println("Connected 0 and 4: " + unionFind.connected(0, 4));
        unionFind.union(2, 4);
        System.out.println("Connected 0 and 4 after union: " + unionFind.connected(0, 4));
        System.out.println("Parent array: " + Arrays.toString(unionFind.parentSnapshot()));
    }
}