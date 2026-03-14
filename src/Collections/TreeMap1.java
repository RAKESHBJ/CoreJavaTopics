package Collections;

import java.util.TreeMap;

/* TreeMap - 
 * Features:
 * Key-value pairs
 * Keys are sorted (Natural order)
 * No null key allowed
 * Not synchronized
 */

public class TreeMap1 {

	public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();

        map.put(103, "Rahul");
        map.put(101, "Anita");
        map.put(102, "Vikram");

        System.out.println("TreeMap (Sorted by Key): " + map);
    }
}
