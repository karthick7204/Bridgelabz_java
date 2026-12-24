package main.java.JavaClassAndObject.level2;

class Student {
    String name;
    int rollNumber;
    int marks;
    Student(String name,int rollNumber,int marks){
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }
    void DisplayStudentDetails(){
        System.out.println("student name: "+name);
        System.out.println("rollnumber: "+rollNumber);
        System.out.println("marks:"+marks);
        System.out.println("grade: "+CalculateGrade(marks));
    }
    String CalculateGrade(int marks){
        if (marks >= 90) {
            return "A+";
        } else if (marks >= 80) {
            return "A";
        } else if (marks >= 70) {
            return "B";
        } else if (marks >= 60) {
            return "C";
        } else if (marks >= 50) {
            return "D";
        } else {
            return "F";
        }
    }
}
public class SimulateStudentReport {
    public static void main(String[] args){
        Student student1 = new Student("karthick",23,91);
        student1.DisplayStudentDetails();
    }
}

