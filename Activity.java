public class Activity { // class activity is declared
   // int a=10; // variables are declared
    //int b=20;
    //int c=0;
    public static void main(){ // main method is declared
        Activity c = new Activity(); // object of class activity is created
        c.product(10,20);  // calling product method
    }
    public void product(int a,int b){ // method product is declared 
        System.out.println("product of number is:"+(a*b)); // printing the product of 2 numbers
    }
}
