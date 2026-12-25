package main.java.JavaConstructorsAndAccessModifiers.InstanceVsClassVariableAndMethods;
class Product {
    // Instance variables unique to each Product object
    String productName;
    double price;

    // Class (static) variable shared among all Product instances
    static int totalProducts = 0;

    // Parameterized constructor initializing product details and incrementing total count
    public Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
        totalProducts++;
    }

    // Instance method to display details of a specific product
    public void displayProductDetails() {
        System.out.println("Product: " + productName + " | Price: " + price+"Total Products Created: " + totalProducts);
    }
    public static void displayTotalProducts() {
        System.out.println("Total Products Created: " + totalProducts);
    }

}
public class ProductInventory {

    public static void main(String[] args){
        // Create Product instances
        Product p1 = new Product("Laptop", 55000.0);
        p1.displayProductDetails();

        Product p2 = new Product("Wireless Mouse", 750.0);
        Product p3 = new Product("Keyboard", 1500.0);

        // Display individual product details using the instance method
        p2.displayProductDetails();
        p3.displayProductDetails();

        Product.displayTotalProducts();


    }
}
