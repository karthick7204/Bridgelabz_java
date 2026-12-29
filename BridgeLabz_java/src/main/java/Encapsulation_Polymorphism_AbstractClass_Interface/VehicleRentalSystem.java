package main.java.EncapsulationPolymorphismAbstractInterfaces;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: VehicleRentalSystem
 *
 * Explanation:
 * Models rental pricing via abstract Vehicle and insurance metadata via
 * Insurable, keeping policy numbers encapsulated inside private fields.
 */

import java.util.ArrayList;
import java.util.List;

// Interface contract for rental insurance calculations
interface Insurable {
    double calculateInsurance(int days); // Computes insurance cost for N days
    String getInsuranceDetails();        // Returns masked/safe policy summary
}

abstract class Vehicle implements Insurable {
    private final String vehicleNumber; // Immutable registration number
    private String type;                // Vehicle category label
    private double rentalRate;          // Base daily rental rate
    private String policyNumber;        // Encapsulated sensitive insurance policy ID

    // Constructor initializes and validates encapsulated state
    Vehicle(String vehicleNumber, String type, double rentalRate, String policyNumber) {
        this.vehicleNumber = vehicleNumber;
        setType(type);
        setRentalRate(rentalRate);
        setPolicyNumber(policyNumber);
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getRentalRate() {
        return rentalRate;
    }

    // Rejects negative daily rates
    public void setRentalRate(double rentalRate) {
        if (rentalRate < 0) {
            throw new IllegalArgumentException("Rental rate cannot be negative.");
        }
        this.rentalRate = rentalRate;
    }

    // Rejects blank policy numbers and trims whitespace
    public void setPolicyNumber(String policyNumber) {
        if (policyNumber == null || policyNumber.isBlank()) {
            throw new IllegalArgumentException("Policy number cannot be blank.");
        }
        this.policyNumber = policyNumber.trim();
    }

    // Masks policyNumber so only the last 4 characters are exposed
    @Override
    public String getInsuranceDetails() {
        String tail = policyNumber.length() >= 4
                ? policyNumber.substring(policyNumber.length() - 4)
                : policyNumber;
        return "Policy ending in " + tail;
    }

    // Subclass-specific rental cost formula
    public abstract double calculateRentalCost(int days);
}

class Car extends Vehicle {
    Car(String number, double rate, String policy) {
        super(number, "Car", rate, policy);
    }

    @Override
    public double calculateRentalCost(int days) {
        return getRentalRate() * days; // Standard daily rate
    }

    @Override
    public double calculateInsurance(int days) {
        return 300.0 * days; // Car insurance tier
    }
}

class Bike extends Vehicle {
    Bike(String number, double rate, String policy) {
        super(number, "Bike", rate, policy);
    }

    @Override
    public double calculateRentalCost(int days) {
        return getRentalRate() * days * 0.9; // 10% bike rental discount
    }

    @Override
    public double calculateInsurance(int days) {
        return 100.0 * days; // Bike insurance tier
    }
}

class Truck extends Vehicle {
    Truck(String number, double rate, String policy) {
        super(number, "Truck", rate, policy);
    }

    @Override
    public double calculateRentalCost(int days) {
        return getRentalRate() * days * 1.2; // 20% heavy-load surcharge
    }

    @Override
    public double calculateInsurance(int days) {
        return 700.0 * days; // Commercial truck insurance tier
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {
        int days = 3; // Rental duration for all vehicles
        List<Vehicle> fleet = new ArrayList<>();
        fleet.add(new Car("TN19AB1111", 2000.0, "POL-CAR-9876"));
        fleet.add(new Bike("TN19CD2222", 600.0, "POL-BIKE-4321"));
        fleet.add(new Truck("TN19EF3333", 4500.0, "POL-TRK-5555"));

        // Polymorphic loop computing rental + insurance totals
        for (Vehicle v : fleet) {
            double rental = v.calculateRentalCost(days);
            double insurance = v.calculateInsurance(days);
            System.out.println(v.getType() + " (" + v.getVehicleNumber() + ")"
                    + " | Rental: " + rental
                    + " | Insurance: " + insurance
                    + " | " + v.getInsuranceDetails()
                    + " | Total: " + (rental + insurance));
        }
    }
}
