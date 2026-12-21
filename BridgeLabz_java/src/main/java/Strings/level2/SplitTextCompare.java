package main.java.JavaStrings.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: SplitTextCompare
 *
 * Explanation:
 * Splits a full line into words using charAt() and space-index tracking
 * (without String.split()), compares the resulting array against
 * String.split(" "), prints the result, and closes Scanner.
 */
import java.util.Scanner;

public class SplitTextCompare {
    // Find string length without using length()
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

    // Split text into words using space indices and charAt()
    public static String[] splitBySpaces(String text) {
        int len = findLength(text);

        // Count words (handles leading/multiple/trailing spaces cleanly)
        int wordCount = 0;
        boolean inWord = false;
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) != ' ' && !inWord) {
                wordCount++;
                inWord = true;
            } else if (text.charAt(i) == ' ') {
                inWord = false;
            }
        }

        // Store start and end indexes for each word in 1D arrays
        int[] startIndexes = new int[wordCount];
        int[] endIndexes = new int[wordCount];
        int w = 0;
        inWord = false;
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) != ' ' && !inWord) {
                startIndexes[w] = i;
                inWord = true;
            } else if (text.charAt(i) == ' ' && inWord) {
                endIndexes[w] = i;
                w++;
                inWord = false;
            }
        }
        if (inWord) {
            endIndexes[w] = len;
        }

        // Extract words using the recorded boundaries
        String[] words = new String[wordCount];
        for (int i = 0; i < wordCount; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = startIndexes[i]; j < endIndexes[i]; j++) {
                sb.append(text.charAt(j));
            }
            words[i] = sb.toString();
        }
        return words;
    }

    // Compare two String arrays element by element
    public static boolean compareStringArrays(String[] first, String[] second) {
        if (first.length != second.length) {
            return false;
        }
        for (int i = 0; i < first.length; i++) {
            if (!first[i].equals(second[i])) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read complete line of text
        System.out.print("Enter text: ");
        String text = input.nextLine();

        // Split using user-defined method and built-in split()
        String[] customWords = splitBySpaces(text);
        String[] builtInWords = text.trim().isEmpty() ? new String[0] : text.trim().split("\\s+");

        // Compare and display result
        boolean isSame = compareStringArrays(customWords, builtInWords);
        System.out.println("Split arrays match: " + isSame);

        // Close Scanner to release input stream
        input.close();
    }
}
