package com.javainternship;

import java.util.Scanner;

public class Superhero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("🦸 Choose Your Superpower!");
        System.out.println("1. Fly");
        System.out.println("2. Super Strength");
        System.out.println("3. Become Invisible");
        System.out.println("4. Teleport");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("🚀 You can FLY! The sky is yours!");
                break;

            case 2:
                System.out.println("💪 You are SUPER STRONG!");
                break;

            case 3:
                System.out.println("👻 You can become INVISIBLE!");
                break;

            case 4:
                System.out.println("⚡ You can TELEPORT anywhere!");
                break;

            default:
                System.out.println("❌ Invalid choice. Even superheroes need to choose!");
        }

        sc.close();
    }
}