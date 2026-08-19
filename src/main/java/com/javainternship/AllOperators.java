package com.javainternship;

public class AllOperators {

    public static void main(String[] args) {

        // ==========================================
        // 1. ARITHMETIC OPERATORS
        // ==========================================

        int a = 10;
        int b = 3;

        System.out.println("===== ARITHMETIC OPERATORS =====");

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));


        // ==========================================
        // 2. UNARY OPERATORS
        // ==========================================

        System.out.println("\n===== UNARY OPERATORS =====");

        int x = 5;

        System.out.println("+x = " + (+x));
        System.out.println("-x = " + (-x));

        System.out.println("++x = " + (++x));
        System.out.println("x++ = " + (x++));
        System.out.println("After x++ = " + x);

        System.out.println("--x = " + (--x));
        System.out.println("x-- = " + (x--));
        System.out.println("After x-- = " + x);

        boolean flag = true;

        System.out.println("!flag = " + (!flag));

        int number = 5;

        System.out.println("~number = " + (~number));


        // ==========================================
        // 3. ASSIGNMENT OPERATORS
        // ==========================================

        System.out.println("\n===== ASSIGNMENT OPERATORS =====");

        int n = 10;

        System.out.println("n = " + n);

        n += 5;
        System.out.println("n += 5  -> " + n);

        n -= 3;
        System.out.println("n -= 3  -> " + n);

        n *= 2;
        System.out.println("n *= 2  -> " + n);

        n /= 4;
        System.out.println("n /= 4  -> " + n);

        n %= 3;
        System.out.println("n %= 3  -> " + n);


        // ==========================================
        // 4. RELATIONAL OPERATORS
        // ==========================================

        System.out.println("\n===== RELATIONAL OPERATORS =====");

        int p = 10;
        int q = 20;

        System.out.println("p == q : " + (p == q));
        System.out.println("p != q : " + (p != q));
        System.out.println("p > q  : " + (p > q));
        System.out.println("p < q  : " + (p < q));
        System.out.println("p >= q : " + (p >= q));
        System.out.println("p <= q : " + (p <= q));


        // ==========================================
        // 5. LOGICAL OPERATORS
        // ==========================================

        System.out.println("\n===== LOGICAL OPERATORS =====");

        boolean first = true;
        boolean second = false;

        System.out.println("first && second = " + (first && second));
        System.out.println("first || second = " + (first || second));
        System.out.println("!first = " + (!first));


        // ==========================================
        // 6. BITWISE OPERATORS
        // ==========================================

        System.out.println("\n===== BITWISE OPERATORS =====");

        int c = 5;   // Binary: 0101
        int d = 3;   // Binary: 0011

        System.out.println("c & d = " + (c & d));
        System.out.println("c | d = " + (c | d));
        System.out.println("c ^ d = " + (c ^ d));
        System.out.println("~c = " + (~c));


        // ==========================================
        // 7. SHIFT OPERATORS
        // ==========================================

        System.out.println("\n===== SHIFT OPERATORS =====");

        int value = 8;

        System.out.println("value << 1  = " + (value << 1));
        System.out.println("value >> 1  = " + (value >> 1));
        System.out.println("value >>> 1 = " + (value >>> 1));


        // ==========================================
        // 8. COMPOUND BITWISE ASSIGNMENT
        // ==========================================

        System.out.println("\n===== BITWISE ASSIGNMENT OPERATORS =====");

        int y = 5;

        y &= 3;
        System.out.println("y &= 3  -> " + y);

        y = 5;
        y |= 3;
        System.out.println("y |= 3  -> " + y);

        y = 5;
        y ^= 3;
        System.out.println("y ^= 3  -> " + y);


        // ==========================================
        // 9. SHIFT ASSIGNMENT OPERATORS
        // ==========================================

        System.out.println("\n===== SHIFT ASSIGNMENT OPERATORS =====");

        int z = 8;

        z <<= 1;
        System.out.println("z <<= 1  -> " + z);

        z = 8;
        z >>= 1;
        System.out.println("z >>= 1  -> " + z);

        z = 8;
        z >>>= 1;
        System.out.println("z >>>= 1 -> " + z);


        // ==========================================
        // 10. TERNARY OPERATOR
        // ==========================================

        System.out.println("\n===== TERNARY OPERATOR =====");

        int age = 20;

        String result = (age >= 18) ? "Adult" : "Minor";

        System.out.println("Result = " + result);


        // ==========================================
        // 11. instanceof OPERATOR
        // ==========================================

        System.out.println("\n===== instanceof OPERATOR =====");

        String name = "Kunal";

        System.out.println(name instanceof String);


        // ==========================================
        // 12. STRING CONCATENATION
        // ==========================================

        System.out.println("\n===== STRING CONCATENATION =====");

        String firstName = "Kunal";
        String lastName = "Garg";

        System.out.println(firstName + " " + lastName);


        // ==========================================
        // 13. TYPE CASTING
        // ==========================================

        System.out.println("\n===== TYPE CASTING =====");

        double decimal = 10.75;

        int integer = (int) decimal;

        System.out.println("double value = " + decimal);
        System.out.println("int value = " + integer);


        // ==========================================
        // 14. ALL OPERATORS TOGETHER
        // ==========================================

        System.out.println("\n===== COMBINING OPERATORS =====");

        int marks = 75;

        boolean passed = marks >= 40;

        String grade = (marks >= 90) ? "A" :
                (marks >= 75) ? "B" :
                        (marks >= 40) ? "C" : "F";

        System.out.println("Marks  = " + marks);
        System.out.println("Passed = " + passed);
        System.out.println("Grade  = " + grade);
    }
}