package main.java.JavaProgrammingElements.level1;
/*
 * Author: Karthick Raja
 * Date: December 17, 2026
 * Program: FindAge
 *
 * Explanation:
 * This program initializes Harry's birth year (2000) and the target year
 * (2024), calculates his age by subtracting birthYear from currentYear, and
 * prints the result to the console.
 */
public class FindAge {
    public static void main(String[] args){

        int birthYear = 2000;

        int currentYear = 2024;

        int age = currentYear - birthYear;

        System.out.println("Harry's age in 2024 is "+ age);
    }
}
