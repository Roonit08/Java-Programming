// Write a Java program to create a class called &quot;Vehicle&quot; with instance variables company_name and model_no. Implement a default constructor that initializes the company_name to &quot;Unknown&quot; and the model_no to Ba 1 Pa. Print the values of the variables.

public class Vehicle {     // class Vehicle is created
   String company_name;
   String model_no;
   public Vehicle(){         // default constructor
    this.company_name="unknown";   // initialization of values
    this.model_no="Ba 1 Pa";
   }    
   public static void main(String[] args){   // main method
    Vehicle v= new Vehicle();
    System.out.println("Company name is:"+v.company_name);
    System.out.println("Model no is:"+v.model_no);
   }
} 
