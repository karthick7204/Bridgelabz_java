package main.java.JavaStrings.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: FirstNonRepeatingChar
 *
 * Explanation:
 * Uses a 256-entry ASCII frequency array with charAt() to find and display
 * the first non-repeating character in a string, then closes Scanner.
 */
import java.util.Scanner;

public class FirstNonRepeatingChar {
    // Return the first character with frequency == 1, or '\0' if none exists
    public static char findFirstNonRepeating(String text) {
        int[] freq = new int[256];

        // First pass: record ASCII frequency of each character
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch < 256) {
                freq[ch]++;
            }
        }

        // Second pass: return the first character with frequency 1
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch < 256 && freq[ch] == 1) {
                return ch;
            }
        }
        return '\0';
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read input text
        System.out.print("Enter text: ");
        String text = input.nextLine();

        // Find and display result
        char firstUnique = findFirstNonRepeating(text);
        if (firstUnique == '\0') {
            System.out.println("No non-repeating character found.");
        } else {
            System.out.println("First non-repeating character: " + firstUnique);
        }

        // Close Scanner to release input stream
        input.close();
    }
}
