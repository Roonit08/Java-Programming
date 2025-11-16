//Write a Java program to create a class called Rectangle with private instance variables length and width. Provide public getter and setter methods to access and modify these variables.

public class Rectanglee {
     private int length;
     private int width;
     public int getlength(){
        return length;
     }
     public void setlength(int l){
        this.length=l;
     }
     public int getwidth(){
        return width;
     }
     public void setwidth(int w){
        this.width=w;
     }
     public static void main(String[] args) {
        Rectanglee r=new Rectanglee();
        r.setlength(6);
        r.setwidth(3);
        System.out.println("The length is:"+r.getlength());
        System.out.println("The width is:"+r.getwidth());
     }
}
