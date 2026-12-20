package main.java.JavaMethods.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: NumberCheckerHarshadAndFrequency
 *
 * Explanation:
 * Utility class with static methods to count digits, build a digits array,
 * calculate digit sum and sum of squares, check Harshad numbers, and build a
 * 2D digit-frequency table.
 */
import java.util.Scanner;

public class NumberCheckerHarshadAndFrequency {
    // Count total digits in the number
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

    // Store digits in an array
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

    // Sum of all digits using the digits array
    public static int sumOfDigits(int[] digits) {
        int sum = 0;
        for (int d : digits) {
            sum += d;
        }
        return sum;
    }

    // Sum of squares of all digits using Math.pow()
    public static double sumOfSquaresOfDigits(int[] digits) {
        double sum = 0.0;
        for (int d : digits) {
            sum += Math.pow(d, 2);
        }
        return sum;
    }

    // Harshad number: divisible by the sum of its digits
    public static boolean isHarshadNumber(long number, int[] digits) {
        int sum = sumOfDigits(digits);
        return sum != 0 && Math.abs(number) % sum == 0;
    }

    // 2D array: column 0 = digit (0-9), column 1 = frequency
    public static int[][] digitFrequency(int[] digits) {
        int[] freq = new int[10];
        for (int d : digits) {
            freq[d]++;
        }

        int[][] table = new int[10][2];
        for (int i = 0; i < 10; i++) {
            table[i][0] = i;
            table[i][1] = freq[i];
        }
        return table;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt user and read input integer
        System.out.print("Enter a number: ");
        long number = input.nextLong();

        // Compute digit stats
        int[] digits = getDigitsArray(number);
        int sum = sumOfDigits(digits);
        double sumSquares = sumOfSquaresOfDigits(digits);
        boolean harshad = isHarshadNumber(number, digits);
        int[][] freqTable = digitFrequency(digits);

        // Display results
        System.out.println("Digit count: " + countDigits(number));
        System.out.println("Sum of digits: " + sum);
        System.out.println("Sum of squares of digits: " + sumSquares);
        System.out.println("Is Harshad number: " + harshad);

        System.out.println("Digit Frequency (Digit -> Count):");
        for (int[] row : freqTable) {
            System.out.println("  " + row[0] + " -> " + row[1]);
        }

        // Close Scanner to release input stream
        input.close();
    }
}
