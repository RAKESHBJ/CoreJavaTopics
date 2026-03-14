/*Interface - Declared using interface keyword
 * All methods are abstract by default (Java 7)
 * Supports multiple inheritance
 * Variables are public static final by default
 */

interface Animal {

    void sound();   // abstract method (by default)
}

class Dog implements Animal {

    public void sound() {
        System.out.println("Dog barks");
    }
}

public class Interface {
    public static void main(String[] args) {

        Animal obj = new Dog();
        obj.sound();
    }
}
