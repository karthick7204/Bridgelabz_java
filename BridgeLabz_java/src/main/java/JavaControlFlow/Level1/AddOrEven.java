package main.java.JavaControlFlow.Level1;
/*
 * Author: Karthick Raja
 * Date: December 22, 2026
 * Program: AddOrEven
 *
 * Explanation:
 * Reads an integer using Scanner, iterates from 1 to that number, prints
 * whether each integer is even or odd, and closes the Scanner stream.
 */
import java.util.Scanner;

public class AddOrEven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the upper limit
        System.out.print("number: ");
        int number = input.nextInt();

        // Check each integer from 1 through number
        if (number <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
        } else {
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println("the number " + i + " is even");
                } else {
                    System.out.println("the number " + i + " is odd");
                }
            }
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
