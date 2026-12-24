package com.hstn;

public class Comparison {

    public String compare(int numFirst, int numSecond) {
        if (numFirst < numSecond) {
            return "Первое число меньше!";
        } else if (numFirst > numSecond) {
            return "Первое число больше!";
        } else {
            return "Числа равны!";
        }
    }
}