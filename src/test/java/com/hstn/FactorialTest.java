package com.hstn;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FactorialTest {

    private final Factorial factorial = new Factorial();

    @Test
    public void testPositiveNumber() {
        assertEquals(120, factorial.calculate(5));
    }

    @Test
    public void testZero() {
        assertEquals(1, factorial.calculate(0));
    }

    @Test
    public void testNegativeNumber() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> factorial.calculate(-5)
        );

        assertEquals(
                "Факториал отрицательного числа не определен.",
                exception.getMessage()
        );
    }

    @Test
    public void testAnotherPositiveNumber() {
        assertEquals(24, factorial.calculate(4));
    }
}