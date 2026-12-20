package com.hstn;

public class Factorial {

    public long calculate(int number) {
        if (number < 0) {
            throw new IllegalArgumentException(
                    "Факториал отрицательного числа не определен."
            );
        }

        long factorial = 1;

        for (int i = 1; i <= number; i++) {
            factorial *= i;
        }

        return factorial;
    }
}