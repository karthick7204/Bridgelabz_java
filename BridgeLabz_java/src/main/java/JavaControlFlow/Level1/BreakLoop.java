package main.java.JavaControlFlow.Level1;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: BreakLoop
 *
 * Explanation:
 * This program reads integers inside an infinite while loop using Scanner and
 * terminates early with a break statement when a zero or negative number is
 * entered, then closes the Scanner stream.
 */
import java.util.Scanner;

public class BreakLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Initialize running total and sentinel loop control variable
        double target = 0.0;
        int user_input = Integer.MAX_VALUE;

        // Read numbers repeatedly until a non-positive sentinel triggers break
        while (true) {
            System.out.println("enter the input number");
            user_input = input.nextInt();

            // Exit the loop on 0 or any negative integer
            if (user_input <= 0) {
                break;
            }
        }

        // Display the cumulative sum (currently unused in this snippet)
        System.out.println("target: " + target);

        // Close the Scanner to release the input stream
        input.close();
    }
}
