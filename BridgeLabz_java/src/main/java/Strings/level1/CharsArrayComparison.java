package main.java.JavaStrings.Level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: CharsArrayComparison
 *
 * Explanation:
 * Extracts characters from a string using charAt() without toCharArray(),
 * compares the resulting char array against String.toCharArray(), prints the
 * result, and closes the Scanner stream.
 */
import java.util.Scanner;

public class CharsArrayComparison {
    // Extract characters without using String.toCharArray()
    public static char[] getCharsWithoutToCharArray(String text) {
        char[] chars = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            chars[i] = text.charAt(i);
        }
        return chars;
    }

    // Compare two char arrays element by element
    public static boolean compareCharArrays(char[] first, char[] second) {
        if (first.length != second.length) {
            return false;
        }
        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read input string
        System.out.print("Enter text: ");
        String text = input.next();

        // Obtain character arrays using both approaches
        char[] customChars = getCharsWithoutToCharArray(text);
        char[] builtInChars = text.toCharArray();

        // Compare arrays and display outcome
        boolean isSame = compareCharArrays(customChars, builtInChars);
        System.out.println("Character arrays match: " + isSame);

        // Close the Scanner to release the input stream
        input.close();
    }
}
