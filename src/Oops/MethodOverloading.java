package Oops;

/* MethodOverloading - Developing multiple methods with same name but variation in argument list is called method Overloading.
 * variation in argument - Datatype , length of the arguments and order of occurence of the arguments.
 * Rules - 
 * The method name should be same.
 * There should be variation in argument list.
 * There is no restriction on access specifier,modifier and return type.
 */

public class MethodOverloading {

	    // Method with 2 parameters
	  static int add(int a, int b) {
	        return a + b;
	    }

	    // Method with 3 parameters
	    int add(int a, int b, int c) {
	        return a + b + c;
	    }

	    // Method with different data type
	    double add(double a, double b) {
	        return a + b;
	    }

	    public static void main(String[] args) {

	    	MethodOverloading obj = new MethodOverloading();

	     // Static
	        System.out.println("Sum of 2 integers: " + MethodOverloading.add(10, 20));
	        
	    // Non static  
	   //   System.out.println("Sum of 2 integers: " + obj.add(10, 20));
	        System.out.println("Sum of 3 integers: " + obj.add(10, 20, 30));
	        System.out.println("Sum of 2 doubles: " + obj.add(5.5, 2.5));
	    }
	}