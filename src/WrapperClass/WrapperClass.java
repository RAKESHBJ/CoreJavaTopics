package WrapperClass;

/* A Wrapper class converts a primitive data type into an object.
 */

public class WrapperClass {

	public static void main(String[] args) {

        // Converting primitive to object manually
        int num = 100;
        Integer obj = Integer.valueOf(num);

        System.out.println("Primitive value: " + num);
        System.out.println("Wrapper object: " + obj);

        // Converting object back to primitive
        int num2 = obj.intValue();
        System.out.println("Converted back to primitive: " + num2);
    }
}
