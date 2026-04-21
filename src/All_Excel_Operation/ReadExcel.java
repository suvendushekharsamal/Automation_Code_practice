package All_Excel_Operation;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
//2. File Handling
//- Question: Write Java code to read data from a .csv file and print it in the console.
//- Why it’s asked: Automation testers often deal with test data files

public class ReadExcel {

	 public static void main(String[] args) throws IOException {
	        String filePath = "C:\\Users\\ASUS\\MyEclips_Work_Space\\Automation_Java_Coding_Practice\\testData.csv";  // replace with your CSV file path
	        String line = "";
	        FileReader fr=new FileReader(filePath);
	        BufferedReader br = new BufferedReader(fr);
	        
	        while((line=br.readLine())!=null) {
	        	
	        	// Split by comma
                String[] values = line.split(",");
                // Print each value
                for (String value : values) {
                    System.out.print(value + " ");
                }
                System.out.println(); // new line after each row
            }
	        	
	        }

//	        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
//	            while ((line = br.readLine()) != null) {
//	                // Split by comma
//	                String[] values = line.split(",");
//	                // Print each value
//	                for (String value : values) {
//	                    System.out.print(value + " ");
//	                }
//	                System.out.println(); // new line after each row
//	            }
//	        } catch (IOException e) {
//	            e.printStackTrace();
//	        }
	    }
	


