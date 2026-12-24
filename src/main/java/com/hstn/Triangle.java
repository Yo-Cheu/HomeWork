package com.hstn;

public class Triangle {

    public double calculateArea(double number1, double number2, double number3) {
        if (number1 <= 0 || number2 <= 0 || number3 <= 0) {
            throw new IllegalArgumentException(
                    "Стороны должны быть больше нуля."
            );
        }

        if (number1 + number2 <= number3
                || number1 + number3 <= number2
                || number2 + number3 <= number1) {
            throw new IllegalArgumentException(
                    "Такого треугольника не существует."
            );
        }

        double p = (number1 + number2 + number3) / 2.0;

        return Math.sqrt(
                p * (p - number1) * (p - number2) * (p - number3)
        );
    }
}