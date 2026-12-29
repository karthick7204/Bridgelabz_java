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

// Contract for vehicles carrying rental insurance
interface Insurable {
    double calculateInsurance(int days);
    String getInsuranceDetails();
}

abstract class Vehicle implements Insurable {
    private final String vehicleNumber;
    private String type;
    private double rentalRate;
    private String policyNumber; // Encapsulated sensitive policy identifier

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

    public void setRentalRate(double rentalRate) {
        if (rentalRate < 0) {
            throw new IllegalArgumentException("Rental rate cannot be negative.");
        }
        this.rentalRate = rentalRate;
    }

    public void setPolicyNumber(String policyNumber) {
        if (policyNumber == null || policyNumber.isBlank()) {
            throw new IllegalArgumentException("Policy number cannot be blank.");
        }
        this.policyNumber = policyNumber.trim();
    }

    // Masks policy number so raw IDs are not leaked in logs
    @Override
    public String getInsuranceDetails() {
        String tail = policyNumber.length() >= 4
                ? policyNumber.substring(policyNumber.length() - 4)
                : policyNumber;
        return "Policy ending in " + tail;
    }

    public abstract double calculateRentalCost(int days);
}

class Car extends Vehicle {
    Car(String number, double rate, String policy) {
        super(number, "Car", rate, policy);
    }

    @Override
    public double calculateRentalCost(int days) {
        return getRentalRate() * days;
    }

    @Override
    public double calculateInsurance(int days) {
        return 300.0 * days;
    }
}

class Bike extends Vehicle {
    Bike(String number, double rate, String policy) {
        super(number, "Bike", rate, policy);
    }

    @Override
    public double calculateRentalCost(int days) {
        return getRentalRate() * days * 0.9;
    }

    @Override
    public double calculateInsurance(int days) {
        return 100.0 * days;
    }
}

class Truck extends Vehicle {
    Truck(String number, double rate, String policy) {
        super(number, "Truck", rate, policy);
    }

    @Override
    public double calculateRentalCost(int days) {
        return getRentalRate() * days * 1.2;
    }

    @Override
    public double calculateInsurance(int days) {
        return 700.0 * days;
    }
}

public class VehicleRentalSystem {
    public static void main(String[] args) {
        int days = 3;
        List<Vehicle> fleet = new ArrayList<>();
        fleet.add(new Car("TN19AB1111", 2000.0, "POL-CAR-9876"));
        fleet.add(new Bike("TN19CD2222", 600.0, "POL-BIKE-4321"));
        fleet.add(new Truck("TN19EF3333", 4500.0, "POL-TRK-5555"));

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
