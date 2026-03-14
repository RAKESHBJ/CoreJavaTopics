package TypeCasting;

/* Type Casting means converting one data type into another data type.
 * Implicit Casting (Widening) - Done automatically by Java
 * Converting smaller data type → larger data type
 * No data loss
 * Order -> byte → short → int → long → float → double
 */

public class ImplicitCasting {

	   public static void main(String[] args) {

	        int number = 100;
	        double value = number;   // Automatic casting

	        System.out.println("Integer value: " + number);
	        System.out.println("Double value: " + value);
	    }
}
