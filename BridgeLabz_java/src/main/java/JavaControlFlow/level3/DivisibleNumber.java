package main.java.JavaControlFlow.level3;

import java.util.Scanner;

public class DivisibleNumber {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        int number = input.nextInt();
        int number_copy = number;
        int sum = 0;

        while(number_copy != 0){
            int temp = number_copy % 10;
            number_copy = number_copy / 10;
            sum += temp;
        }
        if(number % sum == 0){
            System.out.println("harshad number");
        }else{
            System.out.println("its not harshad number");

        }
    }
}
