package com.hstn;

import java.util.Scanner;

public class Calculated {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите первое число");
        int num_First = scanner.nextInt();

        System.out.println("Введите Второе число");
        int num_Second = scanner.nextInt();

        System.out.println("Введи операцию");
        String opt = scanner.next();

        int res;

        switch (opt) {
            case "+":
                res = num_First + num_Second;
                System.out.println("Результат:" + res);
                break;

            case "-":
                res = num_First - num_Second;
                System.out.println("Результат:" + res);
                break;

            case "/":
                if (num_Second == 0) {
                    System.out.println("Error");
                } else {
                    res = num_First / num_Second;
                    System.out.println("Результат:" + res);
                }
                break;

            case "*":
                res = num_First * num_Second;
                System.out.println("Результат:" + res);
                break;

            default:
                System.out.println("Вы ввели что-то не то");
        }
    }
}