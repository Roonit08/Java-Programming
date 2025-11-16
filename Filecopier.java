import java.io.FileInputStream;  //reades data from the file 
import java.io.FileOutputStream;   //writes data from the file 
import java.io.FileNotFoundException;    // handles case while file is not found
import java.io.IOException;   // handles I/O errors
import java.util.Scanner;   // takes users input
public class Filecopier {   // class Filecopier is created 
    public static void main(String[] args) {   // main function
        Scanner scanner = new Scanner(System.in);   //object is created for the class
        System.out.print("Enter source file path: ");   // allows user to enter path of input file
        String source = scanner.nextLine();       
        System.out.print("Enter destination file path: ");   // allows user to enter path of output file and creates one
        String destination = scanner.nextLine();
        try (FileInputStream in = new FileInputStream(source);  // starts an exception 
             FileOutputStream out = new FileOutputStream(destination)) {
            int data;
            long count = 0;
            while ((data = in.read()) != -1) {
                out.write(data);
                count++;
            }
            System.out.println("File copied successfully! " + count + " bytes copied.");
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("I/O Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
