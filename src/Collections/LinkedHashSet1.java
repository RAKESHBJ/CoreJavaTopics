package Collections;

import java.util.LinkedHashSet;

/* LinkedHashSet -
 * Does not allow duplicates
✔ Maintains insertion order
✔ Allows one null value
✔ Is not synchronized
 */

public class LinkedHashSet1 {

	public static void main(String[] args) {

        LinkedHashSet<String> set = new LinkedHashSet<>();

        set.add("Java");
        set.add("Python");
        set.add("C++");
        set.add("Java");   // Duplicate ignored
        set.add(null);     // One null allowed

        System.out.println("LinkedHashSet: " + set);

        // Remove element
        set.remove("C++");
        System.out.println("After removal: " + set);

        // Check element
        System.out.println("Contains Python? " + set.contains("Python"));

        // Size
        System.out.println("Size: " + set.size());
    }
}
