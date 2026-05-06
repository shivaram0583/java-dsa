package hashing;

import java.util.ArrayList;
import java.util.List;

/**
 * Simplified custom hash map using separate chaining for collision handling.
 */
public class CustomHashMapDemo {

    private static class Entry<K, V> {
        private final K key;
        private V value;
        private Entry<K, V> next;

        private Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    public static class CustomHashMap<K, V> {
        private Entry<K, V>[] buckets;
        private int size;

        @SuppressWarnings("unchecked")
        public CustomHashMap() {
            buckets = (Entry<K, V>[]) new Entry[8];
        }

        public void put(K key, V value) {
            ensureCapacity();
            int bucketIndex = indexFor(key);
            Entry<K, V> current = buckets[bucketIndex];

            while (current != null) {
                if (keysEqual(current.key, key)) {
                    current.value = value;
                    return;
                }
                current = current.next;
            }

            Entry<K, V> newEntry = new Entry<>(key, value);
            newEntry.next = buckets[bucketIndex];
            buckets[bucketIndex] = newEntry;
            size++;
        }

        public V get(K key) {
            Entry<K, V> current = buckets[indexFor(key)];
            while (current != null) {
                if (keysEqual(current.key, key)) {
                    return current.value;
                }
                current = current.next;
            }
            return null;
        }

        public boolean containsKey(K key) {
            return get(key) != null;
        }

        public V remove(K key) {
            int bucketIndex = indexFor(key);
            Entry<K, V> current = buckets[bucketIndex];
            Entry<K, V> previous = null;

            while (current != null) {
                if (keysEqual(current.key, key)) {
                    if (previous == null) {
                        buckets[bucketIndex] = current.next;
                    } else {
                        previous.next = current.next;
                    }
                    size--;
                    return current.value;
                }
                previous = current;
                current = current.next;
            }

            return null;
        }

        public int size() {
            return size;
        }

        public List<String> debugEntries() {
            List<String> entries = new ArrayList<>();

            for (Entry<K, V> bucket : buckets) {
                Entry<K, V> current = bucket;
                while (current != null) {
                    entries.add(current.key + "=" + current.value);
                    current = current.next;
                }
            }

            return entries;
        }

        private int indexFor(K key) {
            return Math.floorMod(key == null ? 0 : key.hashCode(), buckets.length);
        }

        private boolean keysEqual(K first, K second) {
            return first == second || (first != null && first.equals(second));
        }

        @SuppressWarnings("unchecked")
        private void ensureCapacity() {
            if ((double) size / buckets.length < 0.75) {
                return;
            }

            Entry<K, V>[] oldBuckets = buckets;
            buckets = (Entry<K, V>[]) new Entry[oldBuckets.length * 2];
            size = 0;

            for (Entry<K, V> bucket : oldBuckets) {
                Entry<K, V> current = bucket;
                while (current != null) {
                    put(current.key, current.value);
                    current = current.next;
                }
            }
        }
    }

    public static void main(String[] args) {
        CustomHashMap<String, Integer> map = new CustomHashMap<>();

        // Insert values and trigger bucket usage.
        map.put("apple", 3);
        map.put("banana", 5);
        map.put("orange", 2);
        System.out.println("Custom map entries: " + map.debugEntries());

        // Update an existing key.
        map.put("banana", 6);
        System.out.println("Get banana: " + map.get("banana"));

        // Remove a key and verify size changes.
        System.out.println("Removed apple value: " + map.remove("apple"));
        System.out.println("Contains apple: " + map.containsKey("apple"));
        System.out.println("Current size: " + map.size());
    }
}