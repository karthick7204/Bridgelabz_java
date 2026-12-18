package main.java.JavaProgrammingElements.level2;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: TravelDetails
 *
 * Explanation:
 * This program reads traveler and route city names plus segment distances and
 * travel time using Scanner, computes total distance across both legs, prints
 * the trip summary, and closes the Scanner stream.

 */
import java.util.Scanner;

public class TravelDetails {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read traveler name and city stops as full lines
        String name = input.nextLine();
        String fromCity = input.nextLine();
        String viaCity = input.nextLine();
        String toCity = input.nextLine();

        // Read segment distances (in miles) and time taken
        double fromToVia = input.nextDouble();
        double viaToFinalCity = input.nextDouble();
        double timeTaken = input.nextDouble();

        // Sum both legs of the trip to get total distance
        double totalDistance = fromToVia + viaToFinalCity;

        System.out.println("Traveler: " + name +
                " | Route: " + fromCity + " -> " + viaCity + " -> " + toCity +
                " | Total Distance: " + totalDistance + " miles" +
                " | Time Taken: " + timeTaken);

        input.close();
    }
}