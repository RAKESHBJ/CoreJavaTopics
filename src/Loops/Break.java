package Loops;

/* Break - Exits the loop immediately.
 */

public class Break {

    public static void main(String[] args) {

        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break;						//	Skips at 5
            }
            System.out.println(i);
        }
    }
}