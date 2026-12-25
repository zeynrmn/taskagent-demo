package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StatsTest {

    @Test
    void testAverageValid() {
        int[] values = {1, 2, 3, 4, 5};
        assertEquals(3.0, Stats.average(values), 0.0001);
    }

    @Test
    void testAverageDoubleResult() {
        int[] values = {1, 2};
        assertEquals(1.5, Stats.average(values), 0.0001);
    }

    @Test
    void testAverageNullOrEmpty() {
        assertThrows(IllegalArgumentException.class, () -> Stats.average(null));
        assertThrows(IllegalArgumentException.class, () -> Stats.average(new int[0]));
    }
}
