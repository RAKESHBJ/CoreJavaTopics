package Collections;

import java.util.PriorityQueue;

/* Queue (PriorityQueue) - Follows FIFO (First In First Out)
 */

public class Queue1 {

	public static void main(String[] args) {

        PriorityQueue<Integer> queue = new PriorityQueue<>();

        queue.add(10);
        queue.add(5);
        queue.add(20);

        System.out.println("Queue: " + queue);

        System.out.println("Removed: " + queue.poll());
        System.out.println("After Removal: " + queue);
    }
}
