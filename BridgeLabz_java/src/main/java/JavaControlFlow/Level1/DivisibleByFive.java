package main.java.JavaControlFlow.Level1;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: DivisibleByFive
 *
 * Explanation:
 * This program reads an integer from the user using Scanner, checks whether it
 * is divisible by 5 using the modulo operator, prints YES or NO along with the
 * input value, and closes the Scanner stream.
 */
import java.util.Scanner;

public class DivisibleByFive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read an integer
        System.out.print("number: ");
        int number = input.nextInt();

        // Check divisibility by 5 using the modulo operator and display the result
        System.out.print("is the number " + number + " divisible by 5 ? ");
        if (number % 5 == 0) {
            // Remainder is 0, so the number is divisible by 5
            System.out.print("YES");
        } else {
            // Remainder is non-zero, so the number is not divisible by 5
            System.out.print("NO");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
