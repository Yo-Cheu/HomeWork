
package com.hstn;

import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class CalculatedTest {

    private String runProgram(String input) {
        PrintStream originalOut = System.out;
        java.io.InputStream originalIn = System.in;

        ByteArrayInputStream testIn =
                new ByteArrayInputStream(input.getBytes());

        ByteArrayOutputStream testOut =
                new ByteArrayOutputStream();

        try {
            System.setIn(testIn);
            System.setOut(new PrintStream(testOut));

            Calculated.main(new String[]{});

            return testOut.toString();

        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }

    @Test
    public void testAddition() {
        String result = runProgram("10\n5\n+\n");
        assertTrue(result.contains("Результат:15"));
    }

    @Test
    public void testSubtraction() {
        String result = runProgram("10\n5\n-\n");
        assertTrue(result.contains("Результат:5"));
    }

    @Test
    public void testMultiplication() {
        String result = runProgram("10\n5\n*\n");
        assertTrue(result.contains("Результат:50"));
    }

    @Test
    public void testDivision() {
        String result = runProgram("10\n5\n/\n");
        assertTrue(result.contains("Результат:2"));
    }

    @Test
    public void testDivisionByZero() {
        String result = runProgram("10\n0\n/\n");
        assertTrue(result.contains("Error"));
    }

    @Test
    public void testInvalidOperation() {
        String result = runProgram("10\n5\n%\n");
        assertTrue(result.contains("Вы ввели что-то не то"));
    }
}
