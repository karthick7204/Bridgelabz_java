package main.java.JavaProgrammingElements.level1;
/*
 * Author: Karthick Raja
 * Date: December 17, 2026
 * Program: EarthVolume
 *
 * Explanation:
 * This program computes the volume of Earth modeled as a sphere using its
 * radius (6378.0 km) and the formula (4.0 / 3.0) * Math.PI * radiusKm^3,
 * converts the result from cubic kilometers to cubic miles by dividing by
 * 1.6^3, and prints both volumes to the console.
 */
public class EarthVolume {
    public static void main(String[] args) {
        // Radius of Earth in kilometers and conversion factor (1 mile = 1.6 km)
        double radiusKm = 6378.0;
        double kmPerMile = 1.6;

        // Volume of a sphere in cubic kilometers
        double volumeKm3 = (4.0 / 3.0) * Math.PI * Math.pow(radiusKm, 3);

        // Convert cubic kilometers to cubic miles
        double volumeMiles3 = volumeKm3 / Math.pow(kmPerMile, 3);

        // Display the result
        System.out.println(
                "The volume of earth in cubic kilometers is " + volumeKm3 +
                        " and cubic miles is " + volumeMiles3
        );
    }
}
