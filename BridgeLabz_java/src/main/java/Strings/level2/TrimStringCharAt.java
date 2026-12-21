package main.java.JavaStrings.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: TrimStringCharAt
 *
 * Explanation:
 * Finds start and end indices after trimming leading/trailing spaces using
 * charAt(), extracts the trimmed substring via charAt(), compares against
 * String.trim(), prints the result, and closes Scanner.
 */
import java.util.Scanner;

public class TrimStringCharAt {
    // Return {startIndex, endExclusiveIndex} excluding leading/trailing spaces
    public static int[] findTrimBounds(String text) {
        int start = 0;
        int end = text.length();

        // Trim leading spaces
        while (start < end && text.charAt(start) == ' ') {
            start++;
        }

        // Trim trailing spaces
        while (end > start && text.charAt(end - 1) == ' ') {
            end--;
        }

        return new int[]{start, end};
    }

    // Create substring using charAt()
    public static String substringCharAt(String text, int start, int end) {
        StringBuilder sb = new StringBuilder();
        for (int i = start; i < end; i++) {
            sb.append(text.charAt(i));
        }
        return sb.toString();
    }

    // Compare two strings character by character using charAt()
    public static boolean compareCharAt(String first, String second) {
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

        // Read line with possible leading/trailing spaces
        System.out.print("Enter text with spaces: ");
        String text = input.nextLine();

        int[] bounds = findTrimBounds(text);
        String customTrimmed = substringCharAt(text, bounds[0], bounds[1]);
        String builtInTrimmed = text.trim();

        boolean isSame = compareCharAt(customTrimmed, builtInTrimmed);

        // Display results
        System.out.println("Custom trimmed:   [" + customTrimmed + "]");
        System.out.println("Built-in trimmed: [" + builtInTrimmed + "]");
        System.out.println("Results match:    " + isSame);

        // Close Scanner to release input stream
        input.close();
    }
}
