package java.Arrays.level2;
/*
 * Explanation:
 * This program extracts all digits of a number into an array, dynamically
 * expanding capacity by 10 whenever full, finds the largest and
 * second-largest digits, prints both, and closes the Scanner stream.
 */
import java.util.Scanner;

public class LargestAndSecondLargestDigitDynamic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read input number and normalize negative sign for digit extraction
        System.out.print("Enter a number: ");
        long number = Math.abs(input.nextLong());

        int maxDigit = 10;
        int[] digits = new int[maxDigit];
        int index = 0;

        // Extract all digits, resizing by +10 when capacity is reached
        while (number != 0) {
            if (index == maxDigit) {
                maxDigit += 10;
                int[] temp = new int[maxDigit];
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }
                digits = temp;
            }
            digits[index] = (int) (number % 10);
            index++;
            number /= 10;
        }

        int largest = 0;
        int secondLargest = 0;

        // Find largest and second-largest digit across all stored digits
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
