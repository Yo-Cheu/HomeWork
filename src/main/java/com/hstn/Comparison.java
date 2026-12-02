package com.hstn;

import java.util.Scanner;

public class Comparison {

    public static String compare(int num_First, int num_Second) {

        if (num_First < num_Second) {
            return "Первое число меньше!";
        } else if (num_First > num_Second) {
            return "Первое число больше!";
        } else {
            return "Числа равны!";
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите первое число");
        int num_First = scanner.nextInt();

        System.out.println("Введите второе число");
        int num_Second = scanner.nextInt();

        System.out.println(compare(num_First, num_Second));
    }
}