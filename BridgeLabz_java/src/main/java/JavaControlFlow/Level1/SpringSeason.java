package main.java.JavaControlFlow.Level1;

import java.util.Scanner;

public class SpringSeason {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        // Prompt the user and read an integer
        System.out.print("enter the date: ");
        int date = input.nextInt();
        System.out.print("enter the month: ");
        int month = input.nextInt();

        boolean isSpring =
                (month == 3 && date>=20 && date <=31) ||
                (month == 4 && date>=1 && date <=30) ||
                (month == 5 && date>=1 && date <=31) ||
                (month == 6 && date>=1 && date <=20);

        if(isSpring){
            System.out.println("Its a spring season");
        }else{
            System.out.println("Not a spring season");
        }


    }
}
