// create a shape interface having methods area() and perimeter() . create two subclasses Circle and rectangle that implement the shape interface create a class sample with main method and demonstrate the area and perimeters of both the same classes. you need to handle the vaues of length,breadth and radius in respective classes to calculate their area and perimeter.

 interface Sshape {
    void aarea();
    void pperimeter();
}

// Circle class
class Ccirclee implements Sshape {
    double rradius;

    Ccirclee(double r) {
        this.rradius = r;
    }

    public void aarea() {
        double area = 3.14 * rradius * rradius;
        System.out.println("Area of Circle is: " + area);
    }

    public void pperimeter() {
        double peri = 2 * 3.14 * rradius;
        System.out.println("Perimeter of Circle is: " + peri);
    }
}

// Rectangle class
class Rectangleee implements Sshape {
    double length;
    double breadth;

    Rectangleee(double l, double b) {
        this.length = l;
        this.breadth = b;
    }

    public void aarea() {
        double area = length * breadth;
        System.out.println("Area of Rectangle is: " + area);
    }

    public void pperimeter() {
        double peri = 2 * (length + breadth);
        System.out.println("Perimeter of Rectangle is: " + peri);
    }
}

// Main class
public class Shapesample {
    public static void main(String[] args) {

        Ccirclee circle = new Ccirclee(5.0);       // radius = 5
        Rectangleee rect = new Rectangleee(4.0, 6.0); // length = 4, breadth = 6

        circle.aarea();
        circle.pperimeter();

        rect.aarea();
        rect.pperimeter();
    }
}
