package org.example;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        System.out.println("✨ Welcome to the Cool Java Show! ✨\n");

        // Random greeting messages
        String[] greetings = {"Hello, world!", "Hi there!", "Greetings, traveler!", "Yo!", "Salutations!"};
        Random rand = new Random();

        // Pick a random greeting
        String greeting = greetings[rand.nextInt(greetings.length)];
        System.out.println(greeting + "\n");

        // Count down with a twist
        for (int i = 5; i >= 1; i--) {
            System.out.println("🚀 Launching in " + i + "...");
            try {
                Thread.sleep(500); // Pause for half a second
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("\n🎉 Blast off! Welcome to Java fun! 🎉");

        // Display some random numbers
        System.out.println("\nHere are 5 random numbers for you:");
        for (int i = 0; i < 5; i++) {
            int number = rand.nextInt(100); // 0-99
            System.out.println("⭐ " + number);
        }
    }
}
