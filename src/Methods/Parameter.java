package Methods;

/* A method with parameters receives values when it is called and whenever we want to give input for the method. 
 */

public class Parameter {

	 // Method with parameters
    static void add(int a, int b) {
        int sum = a + b;
        System.out.println("Sum is: " + sum);
    }

    public static void main(String[] args) {
        add(15, 25);   									// passing arguments
    }
}