
package com.hstn;

import java.util.Scanner;

public class Calculated {

    public static int calculate(int num_First, int num_Second, String opt) {

        switch (opt) {
            case "+":
                return num_First + num_Second;

            case "-":
                return num_First - num_Second;

            case "/":
                if (num_Second == 0) {
                    throw new ArithmeticException("Деление на ноль");
                }
                return num_First / num_Second;

            case "*":
                return num_First * num_Second;

            default:
                throw new IllegalArgumentException("Неизвестная операция");
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите первое число");
        int num_First = scanner.nextInt();

        System.out.println("Введите второе число");
        int num_Second = scanner.nextInt();

        System.out.println("Введите операцию");
        String opt = scanner.next();

        try {
            int res = calculate(num_First, num_Second, opt);
            System.out.println("Результат: " + res);
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
