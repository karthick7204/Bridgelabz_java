package main.java.JavaStrings.Level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: NumberFormatDemo
 *
 * Explanation:
 * Reads a string and demonstrates Integer.parseInt() throwing
 * NumberFormatException on non-numeric input, plus handling it via try-catch.
 */
import java.util.Scanner;

public class NumberFormatDemo {
    // Generate NumberFormatException when text is not a valid integer
    public static void generateException(String text) {
        int value = Integer.parseInt(text);
        System.out.println("Parsed number: " + value);
    }

    // Handle NumberFormatException and generic RuntimeException
    public static void handleException(String text) {
        try {
            int value = Integer.parseInt(text);
            System.out.println("Parsed number: " + value);
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: " + e);
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read text (enter non-numeric text like "abc" to trigger the exception)
        System.out.print("Enter text to parse as integer: ");
        String text = input.next();

        // Uncomment generateException(text) to observe the uncaught crash
        // generateException(text);

        handleException(text);

        // Close the Scanner to release the input stream
        input.close();
    }
}
