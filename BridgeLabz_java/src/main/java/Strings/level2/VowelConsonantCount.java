package main.java.JavaStrings.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: VowelConsonantCount
 *
 * Explanation:
 * Classifies characters using ASCII lowercase conversion into Vowel,
 * Consonant, or Not a Letter, returns [vowelCount, consonantCount], prints
 * the counts, and closes Scanner.
 */
import java.util.Scanner;

public class VowelConsonantCount {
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

    // Count vowels and consonants using charAt() -> {vowels, consonants}
    public static int[] countVowelsAndConsonants(String text) {
        int vowels = 0;
        int consonants = 0;
        for (int i = 0; i < text.length(); i++) {
            String type = classifyChar(text.charAt(i));
            if ("Vowel".equals(type)) {
                vowels++;
            } else if ("Consonant".equals(type)) {
                consonants++;
            }
        }
        return new int[]{vowels, consonants};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read input line
        System.out.print("Enter text: ");
        String text = input.nextLine();

        int[] counts = countVowelsAndConsonants(text);
        System.out.println("Vowels:     " + counts[0]);
        System.out.println("Consonants: " + counts[1]);

        // Close Scanner to release input stream
        input.close();
    }
}
