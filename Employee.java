// Create a class "Employee" with attributes like "name" "id" and "salary" implement a parameterized constructor to initialize these attribues. Create objects od the "Employee" class and display their details.

public class Employee{
    String name;
    String id;
    float
     salary;
    public Employee(String n,String id,float s){  //pa
        this.name=n;
        this.id=id;
        this.salary=s;
    }
    public static void main(String[] args) {
        Employee e= new Employee("Ronit", "ro4008", 700000);
        System.out.println("Name is:"+e.name);
        System.out.println("ID is:"+e.id);
        System.out.println("salary is:"+e.salary);

    }
}
