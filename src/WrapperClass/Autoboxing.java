package WrapperClass;

/* Autoboxing = Automatic conversion of primitive to wrapper object.
 */

public class Autoboxing {

	public static void main(String[] args) {

        int number = 50;

        // Autoboxing (primitive to object automatically)
        Integer obj = number;

        System.out.println("Primitive value: " + number);
        System.out.println("Wrapper object: " + obj);
    }
}
