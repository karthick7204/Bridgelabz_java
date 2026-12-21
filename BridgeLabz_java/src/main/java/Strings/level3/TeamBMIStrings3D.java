package main.java.JavaStrings.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: TeamBMIStrings3D
 *
 * Explanation:
 * Reads weight (kg) and height (cm) for 10 members into a 10x2 double array,
 * computes BMI and weight status via methods returning 2D String arrays,
 * prints the results in tabular format, and closes the Scanner stream.
 */
import java.util.Scanner;

public class TeamBMIStrings3D {
    // Compute BMI and status for a single person -> {heightCm, weightKg, bmi, status}
    public static String[] computePersonBMI(double weightKg, double heightCm) {
        double heightMeters = heightCm / 100.0;
        double bmi = weightKg / (heightMeters * heightMeters);

        String status;
        if (bmi <= 18.4) {
            status = "Underweight";
        } else if (bmi <= 24.9) {
            status = "Normal";
        } else if (bmi <= 39.9) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        return new String[]{
                String.format("%.2f", heightCm),
                String.format("%.2f", weightKg),
                String.format("%.2f", bmi),
                status
        };
    }

    // Build 2D String table of [Height, Weight, BMI, Status] from 10x2 [weight, height] array
    public static String[][] buildBMITable(double[][] weightHeightData) {
        String[][] table = new String[weightHeightData.length][4];
        for (int i = 0; i < weightHeightData.length; i++) {
            double weight = weightHeightData[i][0];
            double height = weightHeightData[i][1];
            table[i] = computePersonBMI(weight, height);
        }
        return table;
    }

    // Display the 2D String array in tabular format
    public static void displayTable(String[][] table) {
        System.out.println("Member\tHeight(cm)\tWeight(kg)\tBMI\tStatus");
        System.out.println("--------------------------------------------------------");
        for (int i = 0; i < table.length; i++) {
            System.out.printf("%d\t%-10s\t%-10s\t%-6s\t%s%n",
                    (i + 1), table[i][0], table[i][1], table[i][2], table[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // 10 rows: column 0 = weight (kg), column 1 = height (cm)
        double[][] weightHeight = new double[10][2];

        // Collect inputs for all 10 team members
        for (int i = 0; i < 10; i++) {
            System.out.print("Enter weight (kg) for member " + (i + 1) + ": ");
            weightHeight[i][0] = input.nextDouble();

            System.out.print("Enter height (cm) for member " + (i + 1) + ": ");
            weightHeight[i][1] = input.nextDouble();
        }

        // Compute BMI table and display results
        String[][] bmiTable = buildBMITable(weightHeight);
        displayTable(bmiTable);

        // Close Scanner to release input stream
        input.close();
    }
}
