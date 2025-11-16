//Write a java program to implement method overloading concept.

class Calculator {
    int add(int a, int b) {
        return a + b;
    }
    int add(int a, int b, int c) {
        return a + b + c;
    }
    double add(double a, double b) {
        return a + b;
    }
}
public class Overloading {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
        System.out.println("Sum of 2 and 3: " + calc.add(2, 3));               
        System.out.println("Sum of 2, 3 and 4: " + calc.add(2, 3, 4));          
        System.out.println("Sum of 2.5 and 3.5: " + calc.add(2.5, 3.5));       
    }
}
