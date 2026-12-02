package com.hstn;

import java.util.Scanner;

public class Factorial {

    public static long calculateFactorial(int number) {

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

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите число: ");
        int number = scanner.nextInt();

        try {
            long factorial = calculateFactorial(number);
            System.out.println("Факториал числа " + number + " = " + factorial);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}