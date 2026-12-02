package com.hstn;

import java.util.Scanner;

public class Comparison {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите первое число");
        int num_First = scanner.nextInt();

        System.out.println("Введите Второе число");
        int num_Second = scanner.nextInt();

        if (num_First < num_Second) {
            System.out.println("Первое число меньше!");
        } else if (num_First > num_Second) {
            System.out.println("Первое число больше!");
        } else {
            System.out.println("Числа равны!");
        }
    }
}