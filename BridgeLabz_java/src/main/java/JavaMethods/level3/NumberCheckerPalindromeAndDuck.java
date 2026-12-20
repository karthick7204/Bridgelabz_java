package main.java.JavaMethods.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: NumberCheckerPalindromeAndDuck
 *
 * Explanation:
 * Utility class with static methods to count digits, store digits in an array,
 * reverse the array, compare two arrays, check palindromes, and check duck
 * numbers.
 */
import java.util.Scanner;

public class NumberCheckerPalindromeAndDuck {
    // Count total digits in the number
    public static int countDigits(long number) {
        long n = Math.abs(number);
        if (n == 0) {
            return 1;
        }
        int count = 0;
        while (n != 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    // Store digits in an array
    public static int[] getDigitsArray(long number) {
        long n = Math.abs(number);
        int count = countDigits(n);
        int[] digits = new int[count];
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = (int) (n % 10);
            n /= 10;
        }
        return digits;
    }

    // Reverse a digits array
    public static int[] reverseArray(int[] digits) {
        int[] reversed = new int[digits.length];
        for (int i = 0; i < digits.length; i++) {
            reversed[i] = digits[digits.length - 1 - i];
        }
        return reversed;
    }

    // Compare two int arrays for equality
    public static boolean arraysEqual(int[] first, int[] second) {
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

    // Palindrome check using digits array comparison
    public static boolean isPalindrome(int[] digits) {
        return arraysEqual(digits, reverseArray(digits));
    }

    // Duck number check using digits array
    public static boolean isDuckNumber(int[] digits) {
        for (int d : digits) {
            if (d != 0) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user and read input integer
        System.out.print("Enter a number: ");
        long number = input.nextLong();

        // Extract, reverse, and compare digits
        int[] digits = getDigitsArray(number);
        int[] reversed = reverseArray(digits);

        // Display results
        System.out.println("Digit count: " + countDigits(number));
        System.out.println("Reversed equals original array: " + arraysEqual(digits, reversed));
        System.out.println("Is Palindrome: " + isPalindrome(digits));
        System.out.println("Is Duck number: " + isDuckNumber(digits));

        // Close Scanner to release input stream
        input.close();
    }
}
