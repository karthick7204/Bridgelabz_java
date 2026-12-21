package main.java.JavaStrings.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: CharFrequencyNestedLoops
 *
 * Explanation:
 * Computes character frequencies using toCharArray() and nested loops (marking
 * duplicates with '0'), stores "char - freq" entries in a 1D String array,
 * prints them, and closes Scanner.
 */
import java.util.Scanner;

public class CharFrequencyNestedLoops {
    // Return 1D String array of "char -> freq" using nested loops
    public static String[] frequencyNested(String text) {
        char[] chars = text.toCharArray();
        int[] freq = new int[chars.length];

        // Count duplicates with nested loops
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '0') {
                continue;
            }
            freq[i] = 1;
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    freq[i]++;
                    chars[j] = '0';
                }
            }
        }

        // Count non-marked entries
        int entryCount = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0') {
                entryCount++;
            }
        }

        // Build 1D String array
        String[] entries = new String[entryCount];
        int idx = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0') {
                entries[idx++] = chars[i] + " -> " + freq[i];
            }
        }
        return entries;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read input text
        System.out.print("Enter text: ");
        String text = input.nextLine();

        // Display frequencies
        String[] entries = frequencyNested(text);
        for (String entry : entries) {
            System.out.println(entry);
        }

        // Close Scanner to release input stream
        input.close();
    }
}
