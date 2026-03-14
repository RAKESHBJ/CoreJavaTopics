package Oops;

/* Object - An object is an instance of a class.
 */

public class Object {

	    String brand = "Toyota";

	    void start() {
	        System.out.println("Car is starting...");
	    }
	}

	class ObjectExample {
	    public static void main(String[] args) {
	    	Object c1 = new Object();   // Object creation
	        System.out.println("Brand: " + c1.brand);
	        c1.start();
	    }
	}