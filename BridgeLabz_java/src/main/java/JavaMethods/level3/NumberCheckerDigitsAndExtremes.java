package main.java.JavaMethods.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: NumberCheckerDigitsAndExtremes
 *
 * Explanation:
 * Utility class with static methods to count digits, store digits in an array,
 * check duck and Armstrong numbers, and find the largest/second-largest and
 * smallest/second-smallest digits using Integer.MIN_VALUE and Integer.MAX_VALUE.
 */
import java.util.Scanner;

public class NumberCheckerDigitsAndExtremes {
    // Count the number of digits in the given number (at least 1 for 0)
    public static int countDigits(long number) {
        long n = Math.abs(number);
        if (n == 0) {
            return 1;
        }
        int count = 0;
        while (n != 0) {
            count++;
            n /= 10;
        }
        return count;
    }

    // Store digits of the number in an array in forward order (MSB -> LSB)
    public static int[] getDigitsArray(long number) {
        long n = Math.abs(number);
        int count = countDigits(n);
        int[] digits = new int[count];
        for (int i = count - 1; i >= 0; i--) {
            digits[i] = (int) (n % 10);
            n /= 10;
        }
        return digits;
    }

    // Duck number check using the digits array (contains at least one non-zero digit)
    public static boolean isDuckNumber(int[] digits) {
        for (int d : digits) {
            if (d != 0) {
                return true;
            }
        }
        return false;
    }

    // Armstrong number check using the digits array (sum of digit^count == number)
    public static boolean isArmstrongNumber(long number, int[] digits) {
        if (number < 0) {
            return false;
        }
        int power = digits.length;
        long sum = 0;
        for (int d : digits) {
            sum += (long) Math.pow(d, power);
        }
        return sum == number;
    }

    // Find the largest and second-largest elements in the digits array
    public static int[] largestAndSecondLargest(int[] digits) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for (int d : digits) {
            if (d > largest) {
                secondLargest = largest;
                largest = d;
            } else if (d > secondLargest && d != largest) {
                secondLargest = d;
            }
        }
        return new int[]{largest, secondLargest};
    }

    // Find the smallest and second-smallest elements in the digits array
    public static int[] smallestAndSecondSmallest(int[] digits) {
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for (int d : digits) {
            if (d < smallest) {
                secondSmallest = smallest;
                smallest = d;
            } else if (d < secondSmallest && d != smallest) {
                secondSmallest = d;
            }
        }
        return new int[]{smallest, secondSmallest};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user and read input integer
        System.out.print("Enter a number: ");
        long number = input.nextLong();

        // Extract digits and compute checks
        int digitCount = countDigits(number);
        int[] digits = getDigitsArray(number);
        int[] largestTwo = largestAndSecondLargest(digits);
        int[] smallestTwo = smallestAndSecondSmallest(digits);

        // Display all results
        System.out.println("Digit count: " + digitCount);
        System.out.println("Is Duck number: " + isDuckNumber(digits));
        System.out.println("Is Armstrong number: " + isArmstrongNumber(number, digits));
        System.out.println("Largest: " + largestTwo[0] + ", Second Largest: " + largestTwo[1]);
        System.out.println("Smallest: " + smallestTwo[0] + ", Second Smallest: " + smallestTwo[1]);

        // Close Scanner to release input stream
        input.close();
    }
}
