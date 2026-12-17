package main.java.JavaProgrammingElements.level1;

import java.util.Scanner;

public class AreaOfTriangle {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Take base and height in inches from user
        System.out.print("Enter base (in inches): ");
        double base = input.nextDouble();

        System.out.print("Enter height (in inches): ");
        double height = input.nextDouble();

        // Calculate area in square inches and convert to square centimeters
        double areaSqInches = 0.5 * base * height;
        double cmPerInch = 2.54;
        double areaSqCm = areaSqInches * cmPerInch * cmPerInch;

        // Display results
        System.out.println(
                "The area of the triangle is " + areaSqInches +
                        " square inches and " + areaSqCm + " square centimeters"
        );

        input.close();

    }
}
