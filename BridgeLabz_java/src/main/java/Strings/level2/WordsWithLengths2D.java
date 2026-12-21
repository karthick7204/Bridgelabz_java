package main.java.JavaStrings.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: WordsWithLengths2D
 *
 * Explanation:
 * Splits text into words using charAt(), builds a 2D String array of [word,
 * String.valueOf(length)], parses the length back to Integer during display,
 * and closes Scanner.
 */
import java.util.Scanner;

public class WordsWithLengths2D {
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

    // Create 2D String array: [word, String.valueOf(length)]
    public static String[][] buildWordLengthTable(String[] words) {
        String[][] table = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            table[i][0] = words[i];
            table[i][1] = String.valueOf(findLength(words[i]));
        }
        return table;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read full line of text
        System.out.print("Enter text: ");
        String text = input.nextLine();

        String[] words = splitWords(text);
        String[][] table = buildWordLengthTable(words);

        // Display in tabular format, parsing length from String to Integer
        System.out.println("Word\t\tLength");
        System.out.println("------------------------");
        for (int i = 0; i < table.length; i++) {
            int parsedLength = Integer.parseInt(table[i][1]);
            System.out.printf("%-15s %d%n", table[i][0], parsedLength);
        }

        // Close Scanner to release input stream
        input.close();
    }
}
