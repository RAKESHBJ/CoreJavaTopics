package Methods;

/* Metod is a block of statement which will get executed whenever it is called or invoked.
 * A method with a return type sends a value back to the calling method and whenever we want the result for further operation. 
 */

public class ReturnType {

	// Method with return type
    static int add() {
        int a = 10;
        int b = 20;
        return a + b;  									 // returning value
    }

    public static void main(String[] args) {
        int result = add();   							// calling method
        System.out.println("Sum is: " + result);
    }
}