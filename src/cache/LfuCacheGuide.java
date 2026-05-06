package cache;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/**
 * LFU cache explanation with working implementation for core operations.
 */
public class LfuCacheGuide {

    public static class LfuCache {
        private final int capacity;
        private int minFrequency;
        private final Map<Integer, Integer> values = new HashMap<>();
        private final Map<Integer, Integer> frequencies = new HashMap<>();
        private final Map<Integer, LinkedHashSet<Integer>> groups = new HashMap<>();

        public LfuCache(int capacity) {
            this.capacity = capacity;
        }

        public int get(int key) {
            if (!values.containsKey(key)) {
                return -1;
            }
            increaseFrequency(key);
            return values.get(key);
        }

        public void put(int key, int value) {
            if (capacity == 0) {
                return;
            }

            if (values.containsKey(key)) {
                values.put(key, value);
                increaseFrequency(key);
                return;
            }

            if (values.size() == capacity) {
                LinkedHashSet<Integer> lowestGroup = groups.get(minFrequency);
                int keyToRemove = lowestGroup.iterator().next();
                lowestGroup.remove(keyToRemove);
                values.remove(keyToRemove);
                frequencies.remove(keyToRemove);
            }

            values.put(key, value);
            frequencies.put(key, 1);
            groups.computeIfAbsent(1, ignored -> new LinkedHashSet<>()).add(key);
            minFrequency = 1;
        }

        private void increaseFrequency(int key) {
            int oldFrequency = frequencies.get(key);
            int newFrequency = oldFrequency + 1;

            groups.get(oldFrequency).remove(key);
            if (oldFrequency == minFrequency && groups.get(oldFrequency).isEmpty()) {
                minFrequency++;
            }

            frequencies.put(key, newFrequency);
            groups.computeIfAbsent(newFrequency, ignored -> new LinkedHashSet<>()).add(key);
        }
    }

    public static void main(String[] args) {
        LfuCache cache = new LfuCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        System.out.println("Get 1: " + cache.get(1));
        cache.put(3, 30);
        System.out.println("Get 2 after LFU eviction: " + cache.get(2));
        System.out.println("Get 3: " + cache.get(3));
    }
}