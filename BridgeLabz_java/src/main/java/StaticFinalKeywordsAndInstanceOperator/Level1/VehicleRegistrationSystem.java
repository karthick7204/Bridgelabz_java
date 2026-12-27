package main.java.StaticFinalKeywordsAndInstanceOperator.Level1;
/*
 * Author: Karthick Raja
 * Date: December 27, 2026
 * Program: VehicleRegistrationSystem
 *
 * Explanation:
 * Defines a Vehicle class demonstrating static members (registrationFee,
 * updateRegistrationFee), a final registrationNumber field, 'this' for
 * constructor initialization, and an 'instanceof' check before displaying
 * registration details in VehicleRegistrationSystem.
 */

class Vehicle {
    // Static registration fee shared across all Vehicle instances
    static double registrationFee = 2500.0;

    // Immutable registration number uniquely identifying each vehicle
    final String registrationNumber;

    // Instance fields unique to each vehicle
    String ownerName;
    String vehicleType;

    // Parameterized constructor using 'this' to resolve parameter/field shadowing
    public Vehicle(String ownerName, String vehicleType, String registrationNumber) {
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
        this.registrationNumber = registrationNumber;
    }

    // Static method updating the shared registration fee for all vehicles
    public static void updateRegistrationFee(double newFee) {
        if (newFee < 0) {
            throw new IllegalArgumentException("Registration fee cannot be negative.");
        }
        registrationFee = newFee;
    }

    // Displays vehicle details alongside the current shared registration fee
    public void displayRegistrationDetails() {
        System.out.println("Reg Number: " + registrationNumber
                + " | Owner: " + ownerName
                + " | Type: " + vehicleType
                + " | Fee: " + registrationFee);
    }
}

public class VehicleRegistrationSystem {
    // Checks runtime type via instanceof before casting and displaying details
    public static void displayIfVehicle(Object obj) {
        if (obj instanceof Vehicle) {
            Vehicle vehicle = (Vehicle) obj;
            vehicle.displayRegistrationDetails();
        } else {
            System.out.println("Provided object is not an instance of Vehicle.");
        }
    }

    public static void main(String[] args) {
        // Register two vehicles with unique final registration numbers
        Vehicle v1 = new Vehicle("Karthick Raja", "Car", "TN19AB1234");
        Vehicle v2 = new Vehicle("Kishore", "Motorcycle", "TN19CD5678");

        // Display initial registrations using instanceof guards
        displayIfVehicle(v1);
        displayIfVehicle(v2);
        displayIfVehicle("Not a vehicle");

        // Update the shared registration fee and verify both records reflect it
        Vehicle.updateRegistrationFee(3200.0);
        System.out.println("\nAfter updating registration fee:");
        displayIfVehicle(v1);
        displayIfVehicle(v2);
    }
}
