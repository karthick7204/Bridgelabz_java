package main.java.JavaProgrammingElements.level2;
/*
 * Author: Karthick Raja
 * Date: December 18, 2026
 * Program: DivideChocolates
 *
 * Explanation:
 * This program reads the total number of chocolates and children using Scanner,
 * computes each child's equal share via integer division and the leftover via
 * modulo, displays the results, and closes the Scanner stream.
 */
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
