package main.java.JavaClassAndObject.level1;

class Item {
    int itemCode;
    String itemName;
    int price;

    Item( int itemCode,
    String itemName,
    int price){
        this.itemCode =itemCode;
        this.itemName = itemName;
        this.price = price;
    }

    void diplayItemDetails(int quantity){
        System.out.println("item code : "+ itemCode);
        System.out.println("itemName: "+itemName);
        System.out.println("price: "+price);
        System.out.println("total cost: "+ CalculateTotalCost(quantity));
    }
    int CalculateTotalCost(int quantity){
        if(quantity <1){
            System.out.println("no items");
        }else{
            return price * quantity;
        }
        return 0;

    }
}
public class InventoryOfItems {
    public static void main(String[] args){
       Item item1 = new Item(4444,"groceries",200);
       item1.diplayItemDetails(5);
    }
}
