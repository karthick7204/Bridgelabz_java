package main.java.JavaArrays.Level2;
/*
 * Explanation:
 * This program stores weight, height, and BMI for N persons in a 2D array
 * (validating positive inputs), stores weight status in a String array,
 * displays each person's record, and closes the Scanner stream.
 */
import java.util.Scanner;

public class TeamBMICalculator2D {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of persons: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Number of persons must be positive.");
            input.close();
            return;
        }

        // Columns: 0 = weight (kg), 1 = height (cm), 2 = BMI
        double[][] personData = new double[number][3];
        String[] weightStatus = new String[number];

        // Read positive weight and height values
        for (int i = 0; i < number; i++) {
            System.out.print("Enter weight (kg) for person " + (i + 1) + ": ");
            double weight = input.nextDouble();

            System.out.print("Enter height (cm) for person " + (i + 1) + ": ");
            double heightCm = input.nextDouble();

            if (weight <= 0 || heightCm <= 0) {
                System.out.println("Please enter positive values for weight and height.");
                i--;
                continue;
            }

            personData[i][0] = weight;
            personData[i][1] = heightCm;
        }

        // Compute BMI and assign status
        for (int i = 0; i < number; i++) {
            double heightMeters = personData[i][1] / 100.0;
            double bmi = personData[i][0] / (heightMeters * heightMeters);
            personData[i][2] = bmi;

            if (bmi <= 18.4) {
                weightStatus[i] = "Underweight";
            } else if (bmi < 25.0) {
                weightStatus[i] = "Normal";
            } else if (bmi < 40.0) {
                weightStatus[i] = "Overweight";
            } else {
                weightStatus[i] = "Obese";
            }
        }

        // Display results
        for (int i = 0; i < number; i++) {
            System.out.printf("Person %d -> Height: %.2f cm, Weight: %.2f kg, BMI: %.2f, Status: %s%n",
                    i + 1, personData[i][1], personData[i][0], personData[i][2], weightStatus[i]);
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
