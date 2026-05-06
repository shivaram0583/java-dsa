package heap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertIterableEquals;

import org.junit.jupiter.api.Test;

class HeapGuideTest {

    @Test
    void customMinHeapMaintainsOrder() {
        HeapGuide.MinHeap heap = new HeapGuide.MinHeap();
        heap.add(5);
        heap.add(2);
        heap.add(8);
        heap.add(1);

        assertEquals(1, heap.poll());
        assertEquals(2, heap.poll());
        assertEquals(5, heap.peek());
    }

    @Test
    void topKSmallestReturnsThreeCandidates() {
        assertIterableEquals(
            java.util.Set.of(1, 3, 4),
            new java.util.HashSet<>(HeapGuide.topKSmallest(new int[] {9, 4, 1, 7, 3, 6}, 3))
        );
    }
}