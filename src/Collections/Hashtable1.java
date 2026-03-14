package Collections;

import java.util.Hashtable;

/* Hashtable - 
 * Features:
 * Key-value pairs
 * No null key or value allowed
 * Synchronized (Thread-safe)
 * Does not maintain insertion order
 */

public class Hashtable1 {

	    public static void main(String[] args) {

	        Hashtable<Integer, String> table = new Hashtable<>();

	        table.put(1, "Java");
	        table.put(2, "Python");
	        table.put(3, "C++");

	        System.out.println("Hashtable: " + table);

	        // Access value
	        System.out.println("Key 2 value: " + table.get(2));

	        // Remove element
	        table.remove(3);
	        System.out.println("After removal: " + table);
	    }
	}
