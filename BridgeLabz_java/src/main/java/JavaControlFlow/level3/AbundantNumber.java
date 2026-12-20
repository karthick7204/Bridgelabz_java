package main.java.JavaControlFlow.level3;

import java.util.Scanner;

public class AbundantNumber {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int sum =0;
        for(int i=1;i<number;i++){
            if(number % i==0){
                sum +=i;
            }
        }

        System.out.println("this is the sum "+sum);
        if(sum > number){
            System.out.println("Abundant number");
        }else{
            System.out.println("Not an Abundant number");
        }
    }
}
