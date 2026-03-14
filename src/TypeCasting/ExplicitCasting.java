package TypeCasting;

/* Explicit Casting (Narrowing) - Done manually by programmer
 * Converting larger data type → smaller data type
 * May cause data loss
 */

public class ExplicitCasting {

	public static void main(String[] args) {

	        double value = 99.99;
	        int number = (int) value;   // Manual casting

	        System.out.println("Double value: " + value);
	        System.out.println("Integer value: " + number);
	    }
	}
