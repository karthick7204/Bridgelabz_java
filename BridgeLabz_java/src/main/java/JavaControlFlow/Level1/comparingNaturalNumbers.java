package main.java.JavaControlFlow.Level1;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: comparingNaturalNumbers
 *
 * Explanation:
 * This program reads an integer from the user using Scanner, checks whether it
 * is a natural number (positive integer), computes the sum of the first n
 * natural numbers using both the arithmetic formula and a while loop, compares
 * the two results, prints whether they match, and closes the Scanner stream.
 */
import java.util.Scanner;

public class comparingNaturalNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the candidate natural number
        System.out.println("enter a natural number");
        int number = input.nextInt();

        // Validate that the number is a positive natural number
        if (number > 0) {
            // Compute the sum using the closed-form formula (long avoids overflow during multiplication)
            long formulaSum = (long) number * (number + 1) / 2;

            // Compute the sum iteratively with a while loop (long prevents overflow on large inputs)
            long loopSum = 0;
            int i = 1;
            while (i <= number) {
                loopSum += i;
                i++;
            }

            // Display both computed totals
            System.out.println("formula sum is " + formulaSum);
            System.out.println("LoopSum is " + loopSum);

            // Verify whether both approaches agree
            if (loopSum == formulaSum) {
                System.out.println("both are same");
            } else {
                System.out.println("both are not same");
            }
        } else {
            // Zero and negative integers are not natural numbers here
            System.out.println("it is not a natural number");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
