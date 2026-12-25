package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StatsTest {

    @Test
    void testAverage() {
        assertEquals(2.0, Stats.average(new int[]{1, 2, 3}), 0.0001);
        assertEquals(2.5, Stats.average(new int[]{2, 3}), 0.0001);
    }

    @Test
    void testAverageEdgeCases() {
        assertThrows(IllegalArgumentException.class, () -> Stats.average(null));
        assertThrows(IllegalArgumentException.class, () -> Stats.average(new int[]{}));
    }
}
