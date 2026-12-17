package main.java.JavaProgrammingElements.level2;

import java.util.Scanner;

public class DivideChocolates {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read total chocolates and total children
        int numberOfChocolates = input.nextInt();
        int numberOfChildren = input.nextInt();

        // Equal share per child via integer division; leftover via modulo operator
        int eachChildGets = numberOfChocolates / numberOfChildren;
        int remainingChocolates = numberOfChocolates % numberOfChildren;

        System.out.println("The number of chocolates each child gets is " + eachChildGets +
                " and the number of remaining chocolates are " + remainingChocolates);

        input.close();
    }
}