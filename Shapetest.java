//Write a Java program to create a base class Shape with a method called calculateArea(). Create three subclasses: Circle, Rectangle, and Triangle. Override the calculateArea() method in each subclass to calculate and return the shape&#39;s area.

// Base abstract class
abstract class Shapeeeee {
    abstract double calculateArea();
}

// Circle class
class Circleeeeee extends Shapeeeee {
    double radius;
    Circleeeeee(double radius) {
        this.radius = radius;
    }
    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

// Rectangle class (with many e's)
class Rectangleeeeeee extends Shapeeeee {
    double length, width;
    Rectangleeeeeee(double length, double width) {
        this.length = length;
        this.width = width;
    }
    @Override
    double calculateArea() {
        return length * width;
    }
}

// Triangle class
class Triangleeeeeee extends Shapeeeee {
    double base, height;
    Triangleeeeeee(double base, double height) {
        this.base = base;
        this.height = height;
    }
    @Override
    double calculateArea() {
        return 0.5 * base * height;
    }
}

// Test class
public class Shapetest {
    public static void main(String[] args) {

        Shapeeeee c = new Circleeeeee(3);
        Shapeeeee r = new Rectangleeeeeee(4, 5);
        Shapeeeee t = new Triangleeeeeee(6, 7);

        System.out.println("Circle area: " + c.calculateArea());
        System.out.println("Rectangle area: " + r.calculateArea());
        System.out.println("Triangle area: " + t.calculateArea());
    }
}
