package main.java.JavaProgrammingElements.level1;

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
