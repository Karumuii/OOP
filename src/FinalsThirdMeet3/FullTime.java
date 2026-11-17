package FinalsThirdMeet3;

public class FullTime extends Employee {
    double MonthlySalary;

    public FullTime(String name, String EmployeeType, double MonthlySalary) {
        super(name, EmployeeType);
        this.MonthlySalary = MonthlySalary;
    }
    @Override //Optional
    double CalculateSalary(){
        return MonthlySalary;
    }

}
