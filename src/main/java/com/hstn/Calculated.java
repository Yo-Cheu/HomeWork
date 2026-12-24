package com.hstn;

public class Calculated {

    public int calculate(int numFirst, int numSecond, String operation) {
        switch (operation) {
            case "+":
                return numFirst + numSecond;

            case "-":
                return numFirst - numSecond;

            case "*":
                return numFirst * numSecond;

            case "/":
                if (numSecond == 0) {
                    throw new ArithmeticException("Деление на ноль");
                }
                return numFirst / numSecond;

            default:
                throw new IllegalArgumentException("Неизвестная операция");
        }
    }
}