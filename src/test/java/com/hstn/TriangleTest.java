package com.hstn;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TriangleTest {

    private final Triangle triangle = new Triangle();

    @Test
    public void testRightTriangle() {
        assertEquals(6.0, triangle.calculateArea(3, 4, 5), 0.001);
    }

    @Test
    public void testEquilateralTriangle() {
        assertEquals(
                1.732,
                triangle.calculateArea(2, 2, 2),
                0.001
        );
    }

    @Test
    public void testImpossibleTriangle() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> triangle.calculateArea(1, 2, 10)
        );

        assertEquals(
                "Такого треугольника не существует.",
                exception.getMessage()
        );
    }

    @Test
    public void testZeroSide() {
        assertThrows(
                IllegalArgumentException.class,
                () -> triangle.calculateArea(0, 4, 5)
        );
    }

    @Test
    public void testNegativeSide() {
        assertThrows(
                IllegalArgumentException.class,
                () -> triangle.calculateArea(-3, 4, 5)
        );
    }
}