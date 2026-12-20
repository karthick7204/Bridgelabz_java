package java.Arrays.level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: LargestAndSecondLargestDigitFixedCap
 *
 * Explanation:
 * This program extracts up to 10 digits of a number into an array (breaking
 * early when capacity is reached), computes the largest and second-largest
 * digits, displays them, and closes the Scanner stream.
 */
import java.util.Scanner;

public class LargestAndSecondLargestDigitFixedCap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read input number and normalize negative sign for digit extraction
        System.out.print("Enter a number: ");
        long number = Math.abs(input.nextLong());

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Extract digits up to maxDigit capacity
        while (number != 0) {
            if (index == maxDigit) {
                break;
            }
            digits[index] = (int) (number % 10);
            index++;
            number /= 10;
        }

        int largest = 0;
        int secondLargest = 0;

        // Find largest and second-largest digit in the stored array
        for (int i = 0; i < index; i++) {
            int d = digits[i];
            if (d > largest) {
                secondLargest = largest;
                largest = d;
            } else if (d > secondLargest && d != largest) {
                secondLargest = d;
            }
        }

        // Display results
        System.out.println("Largest digit: " + largest);
        System.out.println("Second largest digit: " + secondLargest);

        // Close the Scanner to release the input stream
        input.close();
    }
}
