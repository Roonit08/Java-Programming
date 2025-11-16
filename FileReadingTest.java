// This Program doesnot work there is some kind of error in here 

import java.io.*;

public class FileReadingTest {
    public static void main(String[] args) throws IOException {
        FileInputStream in = null;
        FileOutputStream out = null;

        try {
            // Opening input and output files
            in = new FileInputStream("input.txt");
            out = new FileOutputStream("output.txt");

            int c;
            // Read and write byte by byte
            while ((c = in.read()) != -1) {
                out.write(c);
            }

            // Success message
            System.out.println("Reading and Writing has been success!!!");
        } catch (Exception e) {
            // Print any exception message
            System.out.println("Error: " + e);
        } finally {
            // Close input stream if it's open
            if (in != null) {
                in.close();
            }
            // Close output stream if it's open
            if (out != null) {
                out.close();
            }
        }
    }
}
