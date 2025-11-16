//Write a Java program to create a class called Car with instance variables make, model, and year. Implement a parameterized constructor that initializes these variables and assigns default values if not provided. Print the values of the variables.

public class Car {     // class Car is created
    String make;
    String model;
    int year;
    public Car(String ma,String mo,int y){     // parameterized constructor
        this.make=ma;
        this.model=mo;
        this.year=y;
    }
    public static void main(String[] args) {     // main method
        Car c=new Car("Mercedes", "Benz E-class", 2023);   // object with values initialization
        System.out.println("Make:"+c.make);
        System.out.println("Model:"+c.model);
        System.out.println("Year:"+c.year);
    }
}
