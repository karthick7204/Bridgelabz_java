package main.java.Inheritance.AssistedProblems;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: VehicleTransportSystem
 *
 * Explanation:
 * Demonstrates polymorphic dispatch over a Vehicle[] containing Car, Truck,
 * and Motorcycle instances, guarded by instanceof checks.
 */

class Vehicle {
    // Shared attributes inherited by all vehicle types
    protected final int maxSpeed;
    protected final String fuelType;

    // Base constructor setting speed and fuel type
    Vehicle(int maxSpeed, String fuelType) {
        this.maxSpeed = maxSpeed;
        this.fuelType = fuelType;
    }

    // Base info method overridden by subclasses for specialized output
    public void displayInfo() {
        System.out.println("Vehicle -> Max Speed: " + maxSpeed + " km/h | Fuel: " + fuelType);
    }
}

class Car extends Vehicle {
    // Car-specific attribute
    private final int seatCapacity;

    // Calls superclass constructor via super() and stores seat capacity
    Car(int maxSpeed, String fuelType, int seatCapacity) {
        super(maxSpeed, fuelType);
        this.seatCapacity = seatCapacity;
    }

    // Prints car details including seat capacity
    @Override
    public void displayInfo() {
        System.out.println("Car -> Max Speed: " + maxSpeed + " km/h | Fuel: " + fuelType
                + " | Seats: " + seatCapacity);
    }
}

class Truck extends Vehicle {
    // Truck-specific cargo capacity in tons
    private final double payloadTons;

    // Calls superclass constructor via super() and stores payload
    Truck(int maxSpeed, String fuelType, double payloadTons) {
        super(maxSpeed, fuelType);
        this.payloadTons = payloadTons;
    }

    // Prints truck details including payload capacity
    @Override
    public void displayInfo() {
        System.out.println("Truck -> Max Speed: " + maxSpeed + " km/h | Fuel: " + fuelType
                + " | Payload: " + payloadTons + "t");
    }
}

class Motorcycle extends Vehicle {
    // Motorcycle-specific ABS brake flag
    private final boolean hasAbs;

    // Calls superclass constructor via super() and stores ABS flag
    Motorcycle(int maxSpeed, String fuelType, boolean hasAbs) {
        super(maxSpeed, fuelType);
        this.hasAbs = hasAbs;
    }

    // Prints motorcycle details including ABS status
    @Override
    public void displayInfo() {
        System.out.println("Motorcycle -> Max Speed: " + maxSpeed + " km/h | Fuel: " + fuelType
                + " | ABS: " + hasAbs);
    }
}

public class VehicleTransportSystem {
    public static void main(String[] args) {
        // Store multiple subclasses inside a single Vehicle[] for polymorphism
        Vehicle[] fleet = {
                new Car(180, "Petrol", 5),
                new Truck(110, "Diesel", 18.5),
                new Motorcycle(145, "Petrol", true)
        };

        // Guard each element with instanceof before dynamic method dispatch
        for (Object item : fleet) {
            if (item instanceof Vehicle) {
                ((Vehicle) item).displayInfo();
            }
        }
    }
}
