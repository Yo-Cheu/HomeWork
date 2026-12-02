package com.hstn;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ComparisonTest {

    @Test
    public void testFirstNumberIsSmaller() {
        Assert.assertEquals(
                Comparison.compare(5, 10),
                "Первое число меньше!"
        );
    }

    @Test
    public void testFirstNumberIsGreater() {
        Assert.assertEquals(
                Comparison.compare(15, 10),
                "Первое число больше!"
        );
    }

    @Test
    public void testNumbersAreEqual() {
        Assert.assertEquals(
                Comparison.compare(10, 10),
                "Числа равны!"
        );
    }
}