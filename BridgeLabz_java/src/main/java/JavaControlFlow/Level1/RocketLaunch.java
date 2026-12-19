package main.java.JavaControlFlow.Level1;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: CountDown
 *
 * Explanation:
 * This program reads a starting countdown integer using Scanner, prints each
 * value from that count down to 1 using a for loop, and closes the Scanner
 * stream.
 */
import java.util.Scanner;

public class RocketLaunch {
    public static void main(String[] args) throws InterruptedException {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the starting countdown value
        System.out.print("enter the count: ");
        int count = input.nextInt();

        // Count down from the entered value to 1
        for (int i = count; i >= 1; i--) {
            // Print the current countdown step
            System.out.println("counter: " + i);
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
