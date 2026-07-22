/*36

Singleton Design Pattern

Implement Lazy Singleton.*/

//why we need singleton design pattern 
//instead of creating multiple of objects of a class we 
// create a single object  of that class .


package modulefour;

class Singleton {

    // Single object of the class
    private static Singleton instance;

    // Private constructor
    private Singleton() {
        System.out.println("Object Created");
    }

    // Public method to access the object
    public static Singleton getInstance() {

        if (instance == null) {
            instance = new Singleton();
        }

        return instance;
    }
}
public class Question36 {
    public static void main(String[] args) {
         Singleton s1 = Singleton.getInstance();
        Singleton s2 = Singleton.getInstance();

        System.out.println(s1 == s2); // true
    }
}

