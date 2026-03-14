package JavaConcepts;

/* super refers to parent class object.
 */

public class SuperKeyword {

	    String color = "White";
	}

	class Dog extends SuperKeyword {
	    String color = "Black";

	    void printColor() {
	        System.out.println(super.color);  // Parent class variable
	        System.out.println(color);        // Child class variable
	    }

	    public static void main(String[] args) {
	        Dog d = new Dog();
	        d.printColor();
	    }
}