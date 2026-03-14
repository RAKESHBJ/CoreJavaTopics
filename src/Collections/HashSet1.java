package Collections;

/* Set - No duplicates , No order (HashSet) , No index access
 * HashSet - No duplicates allowed ,Does not maintain order
 */

import java.util.HashSet;

public class HashSet1 {

	public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();

        set.add("Java");
        set.add("Python");
        set.add("Java");   // Duplicate ignored

        System.out.println("HashSet Elements: " + set);
    }
}