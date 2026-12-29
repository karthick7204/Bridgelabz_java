package main.java.ObjectModeling.SelfProblems;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: EcommerceOrderDemo
 *
 * Explanation:
 * Demonstrates Customer -> Order association and Order -> Product aggregation,
 * computing totals across aggregated products.
 */

import java.util.ArrayList;
import java.util.List;

class Product {
    private final String productId; // Product ID
    private final String name;      // Product name
    private final double price;     // Unit price

    Product(String productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }
}

class Order {
    private final String orderId;   // Order identifier
    private final Customer customer; // Associated customer
    private final List<Product> products = new ArrayList<>(); // Aggregated products

    Order(String orderId, Customer customer) {
        this.orderId = orderId;
        this.customer = customer;
    }

    // Adds a Product reference after instanceof guard
    public void addProduct(Object obj) {
        if (!(obj instanceof Product)) {
            System.out.println("Skipped: not a valid Product.");
            return;
        }
        products.add((Product) obj);
    }

    // Sums prices of all products in this order
    public double calculateTotal() {
        double total = 0.0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    public void displayOrder() {
        System.out.println("Order [" + orderId + "] for " + customer.getName()
                + " | Items: " + products.size()
                + " | Total: " + calculateTotal());
        for (Product p : products) {
            System.out.println("  - " + p.getName() + " (" + p.getPrice() + ")");
        }
    }
}

class Customer {
    private final String customerId; // Customer ID
    private final String name;       // Customer name
    private final List<Order> orders = new ArrayList<>(); // Orders placed by customer

    Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
    }

    public String getName() {
        return name;
    }

    // Factory method creating and linking a new Order for this Customer
    public Order placeOrder(String orderId) {
        Order order = new Order(orderId, this);
        orders.add(order);
        return order;
    }

    public void viewOrders() {
        System.out.println("Customer: " + name + " (" + customerId + ") -> Orders:");
        for (Order o : orders) {
            o.displayOrder();
        }
    }
}

public class EcommerceOrderDemo {
    public static void main(String[] args) {
        Product keyboard = new Product("P-1", "Mechanical Keyboard", 4500.0);
        Product mouse = new Product("P-2", "Wireless Mouse", 1800.0);
        Product monitor = new Product("P-3", "27-inch Monitor", 22000.0);

        Customer customer = new Customer("C-101", "Karthick Raja");

        Order order1 = customer.placeOrder("ORD-5001");
        order1.addProduct(keyboard);
        order1.addProduct(mouse);

        Order order2 = customer.placeOrder("ORD-5002");
        order2.addProduct(monitor);

        customer.viewOrders();
    }
}
