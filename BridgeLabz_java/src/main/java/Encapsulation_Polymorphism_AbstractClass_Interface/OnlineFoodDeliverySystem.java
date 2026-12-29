package main.java.EncapsulationPolymorphismAbstractInterfaces;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: OnlineFoodDeliverySystem
 *
 * Explanation:
 * Demonstrates FoodItem abstraction, Discountable interface, encapsulated
 * order items, and polymorphic checkout calculation.
 */

import java.util.ArrayList;
import java.util.List;

// Interface contract for order-level discounts
interface Discountable {
    double applyDiscount(double subtotal); // Computes discount amount
    String getDiscountDetails();           // Describes active promo
}

abstract class FoodItem implements Discountable {
    private final String itemName; // Dish name
    private final double price;    // Unit price
    private final int quantity;    // Ordered quantity

    // Validates non-negative price and positive quantity
    FoodItem(String itemName, double price, int quantity) {
        if (price < 0 || quantity <= 0) {
            throw new IllegalArgumentException("Price must be >= 0 and quantity > 0.");
        }
        this.itemName = itemName;
        this.price = price;
        this.quantity = quantity;
    }

    public String getItemName() {
        return itemName;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void getItemDetails() {
        System.out.println(itemName + " x" + quantity + " @ " + price);
    }

    // Subclass-specific subtotal calculation
    public abstract double calculateTotalPrice();
}

class VegItem extends FoodItem {
    VegItem(String name, double price, int qty) {
        super(name, price, qty);
    }

    @Override
    public double calculateTotalPrice() {
        return getPrice() * getQuantity();
    }

    @Override
    public double applyDiscount(double subtotal) {
        return subtotal * 0.10; // 10% veg discount
    }

    @Override
    public String getDiscountDetails() {
        return "10% Veg Saver";
    }
}

class NonVegItem extends FoodItem {
    private static final double SURCHARGE_PER_UNIT = 25.0; // Extra prep/packaging charge

    NonVegItem(String name, double price, int qty) {
        super(name, price, qty);
    }

    @Override
    public double calculateTotalPrice() {
        return (getPrice() + SURCHARGE_PER_UNIT) * getQuantity();
    }

    @Override
    public double applyDiscount(double subtotal) {
        return subtotal * 0.05; // 5% promo discount
    }

    @Override
    public String getDiscountDetails() {
        return "5% Order Promo";
    }
}

public class OnlineFoodDeliverySystem {
    // Processes mixed VegItem and NonVegItem orders polymorphically
    public static double processOrder(List<FoodItem> order) {
        double grandTotal = 0.0;
        for (FoodItem item : order) {
            double subtotal = item.calculateTotalPrice();
            double discount = item.applyDiscount(subtotal);
            double net = subtotal - discount;
            grandTotal += net;
            System.out.println(item.getItemName() + " | Subtotal: " + subtotal
                    + " | Discount: -" + discount + " (" + item.getDiscountDetails() + ")"
                    + " | Net: " + net);
        }
        return grandTotal;
    }

    public static void main(String[] args) {
        List<FoodItem> order = new ArrayList<>();
        order.add(new VegItem("Paneer Bowl", 220.0, 2));
        order.add(new NonVegItem("Pepper Chicken Gravy", 280.0, 1));

        System.out.println("Grand Total: " + processOrder(order));
    }
}
