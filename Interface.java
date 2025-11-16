// How will you implement multiple inheritance using interface? Explain with program.


interface Printable {
    void print();
}
interface Showable {
    void show();
}
class Document implements Printable, Showable {
    public void print() {
        System.out.println("Printing document...");
    }
    public void show() {
        System.out.println("Showing document...");
    }
}
public class Interface {
    public static void main(String[] args) {
        Document doc = new Document();
        doc.print();
        doc.show();  
    }
}

