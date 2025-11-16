// Singleton design pattern is a type of design pattern where only one instance of a class is created which provides global access point to the entire program.
// it is used when we have to use only one instance 
// when we need a object represents something that can be shared 
// to make only one instance and save memory as many instance may occupy many memory 
// application :  os resources manager , game settings, database connection 

class Singleton {
    private static Singleton s =new Singleton();
    private Singleton(){}
    public static Singleton getInstance(){
        return s;
    }
    public static void main(String[] args) {
        Singleton instance = Singleton.getInstance();
        System.out.println("Singleton"+instance);
    }
}