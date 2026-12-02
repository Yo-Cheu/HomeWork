
package com.hstn;

import java.util.Scanner;

public class Triangle {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите длину первой стороны треугольника: ");
        double number1 = scanner.nextDouble();

        System.out.print("Введите длину второй стороны треугольника: ");
        double number2 = scanner.nextDouble();

        System.out.print("Введите длину третьей стороны треугольника: ");
        double number3 = scanner.nextDouble();

        double S = 0;

        if (number1 <= 0 || number2 <= 0 || number3 <= 0) {
            System.out.println("Стороны должны быть больше нуля.");

        } else if (number1 + number2 <= number3
                || number1 + number3 <= number2
                || number2 + number3 <= number1) {

            System.out.println("Такого треугольника не существует.");

        } else {
            double P = (number1 + number2 + number3) / 2.0;

            S = Math.sqrt(P * (P - number1)
                    * (P - number2) * (P - number3));

            System.out.println("Площадь треугольника: " + S);
        }
    }
}
