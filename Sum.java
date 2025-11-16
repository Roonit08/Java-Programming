public class Sum { // class sum is declared
    public static void main() { 
        Sum s = new Sum(); //object of class sum is created with constructor sum()
        s.add(5,10); // variable is created and value is assigned
    }
    public void add(int a, int b) { 
        System.out.println("Sum of two numbers is: " + (a + b)); // printing the sum of two numbers
    }
}
 