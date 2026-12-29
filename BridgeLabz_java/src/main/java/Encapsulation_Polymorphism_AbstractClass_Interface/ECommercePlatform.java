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

// Interface for categories that require tax calculation
interface Taxable {
    double calculateTax();    // Computes tax amount for the item
    String getTaxDetails();   // Describes the applicable tax rule
}

abstract class Product {
    private final int productId; // Immutable product identifier
    private String name;         // Product display name
    private double price;        // Base price before tax/discount

    // Constructor validates name and price through setters
    Product(int productId, String name, double price) {
        this.productId = productId;
        setName(name);
        setPrice(price);
    }

    // Getter for productId
    public int getProductId() {
        return productId;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Setter validating non-blank product name
    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Product name cannot be blank.");
        }
        this.name = name.trim();
    }

    // Getter for price
    public double getPrice() {
        return price;
    }

    // Setter rejecting negative prices
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    // Abstract discount policy defined by each product category
    public abstract double calculateDiscount();
}

class Electronics extends Product implements Taxable {
    Electronics(int productId, String name, double price) {
        super(productId, name, price);
    }

    // 10% discount on electronics
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.10;
    }

    // 18% GST on electronics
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

    // 15% discount on clothing
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.15;
    }

    // 5% GST on clothing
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

    // 5% discount on groceries; intentionally not Taxable
    @Override
    public double calculateDiscount() {
        return getPrice() * 0.05;
    }
}

public class ECommercePlatform {
    // Computes final price (price + tax - discount) polymorphically
    public static void printFinalPrices(List<Product> cart) {
        for (Product item : cart) {
            double discount = item.calculateDiscount(); // Polymorphic discount call
            double tax = 0.0;
            String taxInfo = "Tax-exempt";

            // Guard check: only taxable products implement Taxable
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
        // Cart mixing taxable and tax-exempt Product subclasses
        List<Product> cart = new ArrayList<>();
        cart.add(new Electronics(1, "Laptop", 80000.0));
        cart.add(new Clothing(2, "Jacket", 3000.0));
        cart.add(new Groceries(3, "Basmati Rice", 1200.0));

        printFinalPrices(cart);
    }
}
