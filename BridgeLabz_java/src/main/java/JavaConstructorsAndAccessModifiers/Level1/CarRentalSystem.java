package main.java.JavaConstructorsAndAccessModifiers.Level1;
/*
 * Author: Karthick Raja
 * Date: December 25, 2026
 * Program: CarRentalSystem
 *
 * Explanation:
 * Defines a CarRental class with customer, vehicle, duration, and daily rate
 * fields, default and parameterized constructors, a total-cost calculation,
 * and a display method, then tests a booking in CarRentalSystem.main().
 */

class CarRental {
    // Attributes representing the rental booking and pricing
    String customerName;
    String carModel;
    int rentalDays;
    int costPerDay;

    // Default constructor setting fallback booking values
    public CarRental() {
        this.customerName = "Unknown";
        this.carModel = "Standard";
        this.rentalDays = 1;
        this.costPerDay = 1000;
    }

    // Parameterized constructor initializing all rental attributes
    CarRental(String customerName, String carModel, int rentalDays, int costPerDay) {
        this.customerName = customerName;
        this.carModel = carModel;
        this.rentalDays = rentalDays;
        this.costPerDay = costPerDay;
    }

    // Computes total rental cost from days and daily rate
    int calculateTotalCost() {
        return rentalDays * costPerDay;
    }

    // Prints booking summary including calculated total cost
    void display() {
        System.out.println("Customer: " + customerName
                + " | Car Model: " + carModel
                + " | Days: " + rentalDays
                + " | Daily Rate: " + costPerDay
                + " | Total Cost: " + calculateTotalCost());
    }
}

public class CarRentalSystem {
    public static void main(String[] args) {
        // Create a rental booking using the parameterized constructor and print details
        CarRental customer1 = new CarRental("karthick", "porche", 4, 1000);
        customer1.display();
    }
}
