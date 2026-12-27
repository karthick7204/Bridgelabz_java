package main.java.StaticFinalKeywordsAndInstanceOperator.Level1;
/*
 * Author: Karthick Raja
 * Date: December 27, 2026
 * Program: ShoppingCartSystem
 *
 * Explanation:
 * Defines a Product class demonstrating a shared static discount field and
 * updateDiscount() method, a final productId field, instance attributes
 * initialized with 'this' to resolve shadowing, and an instanceof check in
 * ShoppingCartSystem before displaying product details.
 */

class Product {
    // Shared discount percentage across all Product instances
    static int discount = 30;

    // Final product ID initialized once in the constructor
    final int productId;

    // Instance fields unique to each product
    String productName;
    int price;
    int quantity;

    // Parameterized constructor using 'this' to disambiguate fields and parameters
    Product(String productName, int price, int quantity, int productId) {
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
        this.productId = productId;
    }

    // Displays this product's details alongside the shared static discount
    void displayProductDetails() {
        System.out.println("product name: " + productName
                + " | price: " + price
                + " | product id: " + productId
                + " | quantity: " + quantity
                + " | discount: " + discount + "%"
        );
    }

    // Static method updating the shared discount for all products
    static void updateDiscount(int amount) {
        discount = amount;
    }
}

public class ShoppingCartSystem {
    // Checks runtime type via instanceof before casting and displaying details
    public static void printIfinstanceof(Object obj) {
        if (obj instanceof Product) {
            Product product = (Product) obj;
            product.displayProductDetails();
        } else {
            System.out.println("Provided object is not an instance of Product.");
        }
    }

    public static void main(String[] args) {
        // Create first product and display it with the initial 30% discount
        Product product1 = new Product("laptop", 80000, 6, 2);
        printIfinstanceof(product1);

        // Update the shared discount for all products
        Product.updateDiscount(50);

        // Create second product and verify it reflects the updated 50% discount
        Product product2 = new Product("ear pods", 2000, 4, 5);
        printIfinstanceof(product2);
    }
}
