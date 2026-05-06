package collections.map;

import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.IdentityHashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.WeakHashMap;

/**
 * Covers the Map interface and major implementations.
 */
public class MapGuide {

    private enum Level {
        BEGINNER,
        INTERMEDIATE,
        INTERVIEW
    }

    public static void main(String[] args) {
        Map<String, Integer> hashMap = new HashMap<>();
        hashMap.put("A", 1);
        hashMap.put("B", 2);
        hashMap.computeIfAbsent("C", ignored -> 3);
        System.out.println("HashMap: " + hashMap);

        Map<String, Integer> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("first", 1);
        linkedHashMap.put("second", 2);
        System.out.println("LinkedHashMap: " + linkedHashMap);

        TreeMap<Integer, String> treeMap = new TreeMap<>();
        treeMap.put(3, "three");
        treeMap.put(1, "one");
        treeMap.put(2, "two");
        System.out.println("TreeMap: " + treeMap);

        Hashtable<String, String> hashtable = new Hashtable<>();
        hashtable.put("sync", "legacy");
        hashtable.put("nulls", "not allowed");
        System.out.println("Hashtable: " + hashtable);

        WeakHashMap<Object, String> weakHashMap = new WeakHashMap<>();
        Object weakKey = new Object();
        weakHashMap.put(weakKey, "value");
        System.out.println("WeakHashMap size before GC hint: " + weakHashMap.size());

        IdentityHashMap<String, Integer> identityHashMap = new IdentityHashMap<>();
        identityHashMap.put(new String("x"), 1);
        identityHashMap.put(new String("x"), 2);
        System.out.println("IdentityHashMap size for equal text keys: " + identityHashMap.size());

        EnumMap<Level, String> enumMap = new EnumMap<>(Level.class);
        enumMap.put(Level.BEGINNER, "arrays");
        enumMap.put(Level.INTERVIEW, "cache design");
        System.out.println("EnumMap: " + enumMap);

        System.out.println("Entry iteration:");
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("Arrays.asList helper preview: " + Arrays.asList("a", "b", "c"));
    }
}