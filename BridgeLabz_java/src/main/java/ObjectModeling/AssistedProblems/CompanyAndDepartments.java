package main.java.ObjectModeling.AssistedProblems;

import java.util.ArrayList;
import java.util.List;

class Employee{
    String name;
    String role;

    Employee(String name,String role){
        this.name = name;
        this.role = role;
    }
    public void displayEmployee(){
        System.out.println("name:"+name+"role: "+role);
    }
}

class Departments{
    String deptName;
    List<Employee> employeeList;

    Departments(String deptName){
        this.deptName = deptName;
    }

    void addEmployee(String name,String role){
        employeeList.add(new Employee(name,role));
    }

    void display(){
        System.out.println("department name: "+deptName);
        for(Employee employee : employeeList){
            employee.displayEmployee();
        }


    }


    void clearEmployee(){
        employeeList.clear();
    }
}

class Company{
    String name;
    List<Departments> departmentsList;

    Company(String name){
      this.name = name;
    }

    Departments addDepartment(String deptName){
        Departments department = new Departments(deptName);
        departmentsList.add(department);
        return department;
    }

    void display() {
        System.out.println("Company: " + name + " (" + departmentsList.size() + " departments)");
        for (Departments dept : departmentsList) {
            dept.display();
        }
    }


    void deleteCompany(){
        for(Departments dept : departmentsList){
            dept.clearEmployee();
        }
        departmentsList.clear();
        System.out.println(name + " deleted along with all departments and employees.");
    }
}
public class CompanyAndDepartments {
    public static void main(String[] args){
        Company company = new Company("brideglabz");

        Departments dept = company.addDepartment("Backend");
        dept.addEmployee("karthick","software developement");
        dept.addEmployee("rajesh","backend engineer");

        Departments hr = company.addDepartment("hr department");
        hr.addEmployee("shabeek","Human resource");

        company.display();

        company.deleteCompany();
        company.display();

    }
}

