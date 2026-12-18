package main.java.JavaControlFlow.Level1;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: NumberIsPositive
 *
 * Explanation:
 * This program reads an integer from the user using Scanner, checks whether it
 * is zero, negative, or positive using an if-else-if chain, prints the
 * classification, and closes the Scanner stream.
 */
import java.util.Scanner;

public class NumberIsPositive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read an integer
        System.out.print("number1: ");
        int number1 = input.nextInt();

        // Classify the number as zero, negative, or positive
        if (number1 == 0) {
            // Input is exactly zero
            System.out.print("Zero");
        } else if (number1 < 0) {
            // Input is less than zero
            System.out.print("Negative");
        } else {
            // Input is greater than zero
            System.out.println("Positive");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
