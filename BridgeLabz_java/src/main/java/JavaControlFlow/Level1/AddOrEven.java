package java.JavaControlFlow.Level1;

import java.util.Scanner;

public class AddOrEven {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("number: ");
        int number = input.nextInt();

        for(int i =1;i<=number;i++){
            if(i %2==0){
                System.out.println("the number "+i+" is even");
            }else{
                System.out.println("the number "+i+" is odd");

            }
        }


    }
}
