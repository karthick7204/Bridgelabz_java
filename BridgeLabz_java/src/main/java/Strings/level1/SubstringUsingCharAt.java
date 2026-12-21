package main.java.JavaStrings.Level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: SubstringUsingCharAt
 *
 * Explanation:
 * Reads a string and start/end indices, extracts a substring using charAt(),
 * compares it with String.substring() via a charAt() equality method, prints
 * the results, and closes the Scanner stream.
 */
import java.util.Scanner;

public class SubstringUsingCharAt {
    // Build a substring from start (inclusive) to end (exclusive) using charAt()
    public static String createSubstring(String text, int start, int end) {
        StringBuilder sb = new StringBuilder();
        for (int i = start; i < end; i++) {
            sb.append(text.charAt(i));
        }
        return sb.toString();
    }

    // Compare two strings character by character using charAt()
    public static boolean compareStrings(String first, String second) {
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

        // Prompt for text and slice indices
        System.out.print("Enter text: ");
        String text = input.next();

        System.out.print("Enter start index: ");
        int start = input.nextInt();

        System.out.print("Enter end index: ");
        int end = input.nextInt();

        // Validate indices before extracting substrings
        if (start < 0 || end > text.length() || start > end) {
            System.out.println("Invalid start/end indices for string of length " + text.length());
            input.close();
            return;
        }

        // Extract using both methods and compare
        String customSub = createSubstring(text, start, end);
        String builtInSub = text.substring(start, end);
        boolean areEqual = compareStrings(customSub, builtInSub);

        // Display extracted substrings and comparison
        System.out.println("charAt() substring:    " + customSub);
        System.out.println("substring() result:    " + builtInSub);
        System.out.println("Substrings are equal:  " + areEqual);

        // Close the Scanner to release the input stream
        input.close();
    }
}
