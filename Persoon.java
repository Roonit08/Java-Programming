// Write a Java program to create a class called Person with private instance variable name, age. and country. Provide public getter and setter methods to access and modify these variables.

public class Persoon{
    private String name;
    private int age;
    private String country;
    public String getname(){
        return name;
    }
    public void setname(String n){
        this.name = n;
    }
    public int getage(){
        return age;
    }
    public void setage(int a){
        this.age= a;
    }
    public String getcountry(){
        return country;
    }
    public void setcountry(String c){
        this.country = c;
    }
    public static void main(String[] args) {
        Persoon p=new Persoon();
        p.setname("Ronit");
        p.setage(17);
        p.setcountry("Nepal");
        System.out.println("The name is:"+ p.getname());
        System.out.println("The age is :"+p.getage());
        System.out.println("The country is :"+p.getcountry());
    }
}