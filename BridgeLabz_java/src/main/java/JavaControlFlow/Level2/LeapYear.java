package main.java.JavaControlFlow.Level2;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: LeapYear
 *
 * Explanation:
 * This program reads a year using Scanner, validates that it is in the
 * Gregorian calendar (>= 1582), checks leap year rules (divisible by 400, or
 * divisible by 4 and not by 100), prints the result, and closes the Scanner
 * stream.
 */
import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the year
        System.out.print("year: ");
        int year = input.nextInt();

        // Leap year rules apply to the Gregorian calendar (1582 onward)
        if (year >= 1582) {
            if (year % 400 == 0) {
                // Divisible by 400 is always a leap year
                System.out.println("yes this is leap year");
            } else if (year % 100 == 0) {
                // Century years not divisible by 400 are not leap years
                System.out.println("it is not leap year");
            } else if (year % 4 == 0) {
                // Remaining multiples of 4 are leap years
                System.out.println("yes this is leap year");
            } else {
                // Not divisible by 4
                System.out.println("it is not leap year");
            }
        } else {
            // Pre-Gregorian year fallback
            System.out.println("year is before the Gregorian calendar (1582)");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
