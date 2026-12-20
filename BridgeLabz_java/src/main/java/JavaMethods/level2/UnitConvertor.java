package main.java.JavaMethods.Level2;
/*
 * Author: Karthick Raja
 * Date: December 20, 2026
 * Program: UnitConvertor
 *
 * Explanation:
 * Utility class providing static unit-conversion methods for distance,
 * length, temperature, weight, and volume, plus a main method to test them.
 */
public class UnitConvertor {
    // Problem 4: Convert kilometers to miles
    public static double convertKmToMiles(double km) {
        double km2miles = 0.621371;
        return km * km2miles;
    }

    // Problem 4: Convert miles to kilometers
    public static double convertMilesToKm(double miles) {
        double miles2km = 1.60934;
        return miles * miles2km;
    }

    // Problem 4: Convert meters to feet
    public static double convertMetersToFeet(double meters) {
        double meters2feet = 3.28084;
        return meters * meters2feet;
    }

    // Problem 4: Convert feet to meters
    public static double convertFeetToMeters(double feet) {
        double feet2meters = 0.3048;
        return feet * feet2meters;
    }

    // Problem 5: Convert yards to feet
    public static double convertYardsToFeet(double yards) {
        double yards2feet = 3;
        return yards * yards2feet;
    }

    // Problem 5: Convert feet to yards
    public static double convertFeetToYards(double feet) {
        double feet2yards = 0.333333;
        return feet * feet2yards;
    }

    // Problem 5: Convert meters to inches
    public static double convertMetersToInches(double meters) {
        double meters2inches = 39.3701;
        return meters * meters2inches;
    }

    // Problem 5: Convert inches to meters
    public static double convertInchesToMeters(double inches) {
        double inches2meters = 0.0254;
        return inches * inches2meters;
    }

    // Problem 5: Convert inches to centimeters
    public static double convertInchesToCm(double inches) {
        double inches2cm = 2.54;
        return inches * inches2cm;
    }

    // Problem 6: Convert Fahrenheit to Celsius using floating-point division
    public static double convertFarhenheitToCelsius(double farhenheit) {
        double farhenheit2celsius = (farhenheit - 32) * 5.0 / 9.0;
        return farhenheit2celsius;
    }

    // Problem 6: Convert Celsius to Fahrenheit using floating-point division
    public static double convertCelsiusToFarhenheit(double celsius) {
        double celsius2farhenheit = (celsius * 9.0 / 5.0) + 32;
        return celsius2farhenheit;
    }

    // Problem 6: Convert pounds to kilograms
    public static double convertPoundsToKilograms(double pounds) {
        double pounds2kilograms = 0.453592;
        return pounds * pounds2kilograms;
    }

    // Problem 6: Convert kilograms to pounds
    public static double convertKilogramsToPounds(double kilograms) {
        double kilograms2pounds = 2.20462;
        return kilograms * kilograms2pounds;
    }

    // Problem 6: Convert gallons to liters
    public static double convertGallonsToLiters(double gallons) {
        double gallons2liters = 3.78541;
        return gallons * gallons2liters;
    }

    // Problem 6: Convert liters to gallons
    public static double convertLitersToGallons(double liters) {
        double liters2gallons = 0.264172;
        return liters * liters2gallons;
    }

    public static void main(String[] args) {
        // Sample calls to verify each conversion group
        System.out.println("10 km -> miles: " + convertKmToMiles(10));
        System.out.println("5 yards -> feet: " + convertYardsToFeet(5));
        System.out.println("98.6 F -> C: " + convertFarhenheitToCelsius(98.6));
    }
}
