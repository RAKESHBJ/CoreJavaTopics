package TypeCasting;

/* Upcasting (Automatic)
 */

class Animal {
    void sound() {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}

public class Upcasting {
    public static void main(String[] args) {

        Animal obj = new Dog();  // Upcasting
        obj.sound();
    }
}