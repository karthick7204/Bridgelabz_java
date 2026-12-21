package main.java.JavaStrings.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: UniqueCharacters
 *
 * Explanation:
 * Finds string length without length(), extracts unique characters using
 * charAt() and nested loops into a sized 1D array, prints them, and closes
 * the Scanner stream.
 */
import java.util.Scanner;

public class UniqueCharacters {
    // Find string length without calling String.length()
    public static int findLength(String text) {
        int count = 0;
        while (true) {
            try {
                text.charAt(count);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                return count;
            }
        }
    }

    // Find unique characters using charAt() and nested loops
    public static char[] findUniqueChars(String text) {
        int len = findLength(text);
        char[] temp = new char[len];
        int uniqueCount = 0;

        // Outer loop picks each character; inner loop checks prior occurrences
        for (int i = 0; i < len; i++) {
            char current = text.charAt(i);
            boolean isDuplicate = false;
            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == current) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                temp[uniqueCount++] = current;
            }
        }

        // Copy into exact-sized array
        char[] unique = new char[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            unique[i] = temp[i];
        }
        return unique;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user for input text
        System.out.print("Enter text: ");
        String text = input.nextLine();

        // Extract and print unique characters
        char[] unique = findUniqueChars(text);
        System.out.print("Unique characters: ");
        for (int i = 0; i < unique.length; i++) {
            System.out.print(unique[i] + (i + 1 < unique.length ? ", " : ""));
        }
        System.out.println();

        // Close Scanner to release input stream
        input.close();
    }
}
