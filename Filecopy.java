import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Filecopy {
    public static void main(String[] args) {
        try (FileReader reader = new FileReader("input.txt");
             FileWriter writer = new FileWriter("output.txt")) {
            int ch;
            while ((ch = reader.read()) != -1)
                writer.write(ch);
            System.out.println("Copied successfully.");
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
