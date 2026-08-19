package com.javainternship;
import java.util.Scanner;

public class HauntedJavaDungeonLoops {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int health = 100;
        int coins = 0;

        System.out.println("======================================");
        System.out.println("       HAUNTED JAVA DUNGEON 👻");
        System.out.println("======================================");

        System.out.print("Enter your hero name: ");
        String name = sc.nextLine();

        System.out.println("\nWelcome, " + name + "!");
        System.out.println("You entered a dungeon...");
        System.out.println("Your mission: Find 5 coins and escape!");
        System.out.println();


        // =====================================================
        // 1. FOR LOOP
        // =====================================================
        // Used when we know how many times we want to repeat.

        System.out.println("🔥 TRAINING: FOR LOOP");

        for (int i = 1; i <= 5; i++) {

            System.out.println("Monster " + i + " says: BOOOO!");

        }


        // =====================================================
        // 2. WHILE LOOP
        // =====================================================
        // Runs while the condition is TRUE.

        System.out.println("\n💀 MONSTER ATTACK!");

        int monsterHealth = 30;

        while (monsterHealth > 0) {

            System.out.println("You attack the monster!");

            monsterHealth -= 10;

            System.out.println("Monster health: " + monsterHealth);

        }

        System.out.println("Monster defeated!");


        // =====================================================
        // 3. DO-WHILE LOOP
        // =====================================================
        // Executes AT LEAST ONCE before checking the condition.

        System.out.println("\n🚪 MYSTERIOUS DOOR");

        int choice;

        do {

            System.out.println("\nChoose:");
            System.out.println("1. Open door");
            System.out.println("2. Run away");

            System.out.print("Your choice: ");
            choice = sc.nextInt();

        } while (choice != 1 && choice != 2);


        if (choice == 1) {
            System.out.println("You opened the door...");
            System.out.println("A chicken is staring at you. 🐔");
        } else {
            System.out.println("You ran away...");
            System.out.println("The chicken is faster. 🐔💨");
        }


        // =====================================================
        // 4. NESTED LOOPS
        // =====================================================
        // A loop inside another loop.

        System.out.println("\n🏰 DUNGEON MAP");

        for (int row = 1; row <= 4; row++) {

            for (int column = 1; column <= 6; column++) {

                System.out.print("🧱 ");

            }

            System.out.println();
        }


        // =====================================================
        // 5. BREAK
        // =====================================================
        // Immediately stops the loop.

        System.out.println("\n💰 SEARCHING FOR TREASURE");

        for (int i = 1; i <= 10; i++) {

            System.out.println("Opening treasure box " + i);

            if (i == 5) {

                System.out.println("💰 JACKPOT! You found the treasure!");

                coins += 5;

                break;
            }
        }


        // =====================================================
        // 6. CONTINUE
        // =====================================================
        // Skips the current iteration and moves to the next one.

        System.out.println("\n👻 AVOIDING GHOSTS");

        for (int i = 1; i <= 10; i++) {

            if (i == 5) {

                System.out.println("Ghost detected! 👻");
                System.out.println("Skipping room 5...");

                continue;
            }

            System.out.println("Searching room " + i);

        }


        // =====================================================
        // 7. ENHANCED FOR LOOP
        // =====================================================
        // Used to easily visit every element of an array.

        System.out.println("\n🎒 YOUR INVENTORY");

        String[] items = {
                "Sword",
                "Pizza",
                "Java Book",
                "Coffee",
                "Laptop"
        };

        for (String item : items) {

            System.out.println("You have: " + item);

        }


        // =====================================================
        // 8. NESTED LOOP + PATTERN
        // =====================================================

        System.out.println("\n🔥 MAGIC FIRE PATTERN");

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= i; j++) {

                System.out.print("🔥 ");

            }

            System.out.println();
        }


        // =====================================================
        // 9. MULTIPLE VARIABLES IN FOR LOOP
        // =====================================================

        System.out.println("\n⚔️ FINAL BATTLE");

        for (int left = 1, right = 5;
             left <= 5 && right >= 1;
             left++, right--) {

            System.out.println(
                    "Hero attack: " + left +
                            " | Monster attack: " + right
            );

        }


        // =====================================================
        // FINAL RESULT
        // =====================================================

        System.out.println("\n======================================");
        System.out.println("          DUNGEON RESULT");
        System.out.println("======================================");

        System.out.println("Hero: " + name);
        System.out.println("Health: " + health);
        System.out.println("Coins: " + coins);

        if (coins >= 5) {

            System.out.println("🏆 YOU ESCAPED THE DUNGEON!");
            System.out.println("Java Master Level: UNLOCKED 🔓");

        } else {

            System.out.println("👻 The ghosts caught you!");
            System.out.println("Study loops and try again!");

        }

        sc.close();
    }
}