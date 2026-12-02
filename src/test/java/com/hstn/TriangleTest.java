
package com.hstn;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class TriangleTest {

    private String runProgram(String input) {
        PrintStream originalOut = System.out;
        InputStream originalIn = System.in;

        ByteArrayInputStream testIn =
                new ByteArrayInputStream(input.getBytes());

        ByteArrayOutputStream testOut =
                new ByteArrayOutputStream();

        try {
            System.setIn(testIn);
            System.setOut(new PrintStream(testOut));

            Triangle.main(new String[]{});

            return testOut.toString();

        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

    @Test
    public void testRightTriangle() {
        String result = runProgram("3\n4\n5\n");

        assertTrue(result.contains("Площадь треугольника: 6.0"));
    }

    @Test
    public void testEquilateralTriangle() {
        String result = runProgram("2\n2\n2\n");

        assertTrue(result.contains("Площадь треугольника: 1.732"));
    }

    @Test
    public void testImpossibleTriangle() {
        String result = runProgram("1\n2\n10\n");

        assertTrue(result.contains("Такого треугольника не существует."));
    }

    @Test
    public void testZeroSide() {
        String result = runProgram("0\n4\n5\n");

        assertTrue(result.contains("Стороны должны быть больше нуля."));
    }

    @Test
    public void testNegativeSide() {
        String result = runProgram("-3\n4\n5\n");

        assertTrue(result.contains("Стороны должны быть больше нуля."));
    }
}
