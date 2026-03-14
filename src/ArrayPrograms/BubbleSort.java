package ArrayPrograms;

/*
 * Program to sort an array using Bubble Sort.
 *
 * Bubble Sort repeatedly compares adjacent elements
 * and swaps them if they are in the wrong order.
 *
 * Example:
 * Input:  {5, 3, 8, 1, 2}
 * Output: {1, 2, 3, 5, 8}
 */

public class BubbleSort {

    public static void main(String[] args) {

        // Input array
        int[] arr = {5, 3, 8, 1, 2};

        int n = arr.length;

        /*
         * Outer loop controls number of passes.
         * After each pass, the largest element
         * moves to its correct position.
         */
        for (int i = 0; i < n - 1; i++) {

            /*
             * Inner loop performs comparisons
             * and swaps adjacent elements if needed.
             */
            for (int j = 0; j < n - 1 - i; j++) {

                // Swap if elements are in wrong order
                if (arr[j] > arr[j + 1]) {

                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        // Print sorted array
        System.out.print("Sorted Array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}