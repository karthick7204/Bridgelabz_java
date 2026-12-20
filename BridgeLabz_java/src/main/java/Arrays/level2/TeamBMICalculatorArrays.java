package main.java.JavaArrays.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: TeamBMICalculatorArrays
 *
 * Explanation:
 * This program reads weight (kg) and height (cm) for N persons into parallel
 * arrays, computes BMI (kg/m^2) and weight status for each person, prints a
 * summary, and closes the Scanner stream.
 */
import java.util.Scanner;

public class TeamBMICalculatorArrays {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int count = input.nextInt();

        if (count <= 0) {
            System.out.println("Number of persons must be positive.");
            input.close();
            return;
        }

        double[] weights = new double[count];
        double[] heightsCm = new double[count];
        double[] bmis = new double[count];
        String[] statuses = new String[count];

        // Collect weight and height for each person
        for (int i = 0; i < count; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            weights[i] = input.nextDouble();

            System.out.print("Enter height (cm) for person " + (i + 1) + ": ");
            heightsCm[i] = input.nextDouble();
        }

        // Calculate BMI and status
        for (int i = 0; i < count; i++) {
            double heightMeters = heightsCm[i] / 100.0;
            bmis[i] = weights[i] / (heightMeters * heightMeters);

            if (bmis[i] <= 18.4) {
                statuses[i] = "Underweight";
            } else if (bmis[i] < 25.0) {
                statuses[i] = "Normal";
            } else if (bmis[i] < 40.0) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }

        // Display results
        for (int i = 0; i < count; i++) {
            System.out.printf("Person %d -> Height: %.2f cm, Weight: %.2f kg, BMI: %.2f, Status: %s%n",
                    i + 1, heightsCm[i], weights[i], bmis[i], statuses[i]);
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
