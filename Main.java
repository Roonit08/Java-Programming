//Write a Java program to create a class Shape with methods getArea() and getPerimeter(). Create three subclasses: Circle, Rectangle, and Triangle. Override the getArea() and getPerimeter() methods in each subclass to calculate and return the area and perimeter of the respective shapes.

abstract class Shape {
    abstract double getArea();
    abstract double getPerimeter();
}
class Circleeee extends Shape {
    private double radius;
    public Circleeee(double radius) {
        this.radius = radius;
    }
    @Override
    double getArea() {
        return Math.PI * radius * radius;
    }
    @Override
    double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}
class Rectangleeee extends Shape {
    private double length, width;
    public Rectangleeee(double length, double width) {
        this.length = length;
        this.width = width;
    }
    @Override
    double getArea() {
        return length * width;
    }
    @Override
    double getPerimeter() {
        return 2 * (length + width);
    }
}
class Triangleeee extends Shape {
    private double a, b, c;
    public Triangleeee(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    @Override
    double getArea() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    @Override
    double getPerimeter() {
        return a + b + c;
    }
}
public class Main {
    public static void main(String[] args) {
        Shape c = new Circleeee(5);
        Shape r = new Rectangleeee(4, 6);
        Shape t = new Triangleeee(3, 4, 5);

        System.out.println("Circle Area: " + c.getArea());
        System.out.println("Circle Perimeter: " + c.getPerimeter());

        System.out.println("Rectangle Area: " + r.getArea());
        System.out.println("Rectangle Perimeter: " + r.getPerimeter());

        System.out.println("Triangle Area: " + t.getArea());
        System.out.println("Triangle Perimeter: " + t.getPerimeter());
    }
}