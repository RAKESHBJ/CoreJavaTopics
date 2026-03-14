package ArrayPrograms;

/*
 * Program to merge two sorted arrays into a single sorted array.
 *
 * Example:
 * arr1 = {1, 3, 5}
 * arr2 = {2, 4, 6}
 *
 * Output:
 * {1, 2, 3, 4, 5, 6}
 *
 * This is the same logic used in the Merge step of Merge Sort.
 */

public class MergeSortedArrays {

    public static void main(String[] args) {

        // Two sorted input arrays
        int[] arr1 = {1, 3, 5};
        int[] arr2 = {2, 4, 6};

        // Result array with combined size
        int[] merged = new int[arr1.length + arr2.length];

        // Pointers for arr1, arr2, and merged array
        int i = 0, j = 0, k = 0;

        /*
         * Compare elements from both arrays
         * and insert smaller one into merged array.
         */
        while (i < arr1.length && j < arr2.length) {

            if (arr1[i] < arr2[j]) {
                merged[k++] = arr1[i++];
            } else {
                merged[k++] = arr2[j++];
            }
        }

        /*
         * Copy remaining elements from arr1 (if any)
         */
        while (i < arr1.length) {
            merged[k++] = arr1[i++];
        }

        /*
         * Copy remaining elements from arr2 (if any)
         */
        while (j < arr2.length) {
            merged[k++] = arr2[j++];
        }

        // Print merged array
        System.out.print("Merged Array: ");
        for (int num : merged) {
            System.out.print(num + " ");
        }
    }
}