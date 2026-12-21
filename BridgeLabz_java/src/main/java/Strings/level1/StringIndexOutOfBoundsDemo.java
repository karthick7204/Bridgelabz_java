package main.java.JavaStrings.Level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: StringIndexOutOfBoundsDemo
 *
 * Explanation:
 * Reads a string from the user, demonstrates accessing an out-of-range index
 * with charAt(), and shows catching RuntimeException with try-catch.
 */
import java.util.Scanner;

public class StringIndexOutOfBoundsDemo {
    // Generate StringIndexOutOfBoundsException
    public static void generateException(String text) {
        // Accessing index equal to length is guaranteed to be out of bounds
        System.out.println(text.charAt(text.length()));
    }

    // Handle StringIndexOutOfBoundsException with try-catch
    public static void handleException(String text) {
        try {
            System.out.println(text.charAt(text.length()));
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user for text
        System.out.print("Enter text: ");
        String text = input.next();

        // Uncomment generateException(text) to see the abrupt runtime failure
        // generateException(text);

        handleException(text);

        // Close the Scanner to release the input stream
        input.close();
    }
}
