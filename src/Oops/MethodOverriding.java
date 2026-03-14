package Oops;

/*
 Method Overriding:
 Developing a method in the subclass with the same name 
 and signature as in the superclass but with different 
 implementation is called Method Overriding.

 Rules:
 1. Method name and signature must be the same.
 2. There should be an IS-A relationship (Inheritance).
 3. Method must be non-static.
*/

class Animal1 {
    void sound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog1 extends Animal1 {

    @Override
    void sound() {
        System.out.println("Dog barks");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {

        Animal1 obj = new Dog1();   // Upcasting
        obj.sound();              // Calls Dog's overridden method
    }
}