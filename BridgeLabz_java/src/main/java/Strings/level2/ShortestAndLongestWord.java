package main.java.JavaStrings.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: ShortestAndLongestWord
 *
 * Explanation:
 * Splits input text into words, builds a 2D [word, length] array, finds the
 * shortest and longest word indices in a 1D int array, displays them, and
 * closes Scanner.
 */
import java.util.Scanner;

public class ShortestAndLongestWord {
    // Find length without using length()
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

    // Split text into words using charAt()
    public static String[] splitWords(String text) {
        int len = findLength(text);
        int count = 0;
        boolean inWord = false;
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) != ' ' && !inWord) {
                count++;
                inWord = true;
            } else if (text.charAt(i) == ' ') {
                inWord = false;
            }
        }

        String[] words = new String[count];
        int idx = 0;
        StringBuilder current = new StringBuilder();
        for (int i = 0; i < len; i++) {
            char ch = text.charAt(i);
            if (ch != ' ') {
                current.append(ch);
            } else if (current.length() > 0) {
                words[idx++] = current.toString();
                current.setLength(0);
            }
        }
        if (current.length() > 0) {
            words[idx] = current.toString();
        }
        return words;
    }

    // Return 2D array of [word, String.valueOf(length)]
    public static String[][] wordLengthTable(String[] words) {
        String[][] table = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            table[i][0] = words[i];
            table[i][1] = String.valueOf(findLength(words[i]));
        }
        return table;
    }

    // Return {shortestIndex, longestIndex}
    public static int[] findShortestAndLongest(String[][] table) {
        int shortestIdx = 0;
        int longestIdx = 0;
        int minLen = Integer.parseInt(table[0][1]);
        int maxLen = Integer.parseInt(table[0][1]);

        for (int i = 1; i < table.length; i++) {
            int len = Integer.parseInt(table[i][1]);
            if (len < minLen) {
                minLen = len;
                shortestIdx = i;
            }
            if (len > maxLen) {
                maxLen = len;
                longestIdx = i;
            }
        }
        return new int[]{shortestIdx, longestIdx};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read input line
        System.out.print("Enter text: ");
        String text = input.nextLine();

        String[] words = splitWords(text);
        if (words.length == 0) {
            System.out.println("No words found.");
            input.close();
            return;
        }

        String[][] table = wordLengthTable(words);
        int[] indices = findShortestAndLongest(table);

        // Display shortest and longest words
        System.out.println("Shortest word: " + table[indices[0]][0] + " (length " + table[indices[0]][1] + ")");
        System.out.println("Longest word:  " + table[indices[1]][0] + " (length " + table[indices[1]][1] + ")");

        // Close Scanner to release input stream
        input.close();
    }
}
