package main.java.JavaControlFlow.Level1;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: SmallestOutOfThree
 *
 * Explanation:
 * This program reads three integers from the user using Scanner, checks
 * whether the first number is strictly smaller than both the second and third
 * numbers, prints the result, and closes the Scanner stream.
 */
import java.util.Scanner;

public class SmallestOutOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read three integers
        System.out.print("number1: ");
        int number1 = input.nextInt();
        System.out.print("number2: ");
        int number2 = input.nextInt();
        System.out.print("number3: ");
        int number3 = input.nextInt();

        // Check whether number1 is strictly less than both number2 and number3
        System.out.print("is the number " + number1 + " the smallest: ");
        if (number1 < number2 && number1 < number3) {
            // Both comparisons passed, so number1 is the smallest
            System.out.print("yes");
        } else {
            // Either number1 is not the smallest or there is a tie
            System.out.print("No");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
