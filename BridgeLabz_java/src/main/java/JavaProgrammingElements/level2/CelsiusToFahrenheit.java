package main.java.JavaProgrammingElements.level2;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: CelsiusToFahrenheit
 *
 * Explanation:
 * This program reads a temperature in Celsius using Scanner, converts it to
 * Fahrenheit using floating-point division (9.0 / 5.0), prints both values,
 * and closes the Scanner stream.
 */
import java.util.Scanner;

public class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input temperature in Celsius
        double celsius = input.nextDouble();

        // Formula: (°C × 9/5) + 32 = °F
        // Use 9.0 / 5.0 so Java performs floating-point division rather than integer division
        double fahrenheitResult = (celsius * 9.0 / 5.0) + 32;

        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");

        input.close();
    }
}
