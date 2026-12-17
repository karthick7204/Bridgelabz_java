package main.java.JavaProgrammingElements.level2;

import java.util.Scanner;

public class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Read base salary and bonus amount
        double salary = input.nextDouble();
        double bonus = input.nextDouble();

        // Total income is the sum of salary and bonus
        double totalIncome = salary + bonus;

        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus +
                ". Hence Total Income is INR " + totalIncome);

        input.close();
    }
}
