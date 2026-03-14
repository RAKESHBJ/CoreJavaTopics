package Collections;

import java.util.LinkedHashMap;

/* LinkedHashMap -
 * Features:
 * Maintains insertion orderAllows one null key
 * Not synchronized
 */

public class LinkedHashMap1 {

	public static void main(String[] args) {

        LinkedHashMap<Integer, String> map = new LinkedHashMap<>();

        map.put(1, "Apple");
        map.put(3, "Mango");
        map.put(2, "Banana");

        System.out.println("LinkedHashMap (Insertion Order): " + map);
    }
}
