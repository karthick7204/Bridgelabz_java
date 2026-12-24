package main.java.JavaClassAndObject.level1;

class Circle {
    double radius;
    Circle(double radius){
        this.radius = radius;
    }
    public double CalculateArea(){
        return Math.PI * radius * radius;
    }
    public double CalculateCircumference(){
        return 2 * Math.PI * radius;
    }
    public void displayDetails(){
        System.out.println("radius: "+radius);
        System.out.println("Area: "+CalculateArea());
        System.out.println("circumference: "+CalculateCircumference());


    }

}
public class AreaOfCircle {
    public static void main(String[] args){
      Circle circle1 = new Circle(5.0);
      circle1.displayDetails();
    }
}
