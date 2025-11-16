 // write a java program to crete a class called dog with instance variables name and colour. Imlement a Parameterized Constructor that takes name and colours as parameters and initializes the instance variables.print the values of the variables.
    
public class Dog { // class name dog is created
    private String name; // private instance variable name is created
    private String colour; // private instance variable colour is created
    public Dog(String n,String c){ // parameterized constructor is created
        this.name=n; // name initialization
        this.colour=c; // colour initilization
    }
    public static void main(String[] args) // main method is created for testing the class dog
    { 
        Dog d=new Dog("musieee","white");// object of the class dog is created
        System.out.println("The name is :"+d.name); // output of the name of the dog
        System.out.println("The colour is: "+ d.colour); //output of colour of the dog
    }
}
