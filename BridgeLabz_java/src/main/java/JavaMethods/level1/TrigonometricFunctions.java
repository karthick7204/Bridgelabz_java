package java.JavaMethods.level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: TrigonometricFunctions
 *
 * Explanation:
 * This program reads an angle in degrees using Scanner, converts it to radians
 * inside calculateTrigonometricFunctions, computes sine, cosine, and tangent
 * using Math methods, prints the values, and closes the Scanner stream.
 */
import java.util.Scanner;

public class TrigonometricFunctions {
    public double[] calculateTrigonometricFunctions(double angle) {
        double radians = Math.toRadians(angle);
        double sine = Math.sin(radians);
        double cosine = Math.cos(radians);
        double tangent = Math.tan(radians);
        return new double[]{sine, cosine, tangent};
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter angle in degrees: ");
        double angle = input.nextDouble();

        TrigonometricFunctions trig = new TrigonometricFunctions();
        double[] results = trig.calculateTrigonometricFunctions(angle);

        System.out.println("Sine: " + results[0]);
        System.out.println("Cosine: " + results[1]);
        System.out.println("Tangent: " + results[2]);

        input.close();
    }
}
