// Write a Java program to create a base class Animal (Animal Family) with a method called Sound(). Create two subclasses Bird and Cat. Override the Sound() method in each subclass to make a specific sound for each animal.

class Animal {
    void Sound() {
        System.out.println("Animal makes a sound");
    }
}
class Pig extends Animal {
    @Override
    void Sound() {
        System.out.println("Pig oinks");
    }
}
class Cow extends Animal {
    @Override
    void Sound() {
        System.out.println("Cow mooos");
    }
}
public class AnimalFamilyTest {
    public static void main(String[] args) {
        Animal ma = new Animal();
        ma.Sound();
        Animal mp = new Pig();
        mp.Sound();
        Animal mm = new Cow();
        mm.Sound();
    }
}
