package FinalsFourthMeet4;
// File Handling, Page 76 in the CoursePack || Last Topic

import java.io.File;
import java.io.IOException; // io means Input Output, make sure to include these two
import java.io.FileWriter;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
         
         try {
             
              // Creates a File
                                // File u wanna create
           //  File files = new File("Data.txt");
             File files = new File("C:\\Test\\Data.txt"); //specify where to put the txt file
            
            
             
             if (files.createNewFile()){
                 System.out.println("File successfully created!");
             } else {
                 System.out.println("File already exist");
             }
             
             // Write contents/data to the file created
             
             FileWriter add = new FileWriter("C:\\Test\\Data.txt");
             add.write("Population: ");
             add.write("1,500");
            
             
             add.close();
             System.out.println("Data successfully added contents");
             
             
             Scanner sc = new Scanner(files);
             
             // Pulls out the text inside the files (Data.txt)
             while(sc.hasNextLine()){
                 String scan = sc.nextLine();
                 System.out.println(scan);
             }
             
         }catch(IOException k){
             System.out.println("Error Occured: " + k.getMessage());
         }
         
         // Error only occured when the folder is deleted, full storage, etc.
         
    }
}
