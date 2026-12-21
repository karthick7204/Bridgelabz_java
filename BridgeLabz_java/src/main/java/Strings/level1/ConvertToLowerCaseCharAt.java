package main.java.JavaStrings.Level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: ConvertToLowerCaseCharAt
 *
 * Explanation:
 * Reads a full line of text, converts uppercase ASCII letters to lowercase
 * using charAt() and the 32-point ASCII offset, compares against
 * String.toLowerCase() via charAt(), prints the result, and closes Scanner.
 */
import java.util.Scanner;

public class ConvertToLowerCaseCharAt {
    // Convert uppercase ASCII characters ('A'-'Z') to lowercase ('a'-'z')
    public static String toLowerCaseManual(String text) {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                // ASCII difference between uppercase and lowercase is 32
                result.append((char) (ch + 32));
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

        // Convert manually and compare with built-in toLowerCase()
        String manualLower = toLowerCaseManual(text);
        String builtInLower = text.toLowerCase();
        boolean isEqual = compareUsingCharAt(manualLower, builtInLower);

        // Display results
        System.out.println("Manual lowercase:   " + manualLower);
        System.out.println("Built-in lowercase: " + builtInLower);
        System.out.println("Strings match:      " + isEqual);

        // Close the Scanner to release the input stream
        input.close();
    }
}
