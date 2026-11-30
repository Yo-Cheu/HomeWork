package com.hstn.exercise1;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Set<Student> students = new LinkedHashSet<>();

        students.add(new Student(
                "Vladislav", "QA-56", 1,
                Map.of("Java", 5, "SQL", 4, "Testing", 5)
        ));

        students.add(new Student(
                "Kostya", "QA-56", 1,
                Map.of("Java", 2, "SQL", 3, "Testing", 2)
        ));

        students.add(new Student(
                "Masha", "QA-56", 2,
                Map.of("Java", 4, "SQL", 4, "Testing", 5)
        ));

        students.add(new Student(
                "Liza", "QA-56", 2,
                Map.of("Java", 2, "SQL", 2, "Testing", 3)
        ));

        students.add(new Student(
                "Petr", "QA-56", 3,
                Map.of("Java", 5, "SQL", 5, "Testing", 4)
        ));


        removeStudents(students);

        promoteStudents(students);

        System.out.println("\nПосле перевода на следующий курс:");
        printAllStudents(students);

        // Выбор студентов какого курса вывести на экран
        System.out.println("\nСтуденты второго курса:");
        printStudents(students, 2);
    }

    public static void removeStudents(Set<Student> students) {

        students.removeIf(student -> student.getAverageGrade() < 3);
    }

    public static void promoteStudents(Set<Student> students) {

        for (Student student : students) {

            if (student.getAverageGrade() >= 3) {
                student.setCourse(student.getCourse() + 1);
            }
        }
    }

    public static void printStudents(Set<Student> students, int course) {

        for (Student student : students) {

            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }

    public static void printAllStudents(Set<Student> students) {

        for (Student student : students) {

            System.out.println(
                    "Имя: " + student.getName() +
                            ", группа: " + student.getGroup() +
                            ", курс: " + student.getCourse() +
                            ", средний балл: " + student.getAverageGrade()
            );
        }
    }
}
