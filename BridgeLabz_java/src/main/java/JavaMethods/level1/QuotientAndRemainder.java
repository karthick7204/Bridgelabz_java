package java.JavaMethods.level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: QuotientAndRemainder
 *
 * Explanation:
 * This program reads a dividend and divisor using Scanner, computes the
 * quotient and remainder via a method returning an int array, displays both
 * values, and closes the Scanner stream.
 */
import java.util.Scanner;

public class QuotientAndRemainder {
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int quotient = number / divisor;
        int remainder = number % divisor;
        return new int[]{quotient, remainder};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number: ");
        int number = input.nextInt();

        System.out.print("Enter the divisor: ");
        int divisor = input.nextInt();

        if (divisor == 0) {
            System.out.println("Error: Divisor cannot be zero.");
            input.close();
            return;
        }

        int[] result = findRemainderAndQuotient(number, divisor);
        System.out.println("Quotient: " + result[0]);
        System.out.println("Remainder: " + result[1]);

        input.close();
    }
}
