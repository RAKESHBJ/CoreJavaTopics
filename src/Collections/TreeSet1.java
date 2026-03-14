package Collections;

import java.util.TreeSet;

/* TreeSet - No duplicates , Maintains sorted order
 */

public class TreeSet1 {

	public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();

        set.add(30);
        set.add(10);
        set.add(20);

        System.out.println("TreeSet (Sorted): " + set);
    }
}
