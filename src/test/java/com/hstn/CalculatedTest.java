package com.hstn;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatedTest {

    private final Calculated calculated = new Calculated();

    @Test
    public void testAddition() {
        assertEquals(15, calculated.calculate(10, 5, "+"));
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, calculated.calculate(10, 5, "-"));
    }

    @Test
    public void testMultiplication() {
        assertEquals(50, calculated.calculate(10, 5, "*"));
    }

    @Test
    public void testDivision() {
        assertEquals(2, calculated.calculate(10, 5, "/"));
    }

    @Test
    public void testDivisionByZero() {
        ArithmeticException exception = assertThrows(
                ArithmeticException.class,
                () -> calculated.calculate(10, 0, "/")
        );

        assertEquals("Деление на ноль", exception.getMessage());
    }

    @Test
    public void testInvalidOperation() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculated.calculate(10, 5, "%")
        );

        assertEquals("Неизвестная операция", exception.getMessage());
    }
}