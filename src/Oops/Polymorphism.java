package Oops;

/* Polymorphism means one method behaving differently.
 * Method Overloading (Compile-time Polymorphism)
 */

public class Polymorphism {

	 int add(int a, int b) {
	        return a + b;
	    }

	    int add(int a, int b, int c) {
	        return a + b + c;
	    }

	    public static void main(String[] args) {
	    	Polymorphism obj = new Polymorphism();
	        System.out.println(obj.add(10, 20));
	        System.out.println(obj.add(10, 20, 30));
	    }
}
