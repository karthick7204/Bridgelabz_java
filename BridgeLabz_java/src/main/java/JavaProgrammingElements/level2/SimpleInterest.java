package main.java.JavaProgrammingElements.level2;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: SimpleInterest
 *
 * Explanation:
 * This program reads principal, annual interest rate, and time using Scanner,
 * computes simple interest using (P * R * T) / 100.0, displays the result with
 * the inputs, and closes the Scanner stream.
 */
import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read principal amount, annual rate of interest, and time period
        double principal = input.nextDouble();
        double rate = input.nextDouble();
        double time = input.nextDouble();

        // Formula: Simple Interest = (Principal * Rate * Time) / 100
        double simpleInterest = (principal * rate * time) / 100.0;

        System.out.println("The Simple Interest is " + simpleInterest +
                " for Principal " + principal +
                ", Rate of Interest " + rate +
                " and Time " + time);

        input.close();
    }
}
