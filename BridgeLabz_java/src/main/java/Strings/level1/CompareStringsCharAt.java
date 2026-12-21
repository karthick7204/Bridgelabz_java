package main.java.JavaStrings.Level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: CompareStringsCharAt
 *
 * Explanation:
 * Reads two strings using Scanner.next(), compares them character by character
 * via charAt() in a static method, verifies equality against String.equals(),
 * prints both outcomes, and closes the Scanner stream.
 */
import java.util.Scanner;

public class CompareStringsCharAt {
    // Compare two strings character by character using charAt()
    public static boolean compareUsingCharAt(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read two string tokens from the user
        System.out.print("Enter first string: ");
        String first = input.next();

        System.out.print("Enter second string: ");
        String second = input.next();

        // Compare via user-defined charAt() method and built-in equals()
        boolean charAtResult = compareUsingCharAt(first, second);
        boolean builtInResult = first.equals(second);

        // Display both comparison results and whether they match
        System.out.println("charAt() comparison result: " + charAtResult);
        System.out.println("equals() comparison result: " + builtInResult);
        System.out.println("Results match: " + (charAtResult == builtInResult));

        // Close the Scanner to release the input stream
        input.close();
    }
}
