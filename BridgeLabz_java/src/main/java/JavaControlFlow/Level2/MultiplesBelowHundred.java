package main.java.JavaControlFlow.Level2;
/*
 * Author: Karthick Raja
 * Date: December 19, 2026
 * Program: MultiplesBelowHundred
 *
 * Explanation:
 * This program reads a positive integer from the user using Scanner, loops
 * backward from 100 down to 1, checks whether each value is divisible by the
 * input number, prints matching multiples while using continue, and closes the
 * Scanner stream.
 */
import java.util.Scanner;

public class MultiplesBelowHundred {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the target number
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Guard against division by zero or non-positive inputs
        if (number <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
            input.close();
            return;
        }

        System.out.println("Multiples of " + number + " from 100 down to 1:");

        // Iterate backward from 100 to 1
        for (int i = 100; i >= 1; i--) {
            // Check if i is a multiple of number (i % number == 0)
            if (i % number != 0) {
                // Skip values that are not multiples
                continue;
            }

            // Print the multiple
            System.out.println(i);
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
