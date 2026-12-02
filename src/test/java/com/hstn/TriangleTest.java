package com.hstn;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TriangleTest {

    @Test
    public void testEquilateralTriangle() {
        double result = Triangle.calculateArea(2, 2, 2);

        Assert.assertEquals(result, Math.sqrt(3), 0.0001);
    }

    @Test
    public void testRightTriangle() {
        double result = Triangle.calculateArea(3, 4, 5);

        Assert.assertEquals(result, 6.0, 0.0001);
    }

    @Test
    public void testInvalidZeroSide() {
        Assert.assertThrows(
                IllegalArgumentException.class,
                () -> Triangle.calculateArea(0, 4, 5)
        );
    }

    @Test
    public void testInvalidNegativeSide() {
        Assert.assertThrows(
                IllegalArgumentException.class,
                () -> Triangle.calculateArea(-3, 4, 5)
        );
    }

    @Test
    public void testTriangleDoesNotExist() {
        Assert.assertThrows(
                IllegalArgumentException.class,
                () -> Triangle.calculateArea(1, 2, 10)
        );
    }
}