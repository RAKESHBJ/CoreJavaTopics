package ExceptionHandling;

public class Exception4 {

	//Using throw Keyword - Used to manually throw an exception.

	 public static void main(String[] args) {

	        int age = 15;

	        if (age < 18) {
	            throw new ArithmeticException("Not eligible to vote");
	        }

	        System.out.println("You can vote.");
	    }
}
