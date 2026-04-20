package com.pluralsight;

import java.util.Scanner;

public class famousquotes {
    public static void main(String[] args) {
// so to me a try catch statement is pretty much another type of if else statement.
        String[] quotes = {
                "The only way to do great work is to love what you do. - Steve Jobs",
                "In the middle of every difficulty lies opportunity. - Albert Einstein",
                "It does not matter how slowly you go as long as you do not stop. - Confucius",
                "Life is what happens when you're busy making other plans. - John Lennon",
                "The future belongs to those who believe in the beauty of their dreams. - Eleanor Roosevelt",
                "It is during our darkest moments that we must focus to see the light. - Aristotle",
                "Spread love everywhere you go. - Mother Teresa",
                "When you reach the end of your rope, tie a knot in it and hang on. - Franklin D. Roosevelt",
                "Always remember that you are absolutely unique, just like everyone else. - Margaret Mead",
                "Do not go where the path may lead, go instead where there is no path and leave a trail. - Ralph Waldo Emerson"
        };

        Scanner scanner = new Scanner(System.in);
        String another = "yes";

        System.out.println("Welcome to Famous Quotes!");

        while (another.equalsIgnoreCase("yes") || another.equalsIgnoreCase("y")) {

            System.out.print("\nSelect a number between 1 and 10: ");

            try {
                int choice = scanner.nextInt();
                System.out.println("\nQuote #" + choice + ":");
                System.out.println(quotes[choice - 1]);

            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: Please enter a number between 1 and 10.");

            } catch (Exception e) {
                System.out.println("Error: Invalid input. Please enter a whole number.");
                scanner.next();

            }

            System.out.print("\nWould you like to see another quote? (yes/no): ");
            another = scanner.next();
        }

        System.out.println("\nThanks for using Famous Quotes. Goodbye!");
        scanner.close();
    }
}