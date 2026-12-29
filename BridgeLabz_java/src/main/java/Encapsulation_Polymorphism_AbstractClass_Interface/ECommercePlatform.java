package main.java.EncapsulationPolymorphismAbstractInterfaces;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: ECommercePlatform
 *
 * Explanation:
 * Demonstrates Product abstraction, Taxable interface integration,
 * encapsulated pricing fields, and polymorphic final-price calculation.
 */

import java.util.ArrayList;
import java.util.List;

// Contract for taxable product categories
interface Taxable {
    double calculateTax();
    String getTaxDetails();
}

abstract class Product {
    private final int productId;
    private String name;
    private double price;

    Product(int productId, String name, double price) {
        this.productId = productId;
        setName(name);
        setPrice(price);
    }

    public int getProductId() {
        return productId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be blank.");
        }
        this.name = name.trim();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    public abstract double calculateDiscount();
}

class Electronics extends Product implements Taxable {
    Electronics(int productId, String name, double price) {
        super(productId, name, price);
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.10;
    }

    @Override
    public double calculateTax() {
        return getPrice() * 0.18;
    }

    @Override
    public String getTaxDetails() {
        return "GST 18%";
    }
}

class Clothing extends Product implements Taxable {
    Clothing(int productId, String name, double price) {
        super(productId, name, price);
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.15;
    }

    @Override
    public double calculateTax() {
        return getPrice() * 0.05;
    }

    @Override
    public String getTaxDetails() {
        return "GST 5%";
    }
}

class Groceries extends Product {
    Groceries(int productId, String name, double price) {
        super(productId, name, price);
    }

    @Override
    public double calculateDiscount() {
        return getPrice() * 0.05;
    }
}

public class ECommercePlatform {
    // Computes price + tax - discount polymorphically
    public static void printFinalPrices(List<Product> cart) {
        for (Product item : cart) {
            double discount = item.calculateDiscount();
            double tax = 0.0;
            String taxInfo = "Tax-exempt";

            // Only taxable products implement Taxable
            if (item instanceof Taxable) {
                Taxable taxable = (Taxable) item;
                tax = taxable.calculateTax();
                taxInfo = taxable.getTaxDetails();
            }

            double finalPrice = item.getPrice() + tax - discount;
            System.out.println(item.getName()
                    + " | Base: " + item.getPrice()
                    + " | Tax: " + tax + " (" + taxInfo + ")"
                    + " | Discount: " + discount
                    + " | Final: " + finalPrice);
        }
    }

    public static void main(String[] args) {
        List<Product> cart = new ArrayList<>();
        cart.add(new Electronics(1, "Laptop", 80000.0));
        cart.add(new Clothing(2, "Jacket", 3000.0));
        cart.add(new Groceries(3, "Basmati Rice", 1200.0));

        printFinalPrices(cart);
    }
}
