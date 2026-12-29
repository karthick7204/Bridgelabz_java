package main.java.Inheritance.HybridInheritance;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: RestaurantHybridSystem
 *
 * Explanation:
 * Demonstrates hybrid inheritance by combining Person superclass inheritance
 * with the Worker interface in Chef and Waiter.
 */

// Interface defining the common contract for restaurant workers
interface Worker {
    void performDuties();
}

class Person {
    // Shared identity fields inherited by staff classes
    protected final String name;
    protected final int id;

    // Initializes person name and employee ID
    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }
}

// Combines class inheritance (Person) with interface implementation (Worker)
class Chef extends Person implements Worker {
    // Chains to Person constructor
    Chef(String name, int id) {
        super(name, id);
    }

    // Implements Worker contract for kitchen duties
    @Override
    public void performDuties() {
        System.out.println("Chef " + name + " (#" + id + ") prepares dishes and manages the line.");
    }
}

// Combines class inheritance (Person) with interface implementation (Worker)
class Waiter extends Person implements Worker {
    // Chains to Person constructor
    Waiter(String name, int id) {
        super(name, id);
    }

    // Implements Worker contract for dining-floor duties
    @Override
    public void performDuties() {
        System.out.println("Waiter " + name + " (#" + id + ") takes orders and serves tables.");
    }
}

public class RestaurantHybridSystem {
    public static void main(String[] args) {
        // Mixed array testing both valid Workers and a non-Worker object
        Object[] team = { new Chef("Arun", 1), new Waiter("Divya", 2), "Guest" };

        // Guard with instanceof before casting to Worker and running duties
        for (Object member : team) {
            if (member instanceof Worker) {
                ((Worker) member).performDuties();
            } else {
                System.out.println("Skipped non-Worker: " + member);
            }
        }
    }
}
