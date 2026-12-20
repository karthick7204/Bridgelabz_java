package main.java.JavaControlFlow.level3;

import java.util.Scanner;

public class SwitchCalculator {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        double first= input.nextDouble();
        double second = input.nextDouble();
        String operand = input.nextLine();

        switch(operand){
            case "+":
                System.out.println("result: "+(first + second));
                break;
            case "-":
                System.out.println("result: "+(first-second));
                break;
            case "*":
                System.out.println("result: "+(first*second));
                break;
            case "/":
                if(second !=0){
                    System.out.println("result: "+(first/second));
                }else{
                    System.out.println("cannot divisible by zero");
                }

        }
    }
}
