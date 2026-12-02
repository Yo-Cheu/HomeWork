
package com.hstn;

import org.testng.Assert;
import org.testng.annotations.Test;

public class CalculatedTest {

    @Test
    public void testAddition() {
        Assert.assertEquals(Calculated.calculate(10, 5, "+"), 15);
    }

    @Test
    public void testSubtraction() {
        Assert.assertEquals(Calculated.calculate(10, 5, "-"), 5);
    }

    @Test
    public void testMultiplication() {
        Assert.assertEquals(Calculated.calculate(10, 5, "*"), 50);
    }

    @Test
    public void testDivision() {
        Assert.assertEquals(Calculated.calculate(10, 5, "/"), 2);
    }

    @Test
    public void testDivisionByZero() {
        Assert.assertThrows(
                ArithmeticException.class,
                () -> Calculated.calculate(10, 0, "/")
        );
    }

    @Test
    public void testUnknownOperation() {
        Assert.assertThrows(
                IllegalArgumentException.class,
                () -> Calculated.calculate(10, 5, "%")
        );
    }
}
