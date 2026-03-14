package ArrayPrograms;

import java.util.HashSet;

/*
 * Program to find the first duplicate element in an array.
 *
 * Example:
 * Input:  {1, 3, 4, 2, 2}
 * Output: 2
 *
 * This solution uses a HashSet to track seen elements.
 */

public class FindDuplicate {

    public static void main(String[] args) {

        // Input array
        int[] arr = {1, 3, 4, 2, 2};

        // HashSet stores unique elements
        HashSet<Integer> set = new HashSet<>();

        // Traverse the array
        for (int num : arr) {

            /*
             * set.add(num) returns:
             * true  -> if element was NOT already present
             * false -> if element already exists (duplicate found)
             */
            if (!set.add(num)) {
                System.out.println("Duplicate number: " + num);
                break;  // Stop after finding first duplicate
            }
        }
    }
}