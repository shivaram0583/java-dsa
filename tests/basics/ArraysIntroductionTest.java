package basics;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ArraysIntroductionTest {

    @Test
    void sumAddsAllValues() {
        assertEquals(10, ArraysIntroduction.sum(new int[] {1, 2, 3, 4}));
    }
}