package ExceptionHandling;

/* Exception Handling is used to handle runtime errors so that the program does not crash. 
 * try
 * catch
 * finally
 * throw
 * throws
 */

public class Exception1 {

	//Basic try-catch 
	
	public static void main(String[] args) {

        try {
            int a = 10 / 0;   									// ArithmeticException
        } 
        catch (ArithmeticException e) {
            System.out.println("Exception Caught: " + e);
        }

        System.out.println("Program continues...");
    }
}
