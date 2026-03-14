package Constructor;

/* Constructor is a special type of method or special type of class which is used to initialize data members or objects.
 * Rules -
 * Constructor name should be same as class name.
 * Constructor will not have return type.
 * Constructor will not have return any value.
 * Constructor is always non-static.
 * Whenever an object is created, Constructor will get invoked.
 * Default Constructor - A constructor provided automatically by Java if you do not create one.
 */

public class DefaultConstructor {

	    int number;

	    public static void main(String[] args) {

	    	DefaultConstructor obj = new DefaultConstructor();

	        System.out.println("Number: " + obj.number);
	    }
	}