package com.javainternship;

public class JavaRobotPattern {
    public static void main(String[] args) {

        // =========================
        // PART 1: ROBOT HEAD
        // =========================

        System.out.println("      +--------+");
        System.out.println("      |  O  O  |");
        System.out.println("      |   ^    |");
        System.out.println("      |  ---   |");
        System.out.println("      +--------+");


        // =========================
        // PART 2: ROBOT BODY
        // =========================

        int rows = 5;

        // Outer loop controls ROWS
        for (int i = 1; i <= rows; i++) {

            // Inner loop prints stars in each row
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }


        // =========================
        // PART 3: ROBOT MESSAGE
        // =========================

        System.out.println("\nRobot says:");
        System.out.println("I am learning Java! 🤖");


        // =========================
        // PART 4: DIAMOND POWER
        // =========================

        System.out.println("\nRobot Power Activated!");

        int n = 5;

        // Upper half of diamond
        for (int i = 1; i <= n; i++) {

            // Print spaces
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }

            // Print stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        // Lower half of diamond
        for (int i = n - 1; i >= 1; i--) {

            // Print spaces
            for (int j = n; j > i; j--) {
                System.out.print(" ");
            }

            // Print stars
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }

            System.out.println();
        }

        System.out.println("\n🤖 Robot completed Java Pattern Training!");
    }
}
