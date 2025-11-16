//write a java program to create a class called circle with the private instance variable and provide public geter and setter method to access to modify the radius variable . however provide a metheod to calculate area and circumfernce of that circle and return the calculated area and circumference based on the current radius value.

public class Circle{   // class name Circle is created
    private double radius;  // private instance variable radius is created

    public double getradius(){  // getter method to access the radius of the circle
        return radius;
    }
    public void setradius(double r){ // setter method to modify the radius of the circle
        this.radius =r;
    }
    public double area(){      // method to calculate the are of the circle 
        return 3.14*radius*radius;
    }
    public double circumference(){  // method to calculate the circumference of the circle
        return 2*3.14*radius;
    }
    public static void main(String[] args){ // main method to test the class circle
        Circle c= new Circle();  // object of the class circle is created
        c.setradius(4); // radius of circle is set 
        System.out.println("Area of circle is:" + c.area());  // output of area od the circle
        System.out.println("Circumference of circle is:"+ c.circumference()); // output of circumference of the circle
    }
}