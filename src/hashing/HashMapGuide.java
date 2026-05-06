package hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/**
 * Demonstrates the main hash- and tree-based map/set types used in Java interviews.
 */
public class HashMapGuide {

    public static Map<Character, Integer> frequencyMap(String text) {
        Map<Character, Integer> counts = new HashMap<>();
        for (char ch : text.toCharArray()) {
            counts.merge(ch, 1, Integer::sum);
        }
        return counts;
    }

    public static Map<Integer, Integer> prefixSumFrequency(int[] values) {
        Map<Integer, Integer> prefixCounts = new HashMap<>();
        int runningSum = 0;
        prefixCounts.put(0, 1);

        for (int value : values) {
            runningSum += value;
            prefixCounts.merge(runningSum, 1, Integer::sum);
        }

        return prefixCounts;
    }

    public static void main(String[] args) {
        // HashMap for fast average lookup.
        HashMap<String, Integer> marks = new HashMap<>();
        marks.put("Ava", 90);
        marks.put("Ben", 82);
        marks.put("Cara", 95);
        marks.put("Ben", 84);
        System.out.println("HashMap: " + marks);
        System.out.println("Get Ava: " + marks.get("Ava"));
        System.out.println("Contains key Cara: " + marks.containsKey("Cara"));

        // HashSet for uniqueness.
        HashSet<Integer> uniqueValues = new HashSet<>(Arrays.asList(3, 1, 4, 1, 5, 9));
        System.out.println("HashSet: " + uniqueValues);

        // Linked variants preserve insertion order.
        LinkedHashMap<String, Integer> linkedMap = new LinkedHashMap<>();
        linkedMap.put("first", 1);
        linkedMap.put("second", 2);
        linkedMap.put("third", 3);
        System.out.println("LinkedHashMap order: " + linkedMap);

        LinkedHashSet<String> linkedSet = new LinkedHashSet<>();
        linkedSet.add("red");
        linkedSet.add("green");
        linkedSet.add("blue");
        System.out.println("LinkedHashSet order: " + linkedSet);

        // Tree variants keep sorted order.
        TreeMap<Integer, String> ranking = new TreeMap<>();
        ranking.put(3, "third");
        ranking.put(1, "first");
        ranking.put(2, "second");
        System.out.println("TreeMap sorted keys: " + ranking);

        TreeSet<Integer> sortedSet = new TreeSet<>(Arrays.asList(5, 2, 8, 1));
        System.out.println("TreeSet sorted values: " + sortedSet);

        // Hashtable exists mostly for interview awareness.
        Hashtable<String, String> table = new Hashtable<>();
        table.put("language", "Java");
        table.put("level", "beginner-to-interview");
        System.out.println("Hashtable: " + table);

        // Frequency map pattern.
        System.out.println("Frequency map for 'banana': " + frequencyMap("banana"));

        // Prefix sum map pattern.
        System.out.println("Prefix sum frequencies: " + prefixSumFrequency(new int[] {2, -1, 3, 1, -2}));
    }
}