package Collections;

import java.util.HashMap;

/* HashMap - A HashMap is used to store data in key-value pairs.
 * Features:
 * Stores data as key → value
 * Keys must be unique
 * Allows one null key
 * Does not maintain insertion order
 */

public class HashMap1 {

	public static void main(String[] args) {

        // Creating HashMap
        HashMap<Integer, String> map = new HashMap<>();

        // Adding elements (key, value)
        map.put(101, "Rahul");
        map.put(102, "Anita");
        map.put(103, "Vikram");

        // Displaying HashMap
        System.out.println("HashMap: " + map);

        // Access value using key
        System.out.println("Student with ID 102: " + map.get(102));

        // Check if key exists
        System.out.println("Contains key 101? " + map.containsKey(101));

        // Remove element
        map.remove(103);
        System.out.println("After removal: " + map);

        // Size of map
        System.out.println("Size: " + map.size());
    }
}
