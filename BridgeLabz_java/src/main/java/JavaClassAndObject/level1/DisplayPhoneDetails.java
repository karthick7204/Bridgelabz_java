package main.java.JavaClassAndObject.level1;


class MobilePhone {
    String brand;
    String modal;
    int price;

    MobilePhone(String brand,
    String modal,
    int price){
        this.brand = brand;
        this.modal = modal;
        this.price = price;
    }

    void DisplayDetails(){
        System.out.println("mobile brand: "+ brand);
        System.out.println("mobile modal: "+modal);
        System.out.println("mobile price: "+price);
    }
}
public class DisplayPhoneDetails {
    public static void main(String[]  args){
    MobilePhone mobile1 = new MobilePhone("samsung","S26",70000);
    mobile1.DisplayDetails();
    System.out.println("------------------");
    MobilePhone mobile2 = new MobilePhone("moto","G85",20000);
    mobile2.DisplayDetails();
    System.out.println("------------------");
    MobilePhone mobile3 = new MobilePhone("Apple","18 Pro Max",170000);
    mobile3.DisplayDetails();




    }
}
