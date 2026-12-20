package main.java.JavaControlFlow.Level2;
/*
 * Explanation:
 * This program reads an integer base (number) and an integer exponent (power)
 * using Scanner, computes number^power using a for loop and long to reduce
 * overflow risk, prints the result, and closes the Scanner stream.
 */
import java.util.Scanner;

public class PowerOfNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the base and exponent
        System.out.print("Enter the base number: ");
        int number = input.nextInt();

        System.out.print("Enter the power: ");
        int power = input.nextInt();

        // Guard against negative exponents for integer-loop power calculation
        if (power < 0) {
            System.out.println("Negative exponents are not supported in this integer loop.");
            input.close();
            return;
        }

        // Initialize result to 1 (handles power == 0 as well)
        long result = 1;

        // Multiply result by number 'power' times
        for (int i = 1; i <= power; i++) {
            result *= number;
        }

        // Display the computed power
        System.out.println(number + " raised to the power " + power + " is: " + result);

        // Close the Scanner to release the input stream
        input.close();
    }
}
