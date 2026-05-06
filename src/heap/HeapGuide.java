package heap;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.PriorityQueue;

/**
 * Demonstrates min heap, max heap, custom heap, heapify, and top-k style usage.
 */
public class HeapGuide {

    public static class MinHeap {
        private final List<Integer> values = new ArrayList<>();

        public void add(int value) {
            values.add(value);
            siftUp(values.size() - 1);
        }

        public int peek() {
            if (values.isEmpty()) {
                throw new IllegalStateException("Heap is empty");
            }
            return values.get(0);
        }

        public int poll() {
            if (values.isEmpty()) {
                throw new IllegalStateException("Heap is empty");
            }

            int result = values.get(0);
            int last = values.remove(values.size() - 1);
            if (!values.isEmpty()) {
                values.set(0, last);
                siftDown(0);
            }
            return result;
        }

        public void heapify(List<Integer> input) {
            values.clear();
            values.addAll(input);
            for (int index = parent(values.size() - 1); index >= 0; index--) {
                siftDown(index);
            }
        }

        public List<Integer> snapshot() {
            return new ArrayList<>(values);
        }

        private void siftUp(int index) {
            while (index > 0) {
                int parent = parent(index);
                if (values.get(parent) <= values.get(index)) {
                    return;
                }
                swap(parent, index);
                index = parent;
            }
        }

        private void siftDown(int index) {
            while (true) {
                int left = left(index);
                int right = right(index);
                int smallest = index;

                if (left < values.size() && values.get(left) < values.get(smallest)) {
                    smallest = left;
                }
                if (right < values.size() && values.get(right) < values.get(smallest)) {
                    smallest = right;
                }
                if (smallest == index) {
                    return;
                }
                swap(index, smallest);
                index = smallest;
            }
        }

        private int parent(int index) {
            return (index - 1) / 2;
        }

        private int left(int index) {
            return index * 2 + 1;
        }

        private int right(int index) {
            return index * 2 + 2;
        }

        private void swap(int first, int second) {
            int tmp = values.get(first);
            values.set(first, values.get(second));
            values.set(second, tmp);
        }
    }

    public static List<Integer> topKSmallest(int[] values, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int value : values) {
            maxHeap.offer(value);
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }
        }
        return new ArrayList<>(maxHeap);
    }

    public static void main(String[] args) {
        MinHeap customMinHeap = new MinHeap();
        customMinHeap.heapify(List.of(7, 3, 10, 1, 5));
        System.out.println("Custom min heap array: " + customMinHeap.snapshot());
        System.out.println("Poll min: " + customMinHeap.poll());
        customMinHeap.add(2);
        System.out.println("After add(2): " + customMinHeap.snapshot());

        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        minHeap.offer(40);
        minHeap.offer(15);
        minHeap.offer(25);
        System.out.println("PriorityQueue min peek: " + minHeap.peek());

        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        maxHeap.offer(40);
        maxHeap.offer(15);
        maxHeap.offer(25);
        System.out.println("Max heap peek: " + maxHeap.peek());

        System.out.println("Top 3 smallest: " + topKSmallest(new int[] {9, 4, 1, 7, 3, 6}, 3));
        System.out.println("K-way merge pattern: keep one current element from each sorted source in a min heap.");
    }
}