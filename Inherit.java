// Write any program to implement concept of multiple inheritance in Java.

interface Printable {
    void print();
}
interface Showable {
    void show();
}
class Demo implements Printable, Showable {
    public void print() {
        System.out.println("Printing from Printable interface");
    }
    public void show() {
        System.out.println("Showing from Showable interface");
    }
}
public class Inherit{
    public static void main(String[] args) {
        Demo obj = new Demo();
        obj.print();
        obj.show();
    }
}
