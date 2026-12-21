package main.java.JavaStrings.Level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: NullPointerDemo
 *
 * Explanation:
 * Demonstrates triggering a NullPointerException on a null String reference
 * and handling the RuntimeException safely inside a try-catch block.
 */
public class NullPointerDemo {
    // Generate NullPointerException by calling a String method on null
    public static void generateException() {
        String text = null;
        // Calling length() on null throws NullPointerException
        System.out.println(text.length());
    }

    // Demonstrate handling NullPointerException with try-catch
    public static void handleException() {
        String text = null;
        try {
            System.out.println(text.length());
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e);
        }
    }

    public static void main(String[] args) {
        // First call handles it so the program doesn't abort before the second demo;
        // uncomment generateException() below to observe the uncaught crash directly.
        // generateException();

        handleException();
    }
}
