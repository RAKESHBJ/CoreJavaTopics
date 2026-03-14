package DataTypes;

/* DataTpe - what type of data you want to store in a variable.
 * Primitive Datatype - store actual values directly in memory.
 * byte - 1 byte
 * short - 2 bytes
 * int - 4 bytes
 * long - 8 bytes
 * float - 4 bytes
 * double - 8 bytes
 * char - 2 bytes
 * boolean - 1 bit
 */
public class PrimitiveDatatype {

	public static void main(String[]args) {

	//Ex1:
		byte b = 10;
		short s = 1000;
		int n = 500;
		long l = 100000L;
		float f = 5.5f;
		double d = 9.99;
		char c = 'A';
		boolean flag = true;

		System.out.println("byte value is: " +b);
		System.out.println("short value is: " +s);
		System.out.println("int value is: " +n);
		System.out.println("long value is: " +l);
		System.out.println("float value is: " +f);
		System.out.println("double value is: " +d);
		System.out.println("char value is: " +c);
		System.out.println("boolean value is: " +flag);

		System.out.println("========================");
		
	//Ex2:
		int age = 25;
		double salary = 50000.50;
		char grade = 'A';
		boolean isPassed = true;

		        System.out.println(age);
		        System.out.println(salary);
		        System.out.println(grade);
		        System.out.println(isPassed);
   }
}
