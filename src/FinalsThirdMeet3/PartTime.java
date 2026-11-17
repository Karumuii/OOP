package FinalsThirdMeet3;

public class PartTime extends Employee{
   double HourRender; //How many time they accumulate
   double HourlyRate;
   
    public PartTime(String name, String EmployeeType, double HourRender, double HourlyRate) {
        super(name, EmployeeType);
        this.HourRender = HourRender;
        this.HourlyRate = HourlyRate;
    }
   @Override //Optional
   double CalculateSalary(){
       return HourRender * HourlyRate;
   }
    
    
}




