package main.java.JavaProgrammingElements.level2;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: TotalIncome
 *
 * Explanation:
 * This program reads a base salary and bonus amount (in INR) using Scanner,
 * adds them to compute total income, displays the breakdown and total, and
 * closes the Scanner stream.
 */
import java.util.Scanner;

public class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read base salary and bonus amount
        double salary = input.nextDouble();
        double bonus = input.nextDouble();

        // Total income is the sum of salary and bonus
        double totalIncome = salary + bonus;

        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus +
                ". Hence Total Income is INR " + totalIncome);

        input.close();
    }
}
