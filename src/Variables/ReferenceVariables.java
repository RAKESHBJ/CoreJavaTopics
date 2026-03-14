package Variables;

/* Reference Variables -
 * Reference variables is a special type of variables which is used to store object address.
 * Reference variables can hold either null or object address.
 */

public class ReferenceVariables {

	    int value = 100;

	    public static void main(String[] args) {

	    	ReferenceVariables obj1 = new ReferenceVariables(); 		// Reference variable
	    	ReferenceVariables obj2 = obj1;  							// Both refer to same object

	        obj2.value = 200;

	        System.out.println("Value using obj1: " + obj1.value);
	        System.out.println("Value using obj2: " + obj2.value);
	}
}
	
