package ArrayPrograms;

/*
 * Program to find the maximum and minimum elements in an array.
 * Example:
 * Input:  {4, 2, 9, 1, 5}
 * Output: Maximum = 9, Minimum = 1
 */

public class MaxMinArray {

    public static void main(String[] args) {

        // Input array
        int[] arr = {4, 2, 9, 1, 5};

        /*
         * Assume first element is both max and min initially.
         */
        int max = arr[0];
        int min = arr[0];

        // Traverse array starting from index 1
        for (int i = 1; i < arr.length; i++) {

            // Update max if current element is greater
            if (arr[i] > max) {
                max = arr[i];
            }

            // Update min if current element is smaller
            if (arr[i] < min) {
                min = arr[i];
            }
        }

        // Print results
        System.out.println("Maximum: " + max);
        System.out.println("Minimum: " + min);
    }
}