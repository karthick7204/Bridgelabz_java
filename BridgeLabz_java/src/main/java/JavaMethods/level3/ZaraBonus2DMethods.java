package main.java.JavaMethods.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: ZaraBonus2DMethods
 *
 * Explanation:
 * Generates 5-digit salaries and years of service for 10 employees in a 2D
 * array, calculates bonus and new salary (5% for >5 yrs, 2% otherwise), and
 * prints totals in tabular format[cite: 10].
 */
public class ZaraBonus2DMethods {
    // Column 0: salary (5-digit), Column 1: years of service
    public static double[][] generateEmployeeData(int count) {
        double[][] data = new double[count][2];
        for (int i = 0; i < count; i++) {
            data[i][0] = 10000 + (int) (Math.random() * 90000);
            data[i][1] = 1 + (int) (Math.random() * 15);
        }
        return data;
    }

    // Column 0: new salary, Column 1: bonus amount
    public static double[][] calculateBonusAndNewSalary(double[][] employeeData) {
        double[][] result = new double[employeeData.length][2];
        for (int i = 0; i < employeeData.length; i++) {
            double oldSalary = employeeData[i][0];
            double years = employeeData[i][1];
            double rate = (years > 5.0) ? 0.05 : 0.02;
            double bonus = oldSalary * rate;
            result[i][0] = oldSalary + bonus;
            result[i][1] = bonus;
        }
        return result;
    }

    // Display tabular summary and totals
    public static void displaySummaryTable(double[][] oldData, double[][] updatedData) {
        double totalOld = 0;
        double totalNew = 0;
        double totalBonus = 0;

        System.out.println("Emp\tOldSalary\tYears\tBonus\t\tNewSalary");
        for (int i = 0; i < oldData.length; i++) {
            double oldSal = oldData[i][0];
            double years = oldData[i][1];
            double newSal = updatedData[i][0];
            double bonus = updatedData[i][1];

            totalOld += oldSal;
            totalNew += newSal;
            totalBonus += bonus;

            System.out.printf("%d\t%.2f\t%.0f\t%.2f\t%.2f%n", (i + 1), oldSal, years, bonus, newSal);
        }

        System.out.println("--------------------------------------------------------");
        System.out.printf("Total\t%.2f\t-\t%.2f\t%.2f%n", totalOld, totalBonus, totalNew);
    }

    public static void main(String[] args) {
        double[][] employeeData = generateEmployeeData(10);
        double[][] updatedData = calculateBonusAndNewSalary(employeeData);
        displaySummaryTable(employeeData, updatedData);
    }
}
