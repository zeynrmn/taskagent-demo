package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorEdgeCasesTest {
    @Test
    void testEmptyArray() {
        assertThrows(IllegalArgumentException.class, () -> Calculator.average(new int[]{}));
    }

    @Test
    void testNullArray() {
        assertThrows(IllegalArgumentException.class, () -> Calculator.average(null));
    }

    @Test
    void testSingleElement() {
        assertEquals(5, Calculator.average(new int[]{5}));
    }
}
