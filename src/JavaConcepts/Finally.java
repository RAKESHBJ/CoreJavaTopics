package JavaConcepts;

/* The finally block always executes whether an exception occurs or not.
 */

public class Finally {

	public static void main(String[] args) {

	        try {
	            int a = 10 / 0;   // Exception
	        } catch (ArithmeticException e) {
	            System.out.println("Exception Caught");
	        } finally {
	            System.out.println("Finally block always executes");
	        }
	    }
}
