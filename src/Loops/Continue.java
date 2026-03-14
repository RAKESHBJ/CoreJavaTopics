package Loops;

/* Continue - Skips current iteration , move to next.
 */

public class Continue {

	public static void main(String[] args) {

        for (int i = 1; i <= 5; i++) {
            if (i == 3) {
                continue;						//	Skips at 3
            }
            System.out.println(i);
        }
}
}