package Variables;

/* 2. Global Variables/Instance Variables/Class Variables - 
 * Any variables which is declared outside method and inside the class is called Global variables.
 * The scope of the Global variables is from the beginning of the class and till the end of the class.
 * It can be classified as static and non-static.
 * Once the global variables is declared immediately in the next line we cannot initialized or re-initialized if so we will get compile time error..
 */

public class GlobalVariables {

	static int number=20;										// Instance (Global) variable
  
	 int age = 30;
	 
	 public void display() {
	 System.out.println("Age: " + age);
	 }

	/*
	 * public static void display() {
	 * System.out.println("Global variable value is: " +number); }
	 */
	
	 public static void main(String[]args) {
				
		GlobalVariables obj = new GlobalVariables();
		obj.display();
	
	  //globalVariables.display();		

	}
}
