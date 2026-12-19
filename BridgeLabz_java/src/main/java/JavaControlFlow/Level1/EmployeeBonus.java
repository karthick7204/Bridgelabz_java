package main.java.JavaControlFlow.Level1;

import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("years of experience ");
        int yearsOfExperience = input.nextInt();
        System.out.print("current salary ");
        int salary= input.nextInt();
        double bonus = 0;
        if(yearsOfExperience > 5){
            bonus = salary * (5/100.0);
            System.out.println("The Bonus Amount is "+bonus);
        }else{
           System.out.println("no bonus");
        }

    }
}
