package com.hstn;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ComparisonTest {

    private final Comparison comparison = new Comparison();

    @Test
    public void testFirstNumberIsSmaller() {
        assertEquals(
                "Первое число меньше!",
                comparison.compare(5, 10)
        );
    }

    @Test
    public void testFirstNumberIsGreater() {
        assertEquals(
                "Первое число больше!",
                comparison.compare(10, 5)
        );
    }

    @Test
    public void testNumbersAreEqual() {
        assertEquals(
                "Числа равны!",
                comparison.compare(5, 5)
        );
    }
}