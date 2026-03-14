package AbstractClass;

/* Abstract Class - Declared using abstract keyword
 * Can have abstract methods (without body)
 * Can also have normal methods (with body)
 * Cannot create object directly
 */

abstract class Shape {

    // Abstract method (no body)
    abstract void draw();

    // Normal method
    void display() {
        System.out.println("This is a shape");
    }
}

class Circle extends Shape {

    // Implementing abstract method
    void draw() {
        System.out.println("Drawing Circle");
    }
}
public class AbstractClass {

    public static void main(String[] args) {

        Shape obj = new Circle();   // Upcasting
        obj.display();
        obj.draw();
    }
}
