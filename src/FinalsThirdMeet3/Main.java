package FinalsThirdMeet3;
// Polymorphism
public class Main {
    public static void main(String[] args) {
         
         Employee FullTime = new FullTime("Rem", "FullTime", 30000);
         FullTime.displayinfo();
         
         System.out.println();
         
         Employee PT = new PartTime("Josh", "Part Time", 335, 65);
         PT.displayinfo();
         
         
    }
}
