package demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalcTest {
    @Test
    void addsTwoNumbers() {
        assertEquals(5, new Calc().add(2, 3));
    }

    @Test
    void multiplyIsWrongOnPurpose() {
        assertEquals(7, new Calc().multiply(2, 3));
    }
}
