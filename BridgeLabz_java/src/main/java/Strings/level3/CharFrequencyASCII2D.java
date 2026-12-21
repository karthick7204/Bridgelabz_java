package main.java.JavaStrings.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: CharFrequencyASCII2D
 *
 * Explanation:
 * Counts character frequencies using a 256-element ASCII array and charAt(),
 * stores [char, frequency] pairs in a 2D String array, prints them, and
 * closes Scanner.
 */
import java.util.Scanner;

public class CharFrequencyASCII2D {
    // Return 2D String array of [character, frequency] for distinct characters
    public static String[][] frequencyTableASCII(String text) {
        int[] freq = new int[256];

        // Count occurrences by ASCII code
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch < 256) {
                freq[ch]++;
            }
        }

        // Count distinct characters present
        int distinct = 0;
        for (int i = 0; i < 256; i++) {
            if (freq[i] > 0) {
                distinct++;
            }
        }

        // Populate 2D array in order of first appearance
        String[][] table = new String[distinct][2];
        boolean[] added = new boolean[256];
        int row = 0;
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch < 256 && !added[ch]) {
                added[ch] = true;
                table[row][0] = String.valueOf(ch);
                table[row][1] = String.valueOf(freq[ch]);
                row++;
            }
        }
        return table;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read input text
        System.out.print("Enter text: ");
        String text = input.nextLine();

        // Build and print frequency table
        String[][] table = frequencyTableASCII(text);
        System.out.println("Char\tFrequency");
        System.out.println("---------------");
        for (String[] row : table) {
            System.out.println(row[0] + "\t" + row[1]);
        }

        // Close Scanner to release input stream
        input.close();
    }
}
