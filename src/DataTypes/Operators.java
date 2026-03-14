package DataTypes;

/* Operators - is a symbol which is used to perform some operations on the operands.
 * Types - 
 * Arithmetic Operators
 * Relational (Comparison) Operators
 * Logical Operators
 * Assignment Operators
 * Increment & Decrement Operators
 * Ternary Operator
 * Bitwise Operators
 */

public class Operators {

	public static void main(String[] args) {

		        int a = 10;
		        int b = 5;

		        // 1️⃣ Arithmetic Operators
		        System.out.println("Arithmetic Operators:");
		        System.out.println("Addition: " + (a + b));
		        System.out.println("Subtraction: " + (a - b));
		        System.out.println("Multiplication: " + (a * b));
		        System.out.println("Division: " + (a / b));
		        System.out.println("Modulus: " + (a % b));

		        // 2️⃣ Relational Operators
		        System.out.println("\nRelational Operators:");
		        System.out.println("a == b: " + (a == b));
		        System.out.println("a != b: " + (a != b));
		        System.out.println("a > b: " + (a > b));
		        System.out.println("a < b: " + (a < b));
		        System.out.println("a >= b: " + (a >= b));
		        System.out.println("a <= b: " + (a <= b));

		        // 3️⃣ Logical Operators
		        System.out.println("\nLogical Operators:");
		        boolean condition1 = (a > b);
		        boolean condition2 = (b > 0);

		        System.out.println("AND (&&): " + (condition1 && condition2));
		        System.out.println("OR (||): " + (condition1 || condition2));
		        System.out.println("NOT (!): " + (!condition1));

		        // 4️⃣ Assignment Operators
		        System.out.println("\nAssignment Operators:");
		        int x = 20;
		        x += 5;
		        System.out.println("x += 5: " + x);
		        x -= 3;
		        System.out.println("x -= 3: " + x);
		        x *= 2;
		        System.out.println("x *= 2: " + x);
		        x /= 4;
		        System.out.println("x /= 4: " + x);

		        // 5️⃣ Increment / Decrement
		        System.out.println("\nIncrement / Decrement:");
		        int y = 5;
		        System.out.println("Pre-increment: " + (++y));
		        System.out.println("Post-increment: " + (y++));
		        System.out.println("After post-increment: " + y);
		        System.out.println("Pre-decrement: " + (--y));
		        System.out.println("Post-decrement: " + (y--));
		        System.out.println("After post-decrement: " + y);

		        // 6️⃣ Ternary Operator
		        System.out.println("\nTernary Operator:");
		        String result = (a % 2 == 0) ? "a is Even" : "a is Odd";
		        System.out.println(result);

		        // 7️⃣ Bitwise Operators
		        System.out.println("\nBitwise Operators:");
		        System.out.println("a & b: " + (a & b));
		        System.out.println("a | b: " + (a | b));
		        System.out.println("a ^ b: " + (a ^ b));
		        System.out.println("~a: " + (~a));
		        System.out.println("a << 1: " + (a << 1));
		        System.out.println("a >> 1: " + (a >> 1));
    }
}                 	
