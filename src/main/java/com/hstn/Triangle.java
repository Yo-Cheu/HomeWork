package com.hstn;

import java.util.Scanner;

public class Triangle {

    public static double calculateArea(double number1, double number2, double number3) {

        if (number1 <= 0 || number2 <= 0 || number3 <= 0) {
            throw new IllegalArgumentException("Стороны должны быть больше нуля.");
        }

        if (number1 + number2 <= number3
                || number1 + number3 <= number2
                || number2 + number3 <= number1) {
            throw new IllegalArgumentException("Такого треугольника не существует.");
        }

        double P = (number1 + number2 + number3) / 2.0;

        return Math.sqrt(P * (P - number1)
                * (P - number2) * (P - number3));
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите длину первой стороны треугольника: ");
        double number1 = scanner.nextDouble();

        System.out.print("Введите длину второй стороны треугольника: ");
        double number2 = scanner.nextDouble();

        System.out.print("Введите длину третьей стороны треугольника: ");
        double number3 = scanner.nextDouble();

        try {
            double S = calculateArea(number1, number2, number3);
            System.out.println("Площадь треугольника: " + S);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}