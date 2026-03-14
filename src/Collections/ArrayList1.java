package Collections;

/* The Collection Framework is used to store and manipulate groups of objects dynamically.
 * List - Allows duplicates, Maintains order, Can access by index
 * ArrayList - Allows duplicates , Maintains insertion order
 * add() -	Add element
 * remove()	- Remove element
 * get() -	Get element (List only)
 * contains() -	Check element
 * size() -	Number of elements
 * clear() - Remove all elements
 */

import java.util.ArrayList;

public class ArrayList1 {

	  public static void main(String[] args) {

		  //Creating an ArrayList of Strings
	        ArrayList<String> list = new ArrayList<String>();
	        
	      //Adding elements  (Directly as Strings)
	        list.add("Java");     					//String
	        list.add("25");							//Integer as String
	        list.add("3.24");						//Double as String
	        list.add("true");						//Boolean as String
	        list.add("A");							//Character as String
	        list.add(null);							//Null value
	        list.add("25");							//Duplicate value
	        list.add("Java");   					// Duplicate String allowed

	        System.out.println("ArrayList Elements: " + list);
	        
	        
	      //Inserting elements at specific index
	        list.add(2, "Rakesh");
	        System.out.println("\nAfer Inserting at index 2: " +list);
	        
	      //Accesing elements using get(index)
	        System.out.println("Elements at index 3: "+list.get(3));
	        
	      //Updating an elements using set(index)
	        list.set(1, "29");
	        System.out.println("After updating index 1: "+list);
	        
	     //Removing an element by index 
	        list.remove(6);
	        System.out.println("After removing element at index 6: "+list);
	        
	     //Removing an element by value
	        list.remove("Java");
	        System.out.println("After removing 'Java': "+list);
	        
	     //Checking if an element exists
	        System.out.println("Contains '3.14':?" +list.contains("3.14"));
	         
	     //Getting the size of the ArrayList
	        System.out.println("Size of ArrayList: "+list.size());
	        
	      //Checking if the ArrayList is empty
	        System.out.println("Is thr list empty? " +list.isEmpty());
	    }
}
