package java.JavaMethods.level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: SumOfNaturalNumbers
 *
 * Explanation:
 * This program reads an integer n using Scanner, computes the sum of the first
 * n natural numbers using a loop inside a method, prints the result, and
 * closes the Scanner stream.
 */
import java.util.Scanner;

public class SumOfNaturalNumbers {
    public static long sumNaturalNumbers(int n) {
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int n = input.nextInt();

        if (n < 1) {
            System.out.println("Please enter a natural number (>= 1).");
            input.close();
            return;
        }

        long sum = sumNaturalNumbers(n);
        System.out.println("Sum of first " + n + " natural numbers: " + sum);

        input.close();
    }
}
