package java.JavaMethods.level1;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: WindChillCalculator
 *
 * Explanation:
 * This program reads temperature and wind speed using Scanner, computes the
 * wind chill temperature using an instance method and Math.pow, prints the
 * result, and closes the Scanner stream.
 */
import java.util.Scanner;

public class WindChillCalculator {
    public double calculateWindChill(double temperature, double windSpeed) {
        return 35.74 + 0.6215 * temperature
                + (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter temperature (in Fahrenheit): ");
        double temperature = input.nextDouble();

        System.out.print("Enter wind speed (in mph): ");
        double windSpeed = input.nextDouble();

        WindChillCalculator calculator = new WindChillCalculator();
        double windChill = calculator.calculateWindChill(temperature, windSpeed);
        System.out.println("Wind Chill Temperature: " + windChill);

        input.close();
    }
}
