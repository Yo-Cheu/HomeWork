
package com.hstn;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FactorialTest {

    @Test
    public void testFactorialOfZero() {
        Assert.assertEquals(Factorial.calculateFactorial(0), 1L);
    }

    @Test
    public void testFactorialOfOne() {
        Assert.assertEquals(Factorial.calculateFactorial(1), 1L);
    }

    @Test
    public void testFactorialOfFive() {
        Assert.assertEquals(Factorial.calculateFactorial(5), 120L);
    }

    @Test
    public void testFactorialOfTen() {
        Assert.assertEquals(Factorial.calculateFactorial(10), 3628800L);
    }

    @Test
    public void testNegativeNumber() {
        Assert.assertThrows(
                IllegalArgumentException.class,
                () -> Factorial.calculateFactorial(-5)
        );
    }
}
