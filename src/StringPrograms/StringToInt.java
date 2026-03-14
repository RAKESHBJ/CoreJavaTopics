package StringPrograms;

/*
 * Program to convert a String into an integer.
 * Example: "123" -> 123
 */

public class StringToInt {

	public static void main(String[] args) {

		// Input string containing numeric value
		String s = "123";

		/*
		 * Integer.parseInt() converts a String
		 * into a primitive int value.
		 */
		int num = Integer.parseInt(s);

		// Performing arithmetic operation to prove conversion
		System.out.println("After adding 10: " + (num + 10));
	}
}