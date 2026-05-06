package unionfind;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class UnionFindGuideTest {

    @Test
    void unionFindTracksConnectivity() {
        UnionFindGuide.UnionFind unionFind = new UnionFindGuide.UnionFind(5);
        unionFind.union(0, 1);
        unionFind.union(1, 2);

        assertTrue(unionFind.connected(0, 2));
        assertFalse(unionFind.connected(0, 3));
        unionFind.union(2, 3);
        assertTrue(unionFind.connected(0, 3));
    }
}