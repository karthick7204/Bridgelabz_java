package main.java.Arrays.level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: DigitFrequency
 *
 * Explanation:
 * This program counts the digits of an input number, stores each digit in an
 * array, tallies occurrences of digits 0-9 in a frequency array, displays all
 * frequencies, and closes the Scanner stream.
 */
import java.util.Scanner;

public class DigitFrequency {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        long number = Math.abs(input.nextLong());

        // Count digits (at least 1 for 0)
        int count = (number == 0) ? 1 : 0;
        long temp = number;
        while (temp != 0) {
            count++;
            temp /= 10;
        }

        // Extract digits into an array
        int[] digits = new int[count];
        temp = number;
        for (int i = 0; i < count; i++) {
            digits[i] = (int) (temp % 10);
            temp /= 10;
        }

        // Count frequency of each digit (0-9)
        int[] frequency = new int[10];
        for (int i = 0; i < digits.length; i++) {
            frequency[digits[i]]++;
        }

        // Display frequencies
        for (int d = 0; d < frequency.length; d++) {
            System.out.println("Digit " + d + " frequency: " + frequency[d]);
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
