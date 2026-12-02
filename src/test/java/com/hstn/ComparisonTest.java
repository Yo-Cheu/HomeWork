
package com.hstn;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class ComparisonTest {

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

            Comparison.main(new String[]{});

            return testOut.toString();

        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

    @Test
    public void testFirstNumberIsSmaller() {
        String result = runProgram("5\n10\n");

        assertTrue(result.contains("Первое число меньше!"));
    }

    @Test
    public void testFirstNumberIsGreater() {
        String result = runProgram("10\n5\n");

        assertTrue(result.contains("Первое число больше!"));
    }

    @Test
    public void testNumbersAreEqual() {
        String result = runProgram("5\n5\n");

        assertTrue(result.contains("Числа равны!"));
    }
}
