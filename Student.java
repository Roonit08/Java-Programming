// Write a java program to create a class called Student with instance variables StudentID, Studentname, and grade. Implement the default constructor and a parameterized constructor that takes all three instance variables and use constructor chaining to initialize and print the values of variables.

public class Student{    // class name student is created
     int StudentID;     //  instance variables are created
     String Studentname;
     String grade;
    public Student(){   // default constructor 
        
    // this.StudentID=0;                   // default values are initialized
    //this.Studentname="unkmowm";     
    //this.grade="none";  
    this(0,"unknown","none");   // easier way to initialize the default values
      }
      public Student(int id,String name,String g){ // parameterized constructor 
        this.StudentID=id;     
        this.Studentname=name;
        this.grade=g;
      }
      public static void main(String[] args) // main method
      {
       Student s1=new Student();  // object for default constructor 
        System.out.println("The Studnet ID is:" + s1.StudentID);   // output of default values
        System.out.println("The Student name is:"+s1.Studentname);
        System.out.println("The Student garde is:"+s1.grade);

        Student s2=new Student(404,"Ronit","A+");  // object for parameterized constructor 
        System.out.println("The StudentID is:"+s2.StudentID);  // output of parameterized values
        System.out.println("The studnet name is:"+s2.Studentname);
        System.out.println("The grade is:"+s2.grade);
      }
}
