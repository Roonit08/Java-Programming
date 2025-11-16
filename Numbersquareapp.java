import java.util.Scanner;
class InvalidNumberException extends Exception {
    public InvalidNumberException(String message) {
        super(message);
    }
}

public class Numbersquareapp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter a number (0–100): ");
            int number = scanner.nextInt();
            if (number < 0 || number > 100)
                throw new InvalidNumberException("Invalid number: " + number);
            System.out.println("Square: " + ((long) number * number));
        } catch (InvalidNumberException | java.util.InputMismatchException e) {
            System.err.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
            System.out.println("Done.");
        }
    }
}
