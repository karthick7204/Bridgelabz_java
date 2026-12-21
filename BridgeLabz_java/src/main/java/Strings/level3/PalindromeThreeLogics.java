package main.java.JavaStrings.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: PalindromeThreeLogics
 *
 * Explanation:
 * Checks whether input text is a palindrome using three approaches: two-pointer
 * loop, recursion, and character-array reversal, then prints all results.
 */
import java.util.Scanner;

public class PalindromeThreeLogics {
    // Logic 1: Iterative start/end comparison
    public static boolean isPalindromeIterative(String text) {
        int start = 0;
        int end = text.length() - 1;
        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    // Logic 2: Recursive start/end comparison
    public static boolean isPalindromeRecursive(String text, int start, int end) {
        if (start >= end) {
            return true;
        }
        if (text.charAt(start) != text.charAt(end)) {
            return false;
        }
        return isPalindromeRecursive(text, start + 1, end - 1);
    }

    // Helper for Logic 3: reverse string using charAt()
    public static char[] reverseUsingCharAt(String text) {
        int len = text.length();
        char[] reversed = new char[len];
        for (int i = 0; i < len; i++) {
            reversed[i] = text.charAt(len - 1 - i);
        }
        return reversed;
    }

    // Logic 3: Compare toCharArray() with reversed charAt() array
    public static boolean isPalindromeUsingArrays(String text) {
        char[] original = text.toCharArray();
        char[] reversed = reverseUsingCharAt(text);
        if (original.length != reversed.length) {
            return false;
        }
        for (int i = 0; i < original.length; i++) {
            if (original[i] != reversed[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read input text
        System.out.print("Enter text: ");
        String text = input.nextLine();

        // Evaluate using all three palindrome logics
        boolean logic1 = isPalindromeIterative(text);
        boolean logic2 = isPalindromeRecursive(text, 0, text.length() - 1);
        boolean logic3 = isPalindromeUsingArrays(text);

        // Display results
        System.out.println("Logic 1 (Iterative):  " + logic1);
        System.out.println("Logic 2 (Recursive):  " + logic2);
        System.out.println("Logic 3 (Char Arrays): " + logic3);

        // Close Scanner to release input stream
        input.close();
    }
}
