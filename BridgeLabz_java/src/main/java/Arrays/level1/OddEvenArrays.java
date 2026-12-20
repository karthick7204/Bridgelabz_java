package java.Arrays.level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: OddEvenArrays
 *
 * Explanation:
 * This program validates a natural number input, separates odd and even
 * integers from 1 up to that number into two arrays, prints both arrays, and
 * closes the Scanner stream.
 */
import java.util.Scanner;

public class OddEvenArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read and validate natural number
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Error: Please enter a natural number greater than 0.");
            input.close();
            return;
        }

        // Allocate odd and even arrays using the requested sizing formula
        int size = number / 2 + 1;
        int[] evenNumbers = new int[size];
        int[] oddNumbers = new int[size];

        int evenIndex = 0;
        int oddIndex = 0;

        // Partition integers from 1 to number
        for (int i = 1; i <= number; i++) {
            if (i % 2 == 0) {
                evenNumbers[evenIndex++] = i;
            } else {
                oddNumbers[oddIndex++] = i;
            }
        }

        // Print odd numbers
        System.out.print("Odd numbers: ");
        for (int i = 0; i < oddIndex; i++) {
            System.out.print(oddNumbers[i] + (i + 1 < oddIndex ? ", " : ""));
        }
        System.out.println();

        // Print even numbers
        System.out.print("Even numbers: ");
        for (int i = 0; i < evenIndex; i++) {
            System.out.print(evenNumbers[i] + (i + 1 < evenIndex ? ", " : ""));
        }
        System.out.println();

        // Close the Scanner to release the input stream
        input.close();
    }
}
