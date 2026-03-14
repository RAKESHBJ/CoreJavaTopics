package JavaConcepts;

/* The final keyword is used with:
 * Variables → value cannot change
 * Methods → cannot be overridden
 * Classes → cannot be inherited
 */

public class FinalVariable {
	    public static void main(String[] args) {

	        final int number = 10;

	        System.out.println("Final number: " + number);

	        // number = 20;  // ❌ Error: cannot change final variable
	    }
	}	
