package main.java.Inheritance.MultilevelInheritance;
/*
 * Author: Karthick Raja
 * Date: December 29, 2026
 * Program: RetailOrderManagement
 *
 * Explanation:
 * Demonstrates multilevel inheritance across Order -> ShippedOrder ->
 * DeliveredOrder, overriding getOrderStatus() at each stage.
 */

class Order {
    // Level 1 base attributes for every order
    protected final String orderId;
    protected final String orderDate;

    // Initializes basic order details
    Order(String orderId, String orderDate) {
        this.orderId = orderId;
        this.orderDate = orderDate;
    }

    // Status message for a newly placed order
    public String getOrderStatus() {
        return "Order [" + orderId + "] placed on " + orderDate + " -> Status: PLACED";
    }
}

class ShippedOrder extends Order {
    // Level 2 attribute added once the order ships
    protected final String trackingNumber;

    // Chains to Order constructor and records tracking number
    ShippedOrder(String orderId, String orderDate, String trackingNumber) {
        super(orderId, orderDate);
        this.trackingNumber = trackingNumber;
    }

    // Overrides status for shipped orders
    @Override
    public String getOrderStatus() {
        return "Order [" + orderId + "] -> Status: SHIPPED (Tracking: " + trackingNumber + ")";
    }
}

class DeliveredOrder extends ShippedOrder {
    // Level 3 attribute added upon final delivery
    private final String deliveryDate;

    // Chains to ShippedOrder constructor and records delivery date
    DeliveredOrder(String orderId, String orderDate, String trackingNumber, String deliveryDate) {
        super(orderId, orderDate, trackingNumber);
        this.deliveryDate = deliveryDate;
    }

    // Overrides status for delivered orders
    @Override
    public String getOrderStatus() {
        return "Order [" + orderId + "] -> Status: DELIVERED on " + deliveryDate
                + " (Tracking: " + trackingNumber + ")";
    }
}

public class RetailOrderManagement {
    public static void main(String[] args) {
        // Store all three lifecycle stages in a single Order[] array
        Order[] orders = {
                new Order("ORD-1", "2026-12-20"),
                new ShippedOrder("ORD-2", "2026-12-21", "TRK-991"),
                new DeliveredOrder("ORD-3", "2026-12-22", "TRK-992", "2026-12-26")
        };

        // Guard with instanceof before printing each level's status
        for (Object item : orders) {
            if (item instanceof Order) {
                System.out.println(((Order) item).getOrderStatus());
            }
        }
    }
}
