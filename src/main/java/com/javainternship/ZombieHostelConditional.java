package com.javainternship;
import java.util.*;

import java.util.Scanner;

public class ZombieHostelConditional {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int energy = 70;
        int courage = 60;
        boolean hasKey = true;
        boolean zombieAwake = false;

        System.out.println("🧟 ZOMBIE HOSTEL ESCAPE 🧟");
        System.out.println("--------------------------");

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.println("\nHello " + name + "!");
        System.out.println("A zombie is sleeping outside your room...");

        // && = Logical AND
        // BOTH conditions must be true.
        if (energy > 50 && courage > 50) {
            System.out.println("You have enough energy AND courage. Run!");
        }

        // || = Logical OR
        // AT LEAST ONE condition must be true.
        if (hasKey || courage > 80) {
            System.out.println("You have a way to escape!");
        }

        // & = AND
        // With boolean values, both sides are evaluated.
        if (hasKey & !zombieAwake) {
            System.out.println("You quietly unlocked the door.");
        }

        // | = OR
        // With boolean values, both sides are evaluated.
        if (zombieAwake | energy < 30) {
            System.out.println("WARNING: Something is wrong!");
        } else {
            System.out.println("The zombie is still sleeping...");
        }

        System.out.println("\nYou find three doors:");
        System.out.println("1. Kitchen 🍕");
        System.out.println("2. Main Gate 🚪");
        System.out.println("3. Zombie Room 🧟");

        System.out.print("Choose a door: ");
        int choice = sc.nextInt();

        // if-else-if = multiple conditions
        if (choice == 1) {

            System.out.println("\nYou entered the kitchen.");
            System.out.println("You found PIZZA! 🍕");
            energy += 20;

        } else if (choice == 2) {

            System.out.println("\nYou reached the main gate.");

            // && = both conditions must be true
            if (hasKey && energy > 40) {
                System.out.println("You escaped! 🎉");
                System.out.println("Final energy: " + energy);
            } else {
                System.out.println("The gate is locked!");
            }

        } else if (choice == 3) {

            System.out.println("\nWHY WOULD YOU ENTER THE ZOMBIE ROOM?!");

            zombieAwake = true;

            // || = only one condition needs to be true
            if (zombieAwake || courage < 20) {
                System.out.println("THE ZOMBIE WOKE UP! 🧟");
                System.out.println("RUN!!!");
            }

        } else {

            System.out.println("\nInvalid choice.");
            System.out.println("The zombie is judging you. 🧟");

        }

        System.out.println("\nGAME OVER");
    }

}
