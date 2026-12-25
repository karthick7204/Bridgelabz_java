package main.java.JavaConstructorsAndAccessModifiers.InstanceVsClassVariableAndMethods;
/*
 * Author: Karthick Raja
 * Date: December 25, 2026
 * Program: VehicleRegistration
 *
 * Explanation:
 * Defines a Vehicle class with instance attributes (OwnerName, vehicleType)
 * and a shared static registrationfee field, along with an instance display
 * method and a static method to update the fee, then tests both in main().
 */

class Vehicle {
    // Instance variables unique to each Vehicle object
    String OwnerName;
    String vehicleType;

    // Class (static) variable shared across all Vehicle instances
    static int registrationfee = 2000;

    // Parameterized constructor initializing owner and vehicle type
    Vehicle(String OwnerName, String vehicleType) {
        this.OwnerName = OwnerName;
        this.vehicleType = vehicleType;
    }

    // Instance method displaying vehicle details and the current registration fee
    void displayVehicleDetails() {
        System.out.println("OwnerName: " + OwnerName + " | Vehicle type: " + vehicleType + " | RegistrationFee: " + registrationfee);
    }

    // Class (static) method updating the shared registration fee for all vehicles
    static void UpdateRegistrationFee(int updatedFee) {
        registrationfee = updatedFee;
    }
}

public class VehicleRegistration {
    public static void main(String[] args) {
        // Instantiate a vehicle and display initial details
        Vehicle vehicle1 = new Vehicle("karthick", "diesel vehicle");
        vehicle1.displayVehicleDetails();

        // Update the shared registration fee via the class and verify the output
        Vehicle.UpdateRegistrationFee(4000);
        vehicle1.displayVehicleDetails();
    }
}
