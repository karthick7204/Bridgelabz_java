package main.java.JavaConstructorsAndAccessModifiers.Level1;
/*
 * Author: Karthick Raja
 * Date: December 25, 2026
 * Program: Circle
 *
 * Explanation:
 * Defines a Circle class with a radius attribute using constructor chaining
 * (this(...)) to initialize default and user-provided values, along with a
 * display method and a main() test.
 */
import java.util.Scanner;

public class Circle {
    double radius;

    // Default constructor chaining to the parameterized constructor
    public Circle() {
        this(1.0);
    }

    // Parameterized constructor initializing radius
    public Circle(double radius) {
        this.radius = radius;
    }

    // Display circle radius
    public void displayRadius() {
        System.out.println("Radius: " + radius);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Test default constructor (chained to Circle(1.0))
        Circle defaultCircle = new Circle();
        defaultCircle.displayRadius();

        // Test parameterized constructor with user input
        System.out.print("Enter radius: ");
        double userRadius = input.nextDouble();
        Circle customCircle = new Circle(userRadius);
        customCircle.displayRadius();

        // Close Scanner to release the input stream
        input.close();
    }
}
