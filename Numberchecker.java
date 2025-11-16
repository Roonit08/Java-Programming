import java.util.Scanner;
class NumberTooLargeException extends Exception {
    NumberTooLargeException(String message) {
        super(message);
    }
}
public class Numberchecker {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        try {
            int number = input.nextInt();
            if (number > 10) {
                throw new NumberTooLargeException("Number is greater than 10.");
            }
            System.out.println("You entered: " + number);
            System.out.println("10 times the number is: " + (number * 10));
        } catch (NumberTooLargeException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Please enter a valid number.");
        } finally {
            input.close();
        }
    }
}