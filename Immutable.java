public class Immutable {
    public static void main(String[] args) {
        String str1 = "Hello";  // String object created in String pool
        // Attempt to modify the string
        String str2 = str1.concat(" World"); // creates a new string object
        System.out.println("str1: " + str1); // original string remains unchanged
        System.out.println("str2: " + str2); // new string object
    }
}
