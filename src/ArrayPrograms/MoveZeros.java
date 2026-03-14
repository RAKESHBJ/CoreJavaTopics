package ArrayPrograms;

/*
 * Program to move all zeros to the end of the array
 * while maintaining the order of non-zero elements.
 *
 * Example:
 * Input:  {0, 1, 0, 3, 12}
 * Output: {1, 3, 12, 0, 0}
 *
 * This solution modifies the array in-place.
 */

public class MoveZeros {

    public static void main(String[] args) {

        // Input array
        int[] arr = {0, 1, 0, 3, 12};

        /*
         * index keeps track of position
         * where next non-zero element should go.
         */
        int index = 0;

        // Step 1: Move all non-zero elements forward
        for (int num : arr) {
            if (num != 0) {
                arr[index++] = num;
            }
        }

        // Step 2: Fill remaining positions with zeros
        while (index < arr.length) {
            arr[index++] = 0;
        }

        // Print updated array
        System.out.print("Array after moving zeros: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}