package main.java.JavaProgrammingElements.level2;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: SwapNumbers
 *
 * Explanation:
 * This program reads two integers using Scanner, swaps their values using a
 * temporary variable so neither value is lost, prints the swapped numbers, and
 * closes the Scanner stream.
 */
import java.util.Scanner;

public class SwapNumbers {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read two numbers to swap
        int number1 = input.nextInt();
        int number2 = input.nextInt();

        // Use a temporary variable so number1's original value is not overwritten
        int temp = number1;
        number1 = number2;
        number2 = temp;

        System.out.println("The swapped numbers are " + number1 + " and " + number2);

        input.close();
    }
}
