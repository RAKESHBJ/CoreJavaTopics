package ArrayPrograms;

/*
 * Program to find the second largest element in an array.
 *
 * Example:
 * Input:  {10, 5, 20, 8}
 * Output: 10
 *
 * This solution finds the result in one traversal.
 */

public class SecondLargest {

    public static void main(String[] args) {

        // Input array
        int[] arr = {10, 5, 20, 8};

        /*
         * first  -> stores largest element
         * second -> stores second largest element
         */
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        // Traverse the array
        for (int num : arr) {

            // If current number is greater than first
            if (num > first) {
                second = first;  // Previous largest becomes second
                first = num;     // Update largest

            // If number is between first and second
            } else if (num > second && num != first) {
                second = num;
            }
        }

        // Print result
        if (second == Integer.MIN_VALUE) {
            System.out.println("No second largest element found.");
        } else {
            System.out.println("Second Largest: " + second);
        }
    }
}