package main.java.Inheritance.HybridInheritance;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: VehicleHybridSystem
 *
 * Explanation:
 * Demonstrates hybrid inheritance where ElectricVehicle and PetrolVehicle
 * extend Vehicle, and PetrolVehicle additionally implements Refuelable.
 */

// Interface defining refueling behavior for fuel-based vehicles
interface Refuelable {
    void refuel();
}

class Vehicle {
    // Common attributes shared across all vehicle types
    protected final int maxSpeed;
    protected final String model;

    // Initializes max speed and model name
    Vehicle(int maxSpeed, String model) {
        this.maxSpeed = maxSpeed;
        this.model = model;
    }
}

class ElectricVehicle extends Vehicle {
    // Chains to Vehicle constructor
    ElectricVehicle(int maxSpeed, String model) {
        super(maxSpeed, model);
    }

    // EV-specific charging behavior (does not implement Refuelable)
    public void charge() {
        System.out.println("EV " + model + " (max " + maxSpeed + " km/h) is charging its battery.");
    }
}

// Inherits Vehicle attributes and adds Refuelable interface behavior
class PetrolVehicle extends Vehicle implements Refuelable {
    // Chains to Vehicle constructor
    PetrolVehicle(int maxSpeed, String model) {
        super(maxSpeed, model);
    }

    // Implements Refuelable contract for petrol vehicles
    @Override
    public void refuel() {
        System.out.println("Petrol vehicle " + model + " (max " + maxSpeed + " km/h) is refueling.");
    }
}

public class VehicleHybridSystem {
    public static void main(String[] args) {
        // Store both EV and petrol vehicles behind a base Vehicle[] reference
        Vehicle[] vehicles = {
                new ElectricVehicle(160, "Nexon EV"),
                new PetrolVehicle(190, "City VX")
        };

        // Route each vehicle to its matching capability via instanceof guards
        for (Vehicle v : vehicles) {
            if (v instanceof Refuelable) {
                ((Refuelable) v).refuel();
            } else if (v instanceof ElectricVehicle) {
                ((ElectricVehicle) v).charge();
            }
        }
    }
}
