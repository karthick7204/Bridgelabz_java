package main.java.JavaMethods.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: NumberArrayChecks
 *
 * Explanation:
 * This program reads 5 numbers into an array, classifies them with isPositive
 * and isEven methods, compares the first and last elements with compare, and
 * closes the Scanner stream.
 */
import java.util.Scanner;

public class NumberArrayChecks {
    // Method to check whether a number is positive (non-negative)
    public static boolean isPositive(int number) {
        return number >= 0;
    }

    // Method to check whether a number is even
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    // Method to compare two numbers: 1 if >, 0 if ==, -1 if <
    public static int compare(int number1, int number2) {
        if (number1 > number2) {
            return 1;
        } else if (number1 == number2) {
            return 0;
        } else {
            return -1;
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Array to store 5 user-entered integers
        int[] numbers = new int[5];

        // Read 5 numbers from the user
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Classify each number as positive (even/odd) or negative
        for (int i = 0; i < numbers.length; i++) {
            if (isPositive(numbers[i])) {
                if (isEven(numbers[i])) {
                    System.out.println(numbers[i] + " is positive and even.");
                } else {
                    System.out.println(numbers[i] + " is positive and odd.");
                }
            } else {
                System.out.println(numbers[i] + " is negative.");
            }
        }

        // Compare the first and last elements of the array
        int cmp = compare(numbers[0], numbers[numbers.length - 1]);
        if (cmp == 0) {
            System.out.println("First and last elements are equal.");
        } else if (cmp == 1) {
            System.out.println("First element is greater than the last element.");
        } else {
            System.out.println("First element is less than the last element.");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
