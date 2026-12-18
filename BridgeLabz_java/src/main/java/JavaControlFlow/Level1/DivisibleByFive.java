package main.java.JavaControlFlow.Level1;

import java.sql.SQLOutput;
import java.util.Scanner;

public class DivisibleByFive {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.print("number: ");
        int number = input.nextInt();
        System.out.print("is the number"+number+"divisible by 5 ? ");
        if(number % 5 ==0){
            System.out.print("YES");
        }else{
            System.out.print("NO");

        }
        input.close();
    }
}
