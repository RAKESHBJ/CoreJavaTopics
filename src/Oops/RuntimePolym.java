package Oops;

/* Method Overriding (Runtime Polymorphism)
 */

class Parent {
    void show() {
        System.out.println("Parent class method");
    }
}

class Child extends Parent {
    void show() {
        System.out.println("Child class method");
    }
}

public class RuntimePolym {

	public static void main(String[] args) {
        Parent obj = new Child();
        obj.show();
    }
}

