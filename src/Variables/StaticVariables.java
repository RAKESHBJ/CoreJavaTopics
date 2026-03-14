package Variables;

/* Static Variables -
 * Any Member of the class declared with a keyword Static.
 * Static is always associated with class.
 * All the static members will be stored in static pool area.
 * Whenever we want to access static members from one class to another class then we should use class_name.variablename();.
 */

public class StaticVariables {

	    static int count = 0;   									// Static variable

	    StaticVariables() {
	        count++;
	    }

	    public static void main(String[] args) {

	    	StaticVariables obj1 = new StaticVariables();
	    	StaticVariables obj2 = new StaticVariables();
	    	StaticVariables obj3 = new StaticVariables();

	        System.out.println("Total Objects Created: " + count);
	    }
	}
