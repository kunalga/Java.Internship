package com.javainternship;

public class TypeCasting {
    public static void main(String[] args) {

        // Widening
        int a = 10;
        double b = a;

        // Narrowing
        double x = 10.99;
        int y = (int) x;

        // char to int
        char ch = 'A';
        int n = ch;

        System.out.println("Widening: " + b);
        System.out.println("Narrowing: " + y);
        System.out.println("Char to int: " + n);
    }
}