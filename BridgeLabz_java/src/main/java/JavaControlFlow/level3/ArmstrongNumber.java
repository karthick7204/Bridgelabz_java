package main.java.JavaControlFlow.Level2;
/*
 * Author: Karthick Raja
 * Date: December 19, 2026
 * Program: ArmstrongNumber
 *
 * Explanation:
 * This program reads an integer from the user using Scanner, computes the
 * sum of the cubes of each digit using a while loop, compares the sum against
 * the original number to check for an Armstrong number, prints the result, and
 * closes the Scanner stream.
 */
import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Step 1: Get an integer input and store it in the number variable
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Step 2: Define sum (initialized to 0) and originalNumber (copy of input)
        long sum = 0;
        int originalNumber = number;

        // Handle negative numbers explicitly since digit-cube Armstrong checks are for non-negative integers
        if (number < 0) {
            System.out.println(number + " is not an Armstrong number.");
            input.close();
            return;
        }

        // Step 3: Loop until originalNumber becomes 0
        while (originalNumber != 0) {
            // Step 4: Extract the last digit using modulus (%), cube it, and add to sum
            int digit = originalNumber % 10;
            sum += (long) digit * digit * digit;

            // Step 5: Remove the last digit from originalNumber using integer division (/)
            originalNumber = originalNumber / 10;
        }

        // Step 6: Compare the sum of cubes with the original input number
        if (sum == number) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is not an Armstrong number.");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
