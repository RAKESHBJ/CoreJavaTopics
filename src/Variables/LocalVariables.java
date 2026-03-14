package Variables;

/* Variables is a named memory location which is used to store some values or data and it can change N number of times during execution.
 * Types - 
 * 1. Local Variables - 
 * Any variables which is declared within the method is called local variables.
 * The scope of the local variables is from the beginning of the method or till the end of the method or within the method.
 * It cannot be classified as static and non-static.
 * Local variables should be initialized before Utilization.
 */

public class LocalVariables {											//Class Declaration

	public static void main(String[]args) {								//Method Declaration
		
	      int number=10;  												//Local Variable
	      String greetings="Hello, welcome to Java world!";
	      double price=99.99;
	      boolean isActive=true;
	      
	      System.out.println("Local variable value is: " +number);
	 	  System.out.println("Greeting to the Guest: " +greetings);
	      System.out.println("Price: $" +price);
	      System.out.println("isActive: " +isActive);	      
	}
}
