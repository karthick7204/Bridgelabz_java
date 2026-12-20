package main.java.JavaControlFlow.Level2;
/*
 * Author: Karthick Raja
 * Date: December 19, 2026
 * Program: FactorsOfNumber
 *
 * Explanation:
 * This program reads a positive integer from the user using Scanner, iterates
 * from 1 to number - 1 using a for loop, prints every divisor that divides
 * the number with zero remainder, and closes the Scanner stream.
 */
import java.util.Scanner;

public class FactorsOfNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the target integer
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Validate that the number is positive before checking factors
        if (number <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
            input.close();
            return;
        }

        System.out.println("Factors of " + number + " (excluding itself):");

        // Check every integer from 1 to number - 1 for exact division
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                // Print each proper factor
                System.out.println(i);
            }
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
