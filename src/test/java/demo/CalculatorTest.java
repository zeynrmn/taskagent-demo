package demo;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {
    @Test
    void average() {
        assertEquals(3, Calculator.average(new int[]{2, 4}));
    }
}
