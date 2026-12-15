package com.hstn.exercise1;

import java.util.Iterator;
import java.util.Set;

public class StudentService {

    // Удаляем студентов
    public static void removeStudents(Set<Student> students) {
        Iterator<Student> iterator = students.iterator();

        while (iterator.hasNext()) {
            Student student = iterator.next();

            if (student.getAverageGrade() < 3) {
                iterator.remove();
            }
        }
    }

    // Переводим студентов на следующий курс
    public static void transferStudents(Set<Student> students) {
        for (Student student : students) {
            if (student.getAverageGrade() >= 3) {
                student.nextCourse();
            }
        }
    }

    // Выводим имена студентов указанного курса
    public static void printStudents(Set<Student> students, int course) {
        for (Student student : students) {
            if (student.getCourse() == course) {
                System.out.println(student.getName());
            }
        }
    }
}