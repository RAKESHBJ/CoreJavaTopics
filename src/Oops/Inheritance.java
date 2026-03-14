package Oops;

/* Inheritance - allows one class to acquire properties of another class.
 */
	class Animal {
	    void eat() {
	        System.out.println("Animal is eating");
	    }
	}

	class Dog extends Animal {
	    void bark() {
	        System.out.println("Dog is barking");
	    }
	}

public class Inheritance {
	    public static void main(String[] args) {
	        Dog d = new Dog();
	        d.eat();   // Inherited method
	        d.bark();
	    }
	}