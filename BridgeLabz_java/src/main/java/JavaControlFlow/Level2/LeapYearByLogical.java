package main.java.JavaControlFlow.Level2;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: LeapYearByLogical
 *
 * Explanation:
 * This program reads a year using Scanner, checks whether it is in the
 * Gregorian calendar (>= 1582), evaluates the leap-year rule using logical
 * operators (divisible by 400, or divisible by 4 and not by 100), prints the
 * result, and closes the Scanner stream.
 */
import java.util.Scanner;

public class LeapYearByLogical {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the year
        System.out.print("year: ");
        int year = input.nextInt();

        // Leap year rules apply to the Gregorian calendar (1582 onward)
        if (year >= 1582) {
            // Divisible by 400, OR divisible by 4 while excluding century non-leap years
            if ((year % 400 == 0) || (year % 4 == 0 && year % 100 != 0)) {
                System.out.println("this is leap year");
            } else {
                System.out.println("this is not leap year");
            }
        } else {
            // Years before the Gregorian calendar are outside this check
            System.out.println("this is not leap year");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
