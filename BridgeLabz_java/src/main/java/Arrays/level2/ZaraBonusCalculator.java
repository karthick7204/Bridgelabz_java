package main.java.JavaArrays.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: ZaraBonusCalculator
 *
 * Explanation:
 * This program reads salary and years of service for 10 employees into
 * arrays (re-prompting on invalid inputs), computes each employee's bonus
 * (5% for > 5 years, 2% otherwise) and new salary, prints totals, and closes
 * the Scanner stream.
 */
import java.util.Scanner;

public class ZaraBonusCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        final int EMPLOYEES = 10;

        // Input arrays
        double[] salaries = new double[EMPLOYEES];
        double[] yearsOfService = new double[EMPLOYEES];

        // Output arrays
        double[] bonuses = new double[EMPLOYEES];
        double[] newSalaries = new double[EMPLOYEES];

        // Read and validate input for each employee
        for (int i = 0; i < EMPLOYEES; i++) {
            System.out.print("Enter salary for employee " + (i + 1) + ": ");
            double salary = input.nextDouble();

            System.out.print("Enter years of service for employee " + (i + 1) + ": ");
            double years = input.nextDouble();

            // Re-prompt on invalid salary or negative years of service
            if (salary <= 0 || years < 0) {
                System.out.println("Invalid input. Salary must be > 0 and years of service >= 0. Please re-enter.");
                i--;
                continue;
            }

            salaries[i] = salary;
            yearsOfService[i] = years;
        }

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        // Calculate bonus, new salary, and aggregate totals
        for (int i = 0; i < EMPLOYEES; i++) {
            double rate = (yearsOfService[i] > 5.0) ? 0.05 : 0.02;
            bonuses[i] = salaries[i] * rate;
            newSalaries[i] = salaries[i] + bonuses[i];

            totalBonus += bonuses[i];
            totalOldSalary += salaries[i];
            totalNewSalary += newSalaries[i];
        }

        // Display totals
        System.out.printf("Total Old Salary: %.2f%n", totalOldSalary);
        System.out.printf("Total Bonus Payout: %.2f%n", totalBonus);
        System.out.printf("Total New Salary: %.2f%n", totalNewSalary);

        // Close the Scanner to release the input stream
        input.close();
    }
}
