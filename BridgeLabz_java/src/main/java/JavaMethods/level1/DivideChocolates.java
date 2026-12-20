package java.JavaMethods.level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: DivideChocolates
 *
 * Explanation:
 * This program reads the number of chocolates and children using Scanner,
 * uses findRemainderAndQuotient to compute chocolates per child and remaining
 * chocolates, prints both values, and closes the Scanner stream.
 */
import java.util.Scanner;

public class DivideChocolates {
    public static int[] findRemainderAndQuotient(int number, int divisor) {
        int quotient = number / divisor;
        int remainder = number % divisor;
        return new int[]{quotient, remainder};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of chocolates: ");
        int numberOfChocolates = input.nextInt();

        System.out.print("Enter number of children: ");
        int numberOfChildren = input.nextInt();

        if (numberOfChildren <= 0) {
            System.out.println("Error: Number of children must be greater than zero.");
            input.close();
            return;
        }

        int[] result = findRemainderAndQuotient(numberOfChocolates, numberOfChildren);
        System.out.println("Each child gets: " + result[0] + " chocolates");
        System.out.println("Remaining chocolates: " + result[1]);

        input.close();
    }
}
