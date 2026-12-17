package main.java.JavaProgrammingElements.level2;

import java.util.Scanner;

public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read three integer operands
        int a = input.nextInt();
        int b = input.nextInt();
        int c = input.nextInt();

        // Operator precedence rule: '*', '/', '%' have higher precedence than '+' and '-'
        // Operators with equal precedence are evaluated from left to right
        int op1 = a + b * c; // Evaluates (b * c) first, then adds 'a'
        int op2 = a * b + c; // Evaluates (a * b) first, then adds 'c'
        int op3 = c + a / b; // Evaluates integer division (a / b) first, then adds 'c'
        int op4 = a % b + c; // Evaluates remainder (a % b) first, then adds 'c'

        System.out.println("The results of Int Operations are " + op1 + ", " + op2 + ", " + op3 + ", and " + op4);

        input.close();
    }
}
