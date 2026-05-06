package cache;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LruCacheGuideTest {

    @Test
    void lruCacheEvictsLeastRecentlyUsedEntry() {
        LruCacheGuide.LruCache cache = new LruCacheGuide.LruCache(2);
        cache.put(1, 10);
        cache.put(2, 20);
        assertEquals(10, cache.get(1));

        cache.put(3, 30);
        assertEquals(-1, cache.get(2));
        assertEquals(30, cache.get(3));
    }
}