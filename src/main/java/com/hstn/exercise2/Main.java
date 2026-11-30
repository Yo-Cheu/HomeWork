package com.hstn.exercise2;

import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Set<Directory> directory = new LinkedHashSet<>();

        directory.add(new Directory("Vladislav", "Pechkin", "+375291231231"));
        directory.add(new Directory("Kostya", "Pechkin", "+375297777777"));
        directory.add(new Directory("Masha", "Malevich", "+375257828555"));
        directory.add(new Directory("Liza", "Popova", "+375335533555"));
        directory.add(new Directory("Petr", "Ilich", "+375294254657"));

        System.out.println("Введите Фамилию:");
        String familia = scanner.nextLine().trim();

        boolean found = false;

        for (Directory entry : directory) {
            if (entry.getLastName().equalsIgnoreCase(familia)) {
                System.out.println(entry.getName() + " " + entry.getLastName() + " " + entry.getNumber());
                found = true;
            }
        }

        if (!found) {
            System.out.println("Записи с фамилией " + familia + " не найдены.");
        }

        scanner.close();
    }
}