package main.java.JavaMethods.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: TeamBMI2DMethods
 *
 * Explanation:
 * This program stores weight (kg), height (cm), and BMI for 10 members in a
 * 10x3 2D array, computes BMI and status via methods, prints each person's
 * record, and closes the Scanner stream.
 */
import java.util.Scanner;

public class TeamBMI2DMethods {
    // Method to calculate BMI for each person and populate column 2
    public static void calculateBMI(double[][] data) {
        for (int i = 0; i < data.length; i++) {
            double weight = data[i][0];
            // Convert height from centimeters to meters for kg/m^2 formula
            double heightMeters = data[i][1] / 100.0;
            data[i][2] = weight / (heightMeters * heightMeters);
        }
    }

    // Method to determine the BMI weight status for each person
    public static String[] determineBMIStatus(double[][] data) {
        String[] statuses = new String[data.length];
        for (int i = 0; i < data.length; i++) {
            double bmi = data[i][2];
            if (bmi <= 18.4) {
                statuses[i] = "Underweight";
            } else if (bmi < 25.0) {
                statuses[i] = "Normal";
            } else if (bmi < 40.0) {
                statuses[i] = "Overweight";
            } else {
                statuses[i] = "Obese";
            }
        }
        return statuses;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Columns: 0 = weight (kg), 1 = height (cm), 2 = BMI
        double[][] personData = new double[10][3];

        // Read weight and height for each of the 10 team members
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter weight (kg) for member " + (i + 1) + ": ");
            personData[i][0] = input.nextDouble();

            System.out.print("Enter height (cm) for member " + (i + 1) + ": ");
            personData[i][1] = input.nextDouble();
        }

        // Populate BMI column and compute corresponding status array
        calculateBMI(personData);
        String[] statuses = determineBMIStatus(personData);

        // Display each member's height, weight, BMI, and status
        for (int i = 0; i < 10; i++) {
            System.out.println("Member " + (i + 1)
                    + " -> Height: " + personData[i][1] + " cm"
                    + ", Weight: " + personData[i][0] + " kg"
                    + ", BMI: " + personData[i][2]
                    + ", Status: " + statuses[i]);
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
