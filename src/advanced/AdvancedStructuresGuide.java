package advanced;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Random;
import java.util.Set;

/**
 * Survey guide for interview-heavy composite data structures.
 */
public class AdvancedStructuresGuide {

    static class MinStack {
        private final ArrayDeque<Integer> values = new ArrayDeque<>();
        private final ArrayDeque<Integer> mins = new ArrayDeque<>();

        public void push(int value) {
            values.push(value);
            if (mins.isEmpty() || value <= mins.peek()) {
                mins.push(value);
            }
        }

        public int pop() {
            int removed = values.pop();
            if (removed == mins.peek()) {
                mins.pop();
            }
            return removed;
        }

        public int getMin() {
            return mins.peek();
        }
    }

    static class MaxStack {
        private final ArrayDeque<Integer> stack = new ArrayDeque<>();
        private final ArrayDeque<Integer> maxes = new ArrayDeque<>();

        public void push(int value) {
            stack.push(value);
            if (maxes.isEmpty() || value >= maxes.peek()) {
                maxes.push(value);
            }
        }

        public int pop() {
            int removed = stack.pop();
            if (removed == maxes.peek()) {
                maxes.pop();
            }
            return removed;
        }

        public int peekMax() {
            return maxes.peek();
        }
    }

    static class QueueUsingStacks {
        private final ArrayDeque<Integer> newest = new ArrayDeque<>();
        private final ArrayDeque<Integer> oldest = new ArrayDeque<>();

        public void offer(int value) {
            newest.push(value);
        }

        public int poll() {
            shiftIfNeeded();
            return oldest.pop();
        }

        private void shiftIfNeeded() {
            if (oldest.isEmpty()) {
                while (!newest.isEmpty()) {
                    oldest.push(newest.pop());
                }
            }
        }
    }

    static class StackUsingQueue {
        private final Queue<Integer> queue = new ArrayDeque<>();

        public void push(int value) {
            queue.offer(value);
            for (int count = 0; count < queue.size() - 1; count++) {
                queue.offer(queue.poll());
            }
        }

        public int pop() {
            return queue.remove();
        }

        public int top() {
            return queue.element();
        }
    }

    static class MedianFinder {
        private final PriorityQueue<Integer> leftMax = new PriorityQueue<>(Collections.reverseOrder());
        private final PriorityQueue<Integer> rightMin = new PriorityQueue<>();

        public void addNum(int value) {
            if (leftMax.isEmpty() || value <= leftMax.peek()) {
                leftMax.offer(value);
            } else {
                rightMin.offer(value);
            }

            if (leftMax.size() > rightMin.size() + 1) {
                rightMin.offer(leftMax.poll());
            }
            if (rightMin.size() > leftMax.size()) {
                leftMax.offer(rightMin.poll());
            }
        }

        public double findMedian() {
            if (leftMax.size() == rightMin.size()) {
                return (leftMax.peek() + rightMin.peek()) / 2.0;
            }
            return leftMax.peek();
        }
    }

    static class TimeMap {
        private final Map<String, List<Entry>> store = new HashMap<>();

        private static class Entry {
            String value;
            int timestamp;

            Entry(String value, int timestamp) {
                this.value = value;
                this.timestamp = timestamp;
            }
        }

        public void set(String key, String value, int timestamp) {
            store.computeIfAbsent(key, ignored -> new ArrayList<>()).add(new Entry(value, timestamp));
        }

        public String get(String key, int timestamp) {
            List<Entry> entries = store.getOrDefault(key, List.of());
            String answer = "";
            int left = 0;
            int right = entries.size() - 1;
            while (left <= right) {
                int mid = (left + right) / 2;
                if (entries.get(mid).timestamp <= timestamp) {
                    answer = entries.get(mid).value;
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            return answer;
        }
    }

    static class SnapshotArray {
        private final List<int[]>[] history;
        private int snapshotId;

        @SuppressWarnings("unchecked")
        SnapshotArray(int length) {
            history = new List[length];
            for (int index = 0; index < length; index++) {
                history[index] = new ArrayList<>();
                history[index].add(new int[] {0, 0});
            }
        }

        public void set(int index, int value) {
            List<int[]> records = history[index];
            int[] last = records.get(records.size() - 1);
            if (last[0] == snapshotId) {
                last[1] = value;
            } else {
                records.add(new int[] {snapshotId, value});
            }
        }

        public int snap() {
            return snapshotId++;
        }

        public int get(int index, int snapId) {
            List<int[]> records = history[index];
            int left = 0;
            int right = records.size() - 1;
            int answer = 0;
            while (left <= right) {
                int mid = (left + right) / 2;
                if (records.get(mid)[0] <= snapId) {
                    answer = records.get(mid)[1];
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
            return answer;
        }
    }

    static class RandomizedSet {
        private final List<Integer> values = new ArrayList<>();
        private final Map<Integer, Integer> positions = new HashMap<>();
        private final Random random = new Random(0);

        public boolean insert(int value) {
            if (positions.containsKey(value)) {
                return false;
            }
            positions.put(value, values.size());
            values.add(value);
            return true;
        }

        public boolean remove(int value) {
            Integer index = positions.get(value);
            if (index == null) {
                return false;
            }

            int lastValue = values.get(values.size() - 1);
            values.set(index, lastValue);
            positions.put(lastValue, index);
            values.remove(values.size() - 1);
            positions.remove(value);
            return true;
        }

        public int getRandom() {
            return values.get(random.nextInt(values.size()));
        }
    }

    static class DesignHashSet {
        private final boolean[] present = new boolean[1001];

        public void add(int key) {
            present[key] = true;
        }

        public void remove(int key) {
            present[key] = false;
        }

        public boolean contains(int key) {
            return present[key];
        }
    }

    static class DesignHashMap {
        private final int[] values = new int[1001];
        private final Set<Integer> seen = new HashSet<>();

        public void put(int key, int value) {
            values[key] = value;
            seen.add(key);
        }

        public int get(int key) {
            return seen.contains(key) ? values[key] : -1;
        }

        public void remove(int key) {
            seen.remove(key);
        }
    }

    static class AllOneSketch {
        private final Map<String, Integer> counts = new HashMap<>();
        private final Map<Integer, LinkedHashSet<String>> groups = new HashMap<>();
        private int minCount;
        private int maxCount;

        public void inc(String key) {
            int oldCount = counts.getOrDefault(key, 0);
            int newCount = oldCount + 1;
            counts.put(key, newCount);

            if (oldCount > 0) {
                LinkedHashSet<String> oldGroup = groups.get(oldCount);
                oldGroup.remove(key);
                if (oldGroup.isEmpty() && minCount == oldCount) {
                    minCount = newCount;
                }
            }

            groups.computeIfAbsent(newCount, ignored -> new LinkedHashSet<>()).add(key);
            maxCount = Math.max(maxCount, newCount);
            if (minCount == 0 || newCount < minCount) {
                minCount = newCount;
            }
        }

        public String getMaxKey() {
            LinkedHashSet<String> group = groups.get(maxCount);
            return group == null || group.isEmpty() ? "" : group.iterator().next();
        }

        public String getMinKey() {
            LinkedHashSet<String> group = groups.get(minCount);
            return group == null || group.isEmpty() ? "" : group.iterator().next();
        }
    }

    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        minStack.push(5);
        minStack.push(2);
        minStack.push(7);
        System.out.println("MinStack minimum: " + minStack.getMin());
        minStack.pop();
        System.out.println("Min after pop: " + minStack.getMin());

        MaxStack maxStack = new MaxStack();
        maxStack.push(3);
        maxStack.push(9);
        maxStack.push(5);
        System.out.println("MaxStack maximum: " + maxStack.peekMax());
        maxStack.pop();
        System.out.println("MaxStack maximum after pop: " + maxStack.peekMax());

        QueueUsingStacks queue = new QueueUsingStacks();
        queue.offer(10);
        queue.offer(20);
        System.out.println("Queue using stacks poll: " + queue.poll());

        StackUsingQueue stackUsingQueue = new StackUsingQueue();
        stackUsingQueue.push(11);
        stackUsingQueue.push(22);
        stackUsingQueue.push(33);
        System.out.println("Stack using queue top: " + stackUsingQueue.top());
        System.out.println("Stack using queue pop: " + stackUsingQueue.pop());

        MedianFinder medianFinder = new MedianFinder();
        medianFinder.addNum(5);
        medianFinder.addNum(2);
        medianFinder.addNum(8);
        medianFinder.addNum(10);
        System.out.println("Median finder result: " + medianFinder.findMedian());

        TimeMap timeMap = new TimeMap();
        timeMap.set("lang", "java", 1);
        timeMap.set("lang", "java17", 3);
        System.out.println("Time map get at t=2: " + timeMap.get("lang", 2));
        System.out.println("Time map get at t=3: " + timeMap.get("lang", 3));

        SnapshotArray snapshotArray = new SnapshotArray(3);
        snapshotArray.set(0, 7);
        int snapId = snapshotArray.snap();
        snapshotArray.set(0, 9);
        System.out.println("SnapshotArray get(0, snapId): " + snapshotArray.get(0, snapId));

        RandomizedSet randomizedSet = new RandomizedSet();
        randomizedSet.insert(1);
        randomizedSet.insert(2);
        randomizedSet.remove(1);
        System.out.println("RandomizedSet random sample: " + randomizedSet.getRandom());

        DesignHashSet designHashSet = new DesignHashSet();
        designHashSet.add(42);
        System.out.println("DesignHashSet contains 42: " + designHashSet.contains(42));

        DesignHashMap designHashMap = new DesignHashMap();
        designHashMap.put(9, 99);
        System.out.println("DesignHashMap get 9: " + designHashMap.get(9));

        AllOneSketch allOne = new AllOneSketch();
        allOne.inc("java");
        allOne.inc("java");
        allOne.inc("tree");
        System.out.println("All O(1) sketch max key: " + allOne.getMaxKey());
        System.out.println("All O(1) sketch min key: " + allOne.getMinKey());

        System.out.println("Sliding Window Deque idea: keep candidate indices in decreasing order.");
        System.out.println("All O(1) Data Structure production idea: use a doubly linked list of frequency buckets for true O(1) min and max updates.");
        System.out.println("Skip List idea: layered linked lists for probabilistic logarithmic search.");
        System.out.println("Bloom Filter theory: multiple hashes into a bit array with false positives but no false negatives for inserted items.");
        System.out.println("Rope theory: tree-based string representation for efficient concatenation and slicing on huge text.");
        System.out.println("Suffix Trie basics: trie built from all suffixes for substring-style lookup, though expensive in raw form.");
    }
}