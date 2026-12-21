package main.java.Strings.level3;

/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: CharFrequencyUnique2D
 *
 * Explanation:
 * Finds unique characters with nested loops, records ASCII frequencies via
 * charAt(), stores [uniqueChar, frequency] in a 2D String array, prints it,
 * and closes Scanner.
 */
import java.util.Scanner;

public class CharFrequencyUnique2D {
    // Return unique characters in a 1D array using nested loops and charAt()
    public static char[] uniqueCharacters(String text) {
        int len = text.length();
        char[] temp = new char[len];
        int count = 0;

        for (int i = 0; i < len; i++) {
            char ch = text.charAt(i);
            boolean seenBefore = false;
            for (int j = 0; j < i; j++) {
                if (text.charAt(j) == ch) {
                    seenBefore = true;
                    break;
                }
            }
            if (!seenBefore) {
                temp[count++] = ch;
            }
        }

        char[] unique = new char[count];
        for (int i = 0; i < count; i++) {
            unique[i] = temp[i];
        }
        return unique;
    }

    // Build 2D String array of [uniqueChar, frequency] using ASCII array
    public static String[][] frequencyUsingUnique(String text) {
        int[] freq = new int[256];
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch < 256) {
                freq[ch]++;
            }
        }

        char[] unique = uniqueCharacters(text);
        String[][] result = new String[unique.length][2];
        for (int i = 0; i < unique.length; i++) {
            char ch = unique[i];
            result[i][0] = String.valueOf(ch);
            result[i][1] = String.valueOf(ch < 256 ? freq[ch] : 0);
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read input text
        System.out.print("Enter text: ");
        String text = input.nextLine();

        // Build and print frequency table
        String[][] table = frequencyUsingUnique(text);
        System.out.println("Char\tFrequency");
        System.out.println("---------------");
        for (String[] row : table) {
            System.out.println(row[0] + "\t" + row[1]);
        }

        // Close Scanner to release input stream
        input.close();
    }
}

