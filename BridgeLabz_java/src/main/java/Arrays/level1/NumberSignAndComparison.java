package java.Arrays.level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: NumberSignAndComparison
 *
 * Explanation:
 * This program reads 5 integers into an array using Scanner, classifies each
 * number as positive (even/odd), negative, or zero, compares the first and last
 * elements, prints the results, and closes the Scanner stream.
 */
import java.util.Scanner;

public class NumberSignAndComparison {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Define an array of 5 integers
        int[] numbers = new int[5];

        // Read user input into the array
        for (int i = 0; i < numbers.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            numbers[i] = input.nextInt();
        }

        // Classify each element
        for (int i = 0; i < numbers.length; i++) {
            int value = numbers[i];
            if (value > 0) {
                // Positive numbers: check even or odd
                if (value % 2 == 0) {
                    System.out.println(value + " is positive and even.");
                } else {
                    System.out.println(value + " is positive and odd.");
                }
            } else if (value < 0) {
                System.out.println(value + " is negative.");
            } else {
                System.out.println(value + " is zero.");
            }
        }

        // Compare first and last elements
        int first = numbers[0];
        int last = numbers[numbers.length - 1];
        if (first == last) {
            System.out.println("First element (" + first + ") is equal to last element (" + last + ").");
        } else if (first > last) {
            System.out.println("First element (" + first + ") is greater than last element (" + last + ").");
        } else {
            System.out.println("First element (" + first + ") is less than last element (" + last + ").");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
