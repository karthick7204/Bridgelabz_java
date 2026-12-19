package main.java.JavaControlFlow.Level1;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: FactorialOfNumber
 *
 * Explanation:
 * This program reads an integer from the user using Scanner, computes its
 * factorial iteratively in a while loop, prints the result, and closes the
 * Scanner stream.
 */
import java.util.Scanner;

public class FactorialOfNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the target integer
        System.out.print("number: ");
        int number = input.nextInt();

        // Keep original input for printing; initialize accumulator to 1 (0! = 1)
        int input_number = number;
        long factorial = 1;

        // Multiply down to 1 (note: negative inputs will loop indefinitely unless guarded)
        while (input_number > 0) {
            factorial *= input_number;
            input_number--;
        }

        // Display the computed factorial
        System.out.println("factorial of number " + number + " is " + factorial);

        // Close the Scanner to release the input stream
        input.close();
    }
}
