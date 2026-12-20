package main.java.JavaMethods.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: Quadratic
 *
 * Explanation:
 * This program reads coefficients a, b, and c using Scanner, computes real
 * roots of ax^2 + bx + c via a method using Math.pow and Math.sqrt, prints
 * the roots (or notes no real roots), and closes the Scanner stream.
 */
import java.util.Scanner;

public class Quadratic {
    // Method to compute the real roots of ax^2 + bx + c = 0
    public static double[] findRoots(double a, double b, double c) {
        // Avoid division by zero when 'a' is 0 (not quadratic)
        if (a == 0) {
            return new double[0];
        }

        // Compute discriminant: delta = b^2 - 4ac
        double delta = Math.pow(b, 2) - 4 * a * c;

        if (delta > 0) {
            // Two distinct real roots
            double sqrtDelta = Math.sqrt(delta);
            double root1 = (-b + sqrtDelta) / (2 * a);
            double root2 = (-b - sqrtDelta) / (2 * a);
            return new double[]{root1, root2};
        } else if (delta == 0) {
            // Exactly one real root
            double root = -b / (2 * a);
            return new double[]{root};
        } else {
            // Negative discriminant: no real roots
            return new double[0];
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read coefficients a, b, and c
        System.out.print("Enter a: ");
        double a = input.nextDouble();

        System.out.print("Enter b: ");
        double b = input.nextDouble();

        System.out.print("Enter c: ");
        double c = input.nextDouble();

        // Compute and display the roots based on array length
        double[] roots = findRoots(a, b, c);
        if (roots.length == 2) {
            System.out.println("Two real roots: " + roots[0] + " and " + roots[1]);
        } else if (roots.length == 1) {
            System.out.println("One real root: " + roots[0]);
        } else {
            System.out.println("No real roots.");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
