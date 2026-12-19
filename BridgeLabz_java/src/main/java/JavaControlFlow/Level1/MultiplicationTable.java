package main.java.JavaControlFlow.Level1;

import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) throws InterruptedException {
        Scanner input = new Scanner(System.in);

        // Prompt the user and read the starting countdown value
        System.out.print("enter the number: ");
        int number = input.nextInt();

        // Count down from the entered value to 1
        if(number >=6 && number <=9) {
            for (int i = 1; i <= 10; i++) {
                // Print the current countdown step
                int multiple = number * i;
                System.out.println(number + "*" + i + "=" + multiple);
            }
        }else{
            System.out.println("enter a number between 6 to 9");
        }

        // Close the Scanner to release the input stream
        input.close();
    }
}
