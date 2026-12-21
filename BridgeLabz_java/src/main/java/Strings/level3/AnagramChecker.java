package main.java.JavaStrings.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: AnagramChecker
 *
 * Explanation:
 * Checks whether two strings are anagrams by comparing lengths and 256-entry
 * ASCII character frequency arrays, prints the result, and closes Scanner.
 */
import java.util.Scanner;

public class AnagramChecker {
    // Compare two texts for anagram equivalence using ASCII frequency counts
    public static boolean areAnagrams(String first, String second) {
        if (first.length() != second.length()) {
            return false;
        }

        int[] freqFirst = new int[256];
        int[] freqSecond = new int[256];

        // Count character frequencies for both strings
        for (int i = 0; i < first.length(); i++) {
            char c1 = first.charAt(i);
            char c2 = second.charAt(i);
            if (c1 < 256) freqFirst[c1]++;
            if (c2 < 256) freqSecond[c2]++;
        }

        // Compare frequency arrays
        for (int i = 0; i < 256; i++) {
            if (freqFirst[i] != freqSecond[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read two strings
        System.out.print("Enter first text: ");
        String first = input.nextLine();

        System.out.print("Enter second text: ");
        String second = input.nextLine();

        // Display anagram check result
        System.out.println("Are anagrams: " + areAnagrams(first, second));

        // Close Scanner to release input stream
        input.close();
    }
}
