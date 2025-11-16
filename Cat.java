// Write a java program to create a class called cat with instance variables name and age.Impelment the default constructor that initializes the name to unknown and age to 0 and print the value of the variavles. 

public class Cat {
    private String name;
    private int age;
    public Cat(){
        this.name="unknown";
        this.age=0;
    }
    public String getname(){
        return name;
    }
    public int getage(){
        return age;
    }
    public static void main(String[] args)
    {
        Cat c=new Cat();
        System.out.println("The name is :"+ c.getname());
        System.out.println("The age is :"+ c.getage());
    }
}
