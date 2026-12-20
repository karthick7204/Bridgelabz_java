package main.java.JavaControlFlow.Level2;
/*
 * Author: Karthick Raja
 * Date: December 19, 2026
 * Program: BMICalculator
 *
 * Explanation:
 * This program reads a person's weight (in kg) and height (in cm) using
 * Scanner, converts height from centimeters to meters, calculates BMI using
 * weight / (heightMeters * heightMeters), determines the weight status from
 * the reference table, prints both values, and closes the Scanner stream.
 */
import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read weight in kilograms and height in centimeters
        System.out.print("Enter weight (in kg): ");
        double weight = input.nextDouble();

        System.out.print("Enter height (in cm): ");
        double heightCm = input.nextDouble();

        // Convert cm to meters so BMI is computed in kg/m^2
        double heightMeters = heightCm / 100.0;

        // Calculate Body Mass Index
        double bmi = weight / (heightMeters * heightMeters);

        // Determine weight status based on the given BMI table
        String status;
        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi < 25.0) {
            // Covers 18.5 - 24.9 (including fractional values like 24.94)
            status = "Normal";
        } else if (bmi < 40.0) {
            // Covers 25.0 - 39.9 (including fractional values like 39.94)
            status = "Overweight";
        } else {
            // Covers >= 40.0
            status = "Obese";
        }

        // Display the BMI and corresponding status
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.println("Status: " + status);

        // Close the Scanner to release the input stream
        input.close();
    }
}

