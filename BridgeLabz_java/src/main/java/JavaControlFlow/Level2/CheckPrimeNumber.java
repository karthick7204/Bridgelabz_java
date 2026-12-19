package main.java.JavaControlFlow.Level2;
/*
 * Author: Karthick Raja
 * Date: December 19, 2026
 * Program: PrimeNumber
 *
 * Explanation:
 * This program reads an integer from the user using Scanner, checks whether it
 * is greater than 1, tests divisibility from 2 up to number - 1 using a boolean
 * flag and early break, prints whether the number is prime, and closes the
 * Scanner stream.
 */
import java.util.Scanner;

public class CheckPrimeNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the candidate integer
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Prime checks apply only to integers greater than 1
        boolean isPrime = number > 1;

        // Check if any number from 2 to number - 1 divides the input evenly
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                // Found a divisor other than 1 and itself, so stop early
                isPrime = false;
                break;
            }
        }

        // Display the primality result
        if (isPrime) {
            System.out.println(number + " is a prime number.");
        } else {
            System.out.println(number + " is not a prime number.");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}

