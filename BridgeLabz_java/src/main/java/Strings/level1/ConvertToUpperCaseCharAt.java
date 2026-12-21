package main.java.JavaStrings.Level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: ConvertToUpperCaseCharAt
 *
 * Explanation:
 * Reads a full line of text, converts lowercase ASCII letters to uppercase
 * using charAt() and the 32-point ASCII offset, compares against
 * String.toUpperCase() via charAt(), prints the result, and closes Scanner.
 */
import java.util.Scanner;

public class ConvertToUpperCaseCharAt {
    // Convert lowercase ASCII characters ('a'-'z') to uppercase ('A'-'Z')
    public static String toUpperCaseManual(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                // ASCII difference between lowercase and uppercase is 32
                result.append((char) (ch - 32));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }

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

        // Read full line of text
        System.out.print("Enter text: ");
        String text = input.nextLine();

        // Convert manually and compare with built-in toUpperCase()
        String manualUpper = toUpperCaseManual(text);
        String builtInUpper = text.toUpperCase();
        boolean isEqual = compareUsingCharAt(manualUpper, builtInUpper);

        // Display results
        System.out.println("Manual uppercase:   " + manualUpper);
        System.out.println("Built-in uppercase: " + builtInUpper);
        System.out.println("Strings match:      " + isEqual);

        // Close the Scanner to release the input stream
        input.close();
    }
}
