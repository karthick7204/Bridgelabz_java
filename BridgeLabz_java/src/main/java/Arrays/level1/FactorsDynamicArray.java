package java.Arrays.level1;
/*
 * Explanation:
 * This program reads a positive integer, finds all its factors while
 * dynamically doubling the backing array when full, prints all factors, and
 * closes the Scanner stream.
 */
import java.util.Scanner;

public class FactorsDynamicArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt for target number
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Error: Please enter a positive integer.");
            input.close();
            return;
        }

        // Initial array capacity and tracking variables
        int maxFactor = 10;
        int[] factors = new int[maxFactor];
        int index = 0;

        // Collect factors from 1 to number
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                // Resize array by doubling capacity when full
                if (index == maxFactor) {
                    maxFactor *= 2;
                    int[] temp = new int[maxFactor];
                    for (int j = 0; j < factors.length; j++) {
                        temp[j] = factors[j];
                    }
                    factors = temp;
                }
                factors[index++] = i;
            }
        }

        // Display stored factors
        System.out.print("Factors of " + number + ": ");
        for (int i = 0; i < index; i++) {
            System.out.print(factors[i] + (i + 1 < index ? ", " : ""));
        }
        System.out.println();

        // Close the Scanner to release the input stream
        input.close();
    }
}
