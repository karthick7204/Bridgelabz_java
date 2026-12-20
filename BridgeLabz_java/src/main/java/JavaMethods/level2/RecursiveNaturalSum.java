package main.java.JavaMethods.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: RecursiveNaturalSum
 *
 * Explanation:
 * This program validates a natural number input, calculates the sum of 1..n
 * using both recursion and the formula n*(n+1)/2, compares both results, and
 * closes the Scanner stream[cite: 4].
 */
import java.util.Scanner;

public class RecursiveNaturalSum {
    public static long sumRecursive(int n) {
        if (n <= 1) {
            return n;
        }
        return n + sumRecursive(n - 1);
    }

    public static long sumFormula(int n) {
        return ((long) n * (n + 1)) / 2;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int n = input.nextInt();

        if (n <= 0) {
            System.out.println("Not a natural number. Exiting.");
            input.close();
            return;
        }

        long recursiveSum = sumRecursive(n);
        long formulaSum = sumFormula(n);

        System.out.println("Recursive sum: " + recursiveSum);
        System.out.println("Formula sum:   " + formulaSum);
        System.out.println("Results match: " + (recursiveSum == formulaSum));

        input.close();
    }
}
