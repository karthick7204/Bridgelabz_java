package main.java.JavaControlFlow.Level1;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: SumOfNaturalNumbers
 *
 * Explanation:
 * This program reads an integer from the user using Scanner, checks whether it
 * is a positive natural number, computes the sum of the first n natural numbers
 * using n * (n + 1) / 2 with long promotion to avoid overflow, prints the
 * result, and closes the Scanner stream.
 */
import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read an integer
        System.out.print("number1: ");
        int number = input.nextInt();

        // Check whether the input is a positive natural number
        if (number > 0) {
            // Promote to long before multiplying to prevent int overflow
            long sumOfNaturalNumber = (long) number * (number + 1) / 2;
            System.out.println("the number of " + number + " natural number is " + sumOfNaturalNumber);
        } else {
            // Zero and negative values are not treated as natural numbers here
            System.out.println("the number " + number + " is not natural number");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
