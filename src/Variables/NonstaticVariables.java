package Variables;

/* Non-Static Variables -
 * Any Member of the class declared without a keyword Static.
 * Non- Static is always associated with Object.
 * All the Non- static members will be stored in Heap Memory.
 * Whenever we want to access Non- static to static then should use Object_name.variablename();.
 */

public class NonstaticVariables {
	
	    String name;  										 // Non-static variable

	    NonstaticVariables(String n) {
	        name = n;
	    }

	    void display() {
	        System.out.println("Name: " + name);
	    }

	    public static void main(String[] args) {

	    	NonstaticVariables obj1 = new NonstaticVariables("Rakesh");
	    	NonstaticVariables obj2 = new NonstaticVariables("B J");

	        obj1.display();
	        obj2.display();
	}
}
