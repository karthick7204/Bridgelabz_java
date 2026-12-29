package main.java.EncapsulationPolymorphismAbstractInterfaces;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: RideHailingApplication
 *
 * Explanation:
 * Demonstrates RideVehicle abstraction, GPS telemetry interface,
 * encapsulated driver/location state, and polymorphic fare calculation.
 */

import java.util.ArrayList;
import java.util.List;

// Contract for live location tracking
interface GPS {
    String getCurrentLocation();
    void updateLocation(String newLocation);
}

abstract class RideVehicle implements GPS {
    private final String vehicleId;
    private String driverName;
    private double ratePerKm;
    private String currentLocation;

    RideVehicle(String vehicleId, String driverName, double ratePerKm, String initialLocation) {
        this.vehicleId = vehicleId;
        this.driverName = driverName;
        setRatePerKm(ratePerKm);
        updateLocation(initialLocation);
    }

    public String getVehicleId() {
        return vehicleId;
    }

    public String getDriverName() {
        return driverName;
    }

    public double getRatePerKm() {
        return ratePerKm;
    }

    public void setRatePerKm(double ratePerKm) {
        if (ratePerKm <= 0) {
            throw new IllegalArgumentException("Rate per km must be positive.");
        }
        this.ratePerKm = ratePerKm;
    }

    @Override
    public String getCurrentLocation() {
        return currentLocation;
    }

    @Override
    public void updateLocation(String newLocation) {
        if (newLocation == null || newLocation.isBlank()) {
            throw new IllegalArgumentException("Location cannot be blank.");
        }
        this.currentLocation = newLocation.trim();
    }

    public void getVehicleDetails() {
        System.out.println(getClass().getSimpleName() + " [" + vehicleId + "]"
                + " | Driver: " + driverName
                + " | Rate: " + ratePerKm + "/km"
                + " | Location: " + currentLocation);
    }

    public abstract double calculateFare(double distance);
}

class RideCar extends RideVehicle {
    RideCar(String id, String driver, double rate, String loc) {
        super(id, driver, rate, loc);
    }

    @Override
    public double calculateFare(double distance) {
        return 50.0 + (getRatePerKm() * distance);
    }
}

class RideBike extends RideVehicle {
    RideBike(String id, String driver, double rate, String loc) {
        super(id, driver, rate, loc);
    }

    @Override
    public double calculateFare(double distance) {
        return 15.0 + (getRatePerKm() * distance);
    }
}

class RideAuto extends RideVehicle {
    RideAuto(String id, String driver, double rate, String loc) {
        super(id, driver, rate, loc);
    }

    @Override
    public double calculateFare(double distance) {
        return 30.0 + (getRatePerKm() * distance);
    }
}

public class RideHailingApplication {
    // Polymorphic fare calculator across all ride vehicle subclasses
    public static void dispatchAndQuote(List<RideVehicle> rides, double distanceKm) {
        for (RideVehicle ride : rides) {
            ride.getVehicleDetails();
            System.out.println("  -> " + distanceKm + " km fare: " + ride.calculateFare(distanceKm));
        }
    }

    public static void main(String[] args) {
        List<RideVehicle> rides = new ArrayList<>();
        rides.add(new RideCar("CAB-1", "Senthil", 14.0, "Potheri"));
        rides.add(new RideBike("BIKE-2", "Murugan", 6.0, "Guduvancheri"));
        rides.add(new RideAuto("AUTO-3", "Kumar", 10.0, "Maraimalai Nagar"));

        rides.get(0).updateLocation("SRM Main Gate");
        dispatchAndQuote(rides, 12.5);
    }
}
