package Collections;

import java.util.LinkedList;

/* LinkedList - Allows duplicates , Maintains insertion order , Faster insert/delete than ArrayList
 */

public class LinkedList1 {

	public static void main(String[] args) {

        LinkedList<String> list = new LinkedList<>();

        //Add element
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        
        //Add at begining /End
        list.addFirst("Orange");
        list.addLast("Grapes");

        System.out.println("LinkedList: " + list);
        
        //Remove First/Last
        list.removeFirst();
        list.removeLast();
        
        System.out.println("Updated record: " +list);
        
    }
}
