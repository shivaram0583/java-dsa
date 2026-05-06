package hashing;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CustomHashMapDemoTest {

    @Test
    void putGetUpdateAndRemoveWork() {
        CustomHashMapDemo.CustomHashMap<String, Integer> map = new CustomHashMapDemo.CustomHashMap<>();
        map.put("one", 1);
        map.put("two", 2);
        map.put("two", 22);

        assertEquals(1, map.get("one"));
        assertEquals(22, map.get("two"));
        assertTrue(map.containsKey("one"));
        assertEquals(2, map.size());
        assertEquals(22, map.remove("two"));
        assertFalse(map.containsKey("two"));
        assertNull(map.get("two"));
    }
}