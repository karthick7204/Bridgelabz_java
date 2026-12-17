package main.java.JavaProgrammingElements.level2;

import java.util.Scanner;
public class QuotientAndRemainder {
   public static void main(String[]  args){
       Scanner input = new Scanner(System.in);
       int number1 = input.nextInt();

       int number2 = input.nextInt();

       int remainder = number1%number2;
       int quotient = number1 / number2;

       System.out.println("The Quotient is"+quotient+"and Remainder is"+remainder+"of two numbers"+number1+"and"+number2);
   }
}
