package main.java.JavaControlFlow.Level1;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: LargestOfThree
 *
 * Explanation:
 * This program reads three integers from the user using Scanner, checks
 * independently whether the first, second, or third number is the largest,
 * prints each boolean result, and closes the Scanner stream.
 */
import java.util.Scanner;

public class LargestOfThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read three integers
        System.out.print("number1: ");
        int number1 = input.nextInt();
        System.out.print("number2: ");
        int number2 = input.nextInt();
        System.out.print("number3: ");
        int number3 = input.nextInt();

        // Check each number against the other two so ties remain accurate
        boolean isFirstLargest = (number1 >= number2) && (number1 >= number3);
        boolean isSecondLargest = (number2 >= number1) && (number2 >= number3);
        boolean isThirdLargest = (number3 >= number1) && (number3 >= number2);

        // Display the comparison results
        System.out.println("is first number largest " + isFirstLargest);
        System.out.println("is second number largest " + isSecondLargest);
        System.out.println("is third number largest " + isThirdLargest);

        // Close the Scanner to release the input stream
        input.close();
    }
}
