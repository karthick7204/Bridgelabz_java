package main.java.JavaProgrammingElements.level2;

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
