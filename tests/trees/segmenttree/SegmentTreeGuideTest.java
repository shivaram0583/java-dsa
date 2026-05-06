package trees.segmenttree;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SegmentTreeGuideTest {

    @Test
    void queryAndUpdateWork() {
        SegmentTreeGuide.SegmentTree tree = new SegmentTreeGuide.SegmentTree(new int[] {2, 1, 5, 3, 4});
        assertEquals(9, tree.query(1, 3));
        tree.update(2, 10);
        assertEquals(14, tree.query(1, 3));
    }
}