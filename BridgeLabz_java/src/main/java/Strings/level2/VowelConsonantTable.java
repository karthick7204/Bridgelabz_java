package main.java.JavaStrings.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: VowelConsonantTable
 *
 * Explanation:
 * Builds a 2D String array pairing each character with its type (Vowel,
 * Consonant, or Not a Letter) via charAt() and prints it in a tabular format.
 */
import java.util.Scanner;

public class VowelConsonantTable {
    // Classify character using ASCII case normalization
    public static String classifyChar(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            ch = (char) (ch + 32);
        }
        if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                return "Vowel";
            }
            return "Consonant";
        }
        return "Not a Letter";
    }

    // Build 2D array of [character, type]
    public static String[][] analyzeCharacters(String text) {
        String[][] result = new String[text.length()][2];
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            result[i][0] = String.valueOf(ch);
            result[i][1] = classifyChar(ch);
        }
        return result;
    }

    // Display 2D String array in tabular format
    public static void displayTable(String[][] table) {
        System.out.println("Char\tType");
        System.out.println("-------------------");
        for (String[] row : table) {
            System.out.println(row[0] + "\t" + row[1]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read input line
        System.out.print("Enter text: ");
        String text = input.nextLine();

        String[][] table = analyzeCharacters(text);
        displayTable(table);

        // Close Scanner to release input stream
        input.close();
    }
}
