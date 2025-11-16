// Write a Java program to create a class called Car with private instance variables company_name, model_name, year, and mileage. Provide public getter and setter methods to access and modify the company_name, model_name, and year variables. However, only provide a getter method for the mileage variable.

public class Carr {
    private String company_name;
    private String model_name;
    private int year;
    private double mileage;
    public String getcompany_name(){
        return company_name;
    }
    public String getmodel_name(){
        return model_name;
    }
    public int getyear(){
        return year;
    }
    public double getmileage(){
        return mileage;
    }
    public void setcompany_name(String c){
        this.company_name=c;
    }
    public void setmodel_name(String m){
        this.model_name=m;
    }
    public void setyear(int y){
        this.year=y;
    }
    public static void main(String[] args) {
        Carr x=new Carr();
        x.setcompany_name("Mercedes");
        x.setmodel_name("Benz E-class");
        x.setyear(2023);
        System.out.println("The company name is:"+x.getcompany_name());
        System.out.println("The model name is:"+x.getmodel_name());
        System.out.println("The year is:"+x.getyear());
        System.out.println("The mileage is:"+x.getmileage());
    }
}
