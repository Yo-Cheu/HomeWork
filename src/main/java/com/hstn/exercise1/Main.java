package com.hstn.exercise1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Set<Student> students = new HashSet<>();

        students.add(new Student(
                "Александр", "Группа 1", 1,
                Arrays.asList(4, 5, 3, 4)
        ));

        students.add(new Student(
                "Иван", "Группа 1", 1,
                Arrays.asList(2, 2, 3, 2)
        ));

        students.add(new Student(
                "Мария", "Группа 2", 2,
                Arrays.asList(5, 5, 4, 5)
        ));

        students.add(new Student(
                "Елена", "Группа 2", 2,
                Arrays.asList(3, 3, 3, 3)
        ));

        StudentService.removeStudents(students);

        StudentService.transferStudents(students);

        System.out.println("Студенты второго курса:");
        StudentService.printStudents(students, 2);
    }
}