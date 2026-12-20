package main.java.JavaMethods.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: LeapYearMethod
 *
 * Explanation:
 * This program reads a year using Scanner, evaluates Gregorian leap-year
 * rules (>= 1582, divisible by 400 or divisible by 4 and not 100) inside a
 * method, prints the result, and closes the Scanner stream[cite: 4].
 */
import java.util.Scanner;

public class LeapYearMethod {
    public static boolean isLeapYear(int year) {
        if (year < 1582) {
            return false;
        }
        return (year % 400 == 0) || (year % 4 == 0 && year % 100 != 0);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = input.nextInt();

        if (isLeapYear(year)) {
            System.out.println(year + " is a Leap Year.");
        } else {
            System.out.println(year + " is not a Leap Year.");
        }

        input.close();
    }
}
