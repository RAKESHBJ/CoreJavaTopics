package ArrayPrograms;

import java.util.HashSet;

/*
 * Program to remove duplicates from an array
 * using HashSet.
 *
 * Example:
 * Input:  {1, 2, 2, 3, 4, 4}
 * Output: [1, 2, 3, 4]
 *
 * Note:
 * HashSet does NOT maintain insertion order.
 */

public class RemoveDuplicates1 {

    public static void main(String[] args) {

        // Input array
        int[] arr = {1, 1, 2, 2, 3, 4, 4};


        // HashSet automatically removes duplicates
        HashSet<Integer> set = new HashSet<>();

        // Add elements to set
        for (int num : arr) {
            set.add(num);
        }

        // Print unique elements
        System.out.println("Array after removing duplicates: " + set);
    }
}