package main.java.JavaClassAndObject.level1;

class Employee {
    String name;
    String id;
    int salary;

    Employee(String Name,String id,int salary){
        this.name = name;
        this.id = id;
        this.salary = salary;
    }
    public void DisplayDetails(){
        System.out.println("employee name: "+ name);
        System.out.println("employee id: "+id);
        System.out.println("employee salary: "+salary);


    }
}
public class EmployeeDetails {
    public static void main(String[] args){
       Employee employee1 = new Employee("karthick","444hhh",40000);
       employee1.DisplayDetails();
    }
}
