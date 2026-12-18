package main.java.JavaProgrammingElements.level1;

/*
 * Author: Karthick Raja
 * Date: December 17, 2026
 * Program: AverageMark
 *
 * Explanation:
 * This program initializes Sam's marks in Mathematics (94), Physics (95),
 * and Chemistry (96) as integer variables, computes their sum using the '+'
 * operator, calculates the integer average by dividing the total by 3 using
 * the '/' operator, and prints the resulting average percentage to the console.
 */
public class AverageMark {
    public static void main(String[] args){
        int maths = 94;
        int physics = 95;
        int chemistry = 96;
        //calculating the total marks using "+" operand
        int totalMarks = maths+physics+chemistry;

        //calculating average using "/" operand
        int average = totalMarks / 3;
        System.out.println("Average mark of sam in PCM is "+average +" %");
    }
}
