package ExceptionHandling;

public class Exception2 {

	//try-catch-finally - finally block always executes.
	
	public static void main(String[] args) {

        try {
            int arr[] = {1, 2, 3};
            System.out.println(arr[5]);   					// ArrayIndexOutOfBoundsException
        } 
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array index error!");
        } 
        finally {
            System.out.println("Finally block executed.");
        }
    }
}
