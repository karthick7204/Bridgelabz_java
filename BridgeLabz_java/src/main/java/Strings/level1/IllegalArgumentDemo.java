package main.java.JavaStrings.Level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: IllegalArgumentDemo
 *
 * Explanation:
 * Demonstrates StringIndexOutOfBoundsException/IllegalArgumentException-style
 * invalid substring bounds (start > end) and catching both specific and
 * generic RuntimeException handlers.
 */
import java.util.Scanner;

public class IllegalArgumentDemo {
    // Generate exception by passing start > end to substring()
    public static void generateException(String text) {
        System.out.println(text.substring(4, 1));
    }

    // Handle invalid substring bounds using try-catch
    public static void handleException(String text) {
        try {
            System.out.println(text.substring(4, 1));
        } catch (IllegalArgumentException e) {
            System.out.println("Caught IllegalArgumentException: " + e);
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user for text
        System.out.print("Enter text: ");
        String text = input.next();

        // Uncomment generateException(text) to observe the uncaught exception
        // generateException(text);

        handleException(text);

        // Close the Scanner to release the input stream
        input.close();
    }
}
