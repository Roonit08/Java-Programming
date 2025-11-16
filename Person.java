//Write a Java program to create a class called Person with instance variables name, study_level and country. Implement a parameterized constructor that takes name, study_level and country as parameters and initializes the instance variables. Print the values of the variables.

public class Person {  // class person is created
    String name;     
    String study_level;
    String country;
    public Person(String n,String s,String c){   // parameterized constructor 
        this.name=n;
        this.study_level=s;
        this.country=c;
    }
    public static void main(String[] args) {        // main method 
        Person p= new Person("Ronit", "Undergraduate", "Nepal"); // object with values
        System.out.println("Name is:"+p.name);
        System.out.println("Study_level is:"+p.study_level);
        System.out.println("Country is:"+p.country);
    }
}
