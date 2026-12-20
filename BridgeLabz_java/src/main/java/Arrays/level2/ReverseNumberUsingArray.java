package main.java.JavaArrays.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: ReverseNumberUsingArray
 *
 * Explanation:
 * This program counts the digits of an input number, stores its digits in an
 * array, copies them into a reversed array, prints the reversed order, and
 * closes the Scanner stream.
 */
import java.util.Scanner;

public class ReverseNumberUsingArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt for input number
        System.out.print("Enter a number: ");
        long rawNumber = input.nextLong();
        long number = Math.abs(rawNumber);

        // Count digits (at least 1 for 0)
        int count = (number == 0) ? 1 : 0;
        long temp = number;
        while (temp != 0) {
            count++;
            temp /= 10;
        }

        // Store digits in an array
        int[] digits = new int[count];
        temp = number;
        for (int i = 0; i < count; i++) {
            digits[i] = (int) (temp % 10);
            temp /= 10;
        }

        // Copy digits into a reversed array
        int[] reversed = new int[count];
        for (int i = 0; i < count; i++) {
            reversed[i] = digits[count - 1 - i];
        }

        // Display reversed digits
        System.out.print("Reversed digits: ");
        for (int i = 0; i < reversed.length; i++) {
            System.out.print(reversed[i]);
        }
        System.out.println();

        // Close the Scanner to release the input stream
        input.close();
    }
}
