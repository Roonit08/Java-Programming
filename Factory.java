// Factory Design pattern is a type of design pattern that provides a way to create an object without exposing the logic of creation to the client.
// when we want to ceate and object without specifying the exact class
// when your program can have different objects but you dont want the client to handle creation logic
// hides complex object creation form client
// makes program more flexible
// real life application: notification system, gui buttons, shape objects in drawing programs

interface Shapeee{
    void draww();
}
class Circleee implements Shapeee{
    public void draww(){
        System.out.println("Circle");
    }
}
class Squareee implements Shapeee{
    public void draww(){
        System.out.println("square");
    }
}
class Shapefactory{
    Shapeee getShape(String type){
        if(type.equalsIgnoreCase("circle")){
            return new Circleee();
        }else{
            return new Squareee();
        }
    }
}
class Factory{
    public static void main(String[] args) {
        Shapefactory Factory = new Shapefactory();
        Factory.getShape("circle").draww();
        Factory.getShape("Square").draww();  

        
    }
}