
package com.hstn;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class FactorialTest {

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

            Factorial.main(new String[]{});

            return testOut.toString();

        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

    @Test
    public void testPositiveNumber() {
        String result = runProgram("5\n");

        assertTrue(result.contains("Факториал числа 5 = 120"));
    }

    @Test
    public void testZero() {
        String result = runProgram("0\n");

        assertTrue(result.contains("Факториал числа 0 = 1"));
    }

    @Test
    public void testNegativeNumber() {
        String result = runProgram("-5\n");

        assertTrue(result.contains(
                "Факториал отрицательного числа не определен."));
    }

    @Test
    public void testAnotherPositiveNumber() {
        String result = runProgram("4\n");

        assertTrue(result.contains("Факториал числа 4 = 24"));
    }
}
