// Write a java program to create a class Bankaccount with private instance variables acc number and balance.provide public  getter and setter method to access and modity the variables. 


public class Bankaccount{ 
    private String accnumber; 
    private double balance;
    public String getaccnumber(){
        return accnumber;
    }
    public void setaccnumber(String a){
        this.accnumber=a;
    }
    public double getbalance(){
        return balance;
    }
    public void setbalance(double b){
        this.balance=b;
    }
    public static void main(String[] args){
        Bankaccount b=new Bankaccount();
        b.setaccnumber("ro7648acc");
        b.setbalance(1340023.68);
        System.out.println("Account number is:" + b.getaccnumber());
        System.out.println("Account balance is:" +b.getbalance());
    }
}