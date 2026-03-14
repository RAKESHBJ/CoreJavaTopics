package WrapperClass;

/* Unboxing = Automatic conversion of wrapper object to primitive.
 */

public class Unboxing {

	public static void main(String[] args) {

		Integer obj = 200;

        // Unboxing (object to primitive automatically)
        int number = obj;

        System.out.println("Wrapper object: " + obj);
        System.out.println("Primitive value: " + number);
    }
}
