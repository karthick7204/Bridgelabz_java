package main.java.JavaClassAndObject.level2;
class CartItem{
    String ItemName;
    int price;
    int quantity;
    int cart;
    int totalCost;
    CartItem(String ItemName, int price, int quantity){
        this.ItemName = ItemName;
        this.price = price;
        this.quantity =quantity;
        this.cart += quantity;
        this.totalCost += price;
    }
    void addItem(int quantity , int price){
        this.cart += quantity;
        this.totalCost += price * quantity;
    }
    void removeItem(int quantity,int price){
        this.cart -= quantity;
        this.totalCost -= price * quantity;

    }
    void DisplayTotalCost(){
        System.out.println("total items in the cart: "+cart);
        System.out.println("total cost: "+totalCost);
    }
}
public class ShoppingCart {
    public static void main(String[] args){
       CartItem item1 = new CartItem("chicken",100,1);
       item1.DisplayTotalCost();

       item1.addItem(2,100);
       item1.DisplayTotalCost();

       item1.removeItem(1,100);
       item1.DisplayTotalCost();

    }
}
