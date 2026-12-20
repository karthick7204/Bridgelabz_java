package main.java.JavaMethods.Level3;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: LineGeometry
 *
 * Explanation:
 * Reads two 2D points, calculates Euclidean distance using Math.pow and
 * Math.sqrt, and computes slope (m) and y-intercept (b) of the line[cite: 9].
 */
import java.util.Scanner;

public class LineGeometry {
    // Compute Euclidean distance between (x1, y1) and (x2, y2)
    public static double euclideanDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    // Return {slope m, y-intercept b} for y = m*x + b
    public static double[] lineEquation(double x1, double y1, double x2, double y2) {
        double m = (y2 - y1) / (x2 - x1);
        double b = y1 - m * x1;
        return new double[]{m, b};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read coordinates
        System.out.print("Enter x1, y1: ");
        double x1 = input.nextDouble();
        double y1 = input.nextDouble();

        System.out.print("Enter x2, y2: ");
        double x2 = input.nextDouble();
        double y2 = input.nextDouble();

        // Compute and display results
        double distance = euclideanDistance(x1, y1, x2, y2);
        System.out.println("Euclidean distance: " + distance);

        if (x2 == x1) {
            System.out.println("Vertical line: slope is undefined.");
        } else {
            double[] eq = lineEquation(x1, y1, x2, y2);
            System.out.println("Line equation: y = " + eq[0] + " * x + " + eq[1]);
        }

        input.close();
    }
}
