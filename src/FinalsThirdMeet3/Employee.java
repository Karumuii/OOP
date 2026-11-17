package FinalsThirdMeet3;

public class Employee {
   
    String name;
    String EmployeeType;
    
    Employee(String name, String EmployeeType){
        this.EmployeeType = EmployeeType;
        this.name = name;
    }
    
    double CalculateSalary(){
        return 0;
    }
    
    void displayinfo(){
        System.out.println("Name: " + name);
        System.out.println("Employee Type: " + EmployeeType);
        System.out.println("Salary: PHP " + CalculateSalary());
    }
    
}




