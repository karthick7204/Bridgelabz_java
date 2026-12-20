package main.java.JavaControlFlow.Level2;
/*
 * Author: Karthick Raja
 * Date: December 19, 2026
 * Program: GreatestFactor
 *
 * Explanation:
 * This program reads an integer from the user using Scanner, searches from
 * number - 1 down to 1 in a for loop to find the largest divisor other than
 * the number itself, stores it in greatestFactor, breaks early upon finding
 * the first match, prints the result, and closes the Scanner stream.
 */
import java.util.Scanner;

public class GreatestFactor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the target integer
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Default greatest factor is 1
        int greatestFactor = 1;

        // Loop backward from number - 1 down to 1
        for (int i = number - 1; i >= 1; i--) {
            // The first divisor found from the top is the greatest factor beside itself
            if (number % i == 0) {
                greatestFactor = i;
                break;
            }
        }

        // Display the greatest factor
        System.out.println("Greatest factor of " + number + " beside itself is: " + greatestFactor);

        // Close the Scanner to release the input stream
        input.close();
    }
}
