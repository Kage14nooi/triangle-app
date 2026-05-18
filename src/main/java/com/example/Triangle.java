package com.example;

public class Triangle {

    public static String classify(int a, int b, int c) {
        if (a <= 0 || b <= 0 || c <= 0)
            return "INVALIDE";
        if (a + b <= c || a + c <= b || b + c <= a)
            return "INVALIDE";
        if (a == b && b == c)
            return "EQUILATERAL";
        if (a == b || b == c || a == c)
            return "ISOCELE";
        return "SCALENE";
    }

    public static void main(String[] args) {
        System.out.println("Triangle(3,3,3) = " + classify(3, 3, 3));
        System.out.println("Triangle(3,3,5) = " + classify(3, 3, 5));
        System.out.println("Triangle(3,4,5) = " + classify(3, 4, 5));
    }
}