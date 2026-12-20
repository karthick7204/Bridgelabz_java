package main.java.JavaControlFlow.Level2;

/*
 * Author: Karthick Raja
 * Date: December 19, 2026
 * Program: FizzBuzz
 *
 * Explanation:
 * This program reads an integer from the user using Scanner, verifies it is a
 * positive integer, loops from 0 to that number using a for loop, prints
 * "FizzBuzz" for multiples of both 3 and 5, "Fizz" for multiples of 3, "Buzz"
 * for multiples of 5, or the number itself otherwise, and closes the Scanner
 * stream.
 */
import java.util.Scanner;

/*
 * Author: Karthick Raja
 * Date: December 19, 2026
 * Program: FizzBuzzWhile
 *
 * Explanation:
 * This program reads an integer from the user using Scanner, verifies it is a
 * positive integer, loops from 0 to that number using a while loop, prints
 * "FizzBuzz" for multiples of both 3 and 5, "Fizz" for multiples of 3, "Buzz"
 * for multiples of 5, or the number itself otherwise, and closes the Scanner
 * stream.
 */

public class FizzBuzzWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the upper bound
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Ensure the input is a positive integer before running the loop
        if (number > 0) {
            // Initialize loop counter
            int i = 0;

            // Iterate from 0 through number (inclusive) using a while loop
            while (i <= number) {
                // Check multiples of both 3 and 5 first so they are not shadowed
                if (i % 3 == 0 && i % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (i % 3 == 0) {
                    // Divisible by 3 only
                    System.out.println("Fizz");
                } else if (i % 5 == 0) {
                    // Divisible by 5 only
                    System.out.println("Buzz");
                } else {
                    // Not a multiple of 3 or 5
                    System.out.println(i);
                }

                // Increment the counter to advance the loop
                i++;
            }
        } else {
            // Reject zero and negative inputs
            System.out.println("Please enter a positive integer greater than 0.");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}

