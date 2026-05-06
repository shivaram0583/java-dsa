package linkedlist.singly;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SinglyLinkedListDemoTest {

    @Test
    void supportsCoreOperations() {
        SinglyLinkedListDemo list = new SinglyLinkedListDemo();
        list.addFirst(20);
        list.addFirst(10);
        list.addLast(30);

        assertEquals(3, list.size());
        assertEquals(10, list.get(0));
        assertTrue(list.contains(20));

        list.set(1, 25);
        assertIterableEquals(java.util.List.of(10, 25, 30), list.toList());
        assertTrue(list.removeValue(25));
        assertFalse(list.contains(25));
        assertEquals(10, list.removeFirst());
    }
}