package ArrayPrograms;

/*
 * Program to remove duplicates from a SORTED array.
 *
 * Example:
 * Input:  {1, 1, 2, 2, 3, 4, 4}
 * Output: {1, 2, 3, 4}
 *
 * This solution modifies the array in-place
 * and returns the new logical length.
 */

public class RemoveDuplicates {

    public static void main(String[] args) {

        // Input sorted array
        int[] arr = {1, 1, 2, 2, 3, 4, 4};

        // Edge case: empty array
        if (arr.length == 0) {
            System.out.println("Array is empty.");
            return;
        }

        /*
         * index keeps track of position
         * where next unique element should be placed.
         */
        int index = 1;

        // Traverse array starting from second element
        for (int i = 1; i < arr.length; i++) {

            /*
             * Compare current element with previous element.
             * If different, it's a unique element.
             */
            if (arr[i] != arr[i - 1]) {
                arr[index] = arr[i];
                index++;
            }
        }

        // Print updated array (only up to 'index')
        System.out.println("Array after removing duplicates:");
        for (int i = 0; i < index; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}