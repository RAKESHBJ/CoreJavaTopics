package ArrayPrograms;

/*
 * Program to print an array in reverse order.
 *
 * Example:
 * Input:  {1, 2, 3, 4, 5}
 * Output: 5 4 3 2 1
 *
 * This version only prints in reverse.
 * It does NOT modify the original array.
 */

public class ReverseArray1 {

    public static void main(String[] args) {

        // Input array
        int[] arr = {1, 2, 3, 4, 5};

        // Traverse array from last index to first
        for (int i = arr.length - 1; i >= 0; i--) {
            System.out.print(arr[i] + " ");
        }
    }
}