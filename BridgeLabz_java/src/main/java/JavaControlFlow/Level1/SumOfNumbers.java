package main.java.JavaControlFlow.Level1;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: SumOfNumbers
 *
 * Explanation:
 * This program reads integers in a while loop until the user enters 0,
 * accumulates their running total into a double variable, prints the final
 * sum, and closes the Scanner stream.
 */
import java.util.Scanner;

public class SumOfNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Initialize running total and sentinel loop control variable
        double target = 0.0;
        int user_input = Integer.MAX_VALUE;

        // Continue reading and summing until the sentinel value 0 is entered
        while (user_input != 0) {
            System.out.println("enter the input number");
            user_input = input.nextInt();
            target += user_input;
        }

        // Display the cumulative sum
        System.out.println("target: " + target);

        // Close the Scanner to release the input stream
        input.close();
    }
}
