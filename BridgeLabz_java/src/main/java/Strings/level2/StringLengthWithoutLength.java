package main.java.JavaStrings.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: StringLengthWithoutLength
 *
 * Explanation:
 * Reads a string using Scanner.next(), calculates its length inside an
 * infinite loop until charAt() throws StringIndexOutOfBoundsException,
 * compares with String.length(), prints both values, and closes Scanner.
 */
import java.util.Scanner;

public class StringLengthWithoutLength {
    // Method to find string length without calling String.length()
    public static int findLength(String text) {
        int count = 0;
        // Loop indefinitely until charAt() hits the end of the string
        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                return count;
            }
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read single word input
        System.out.print("Enter text: ");
        String text = input.next();

        // Compute length with user-defined method and built-in length()
        int customLength = findLength(text);
        int builtInLength = text.length();

        // Display both results
        System.out.println("Length without length(): " + customLength);
        System.out.println("Built-in length():       " + builtInLength);

        // Close Scanner to release input stream
        input.close();
    }
}
