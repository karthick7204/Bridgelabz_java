package main.java.JavaProgrammingElements.level1;

public class AverageMark {
    public static void main(String[] args){
        int maths = 94;
        int physics = 95;
        int chemistry = 96;

        int totalMarks = maths+physics+chemistry;

        int average = totalMarks / 3;
        System.out.println("Average mark of sam in PCM is "+average +" %");
    }
}
