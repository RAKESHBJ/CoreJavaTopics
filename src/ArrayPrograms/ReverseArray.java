package ArrayPrograms;

/*
 * Program to reverse an array in-place.
 * 
 * Example:
 * Input:  {1, 2, 3, 4, 5}
 * Output: {5, 4, 3, 2, 1}
 *
 * This solution uses the two-pointer technique.
 */

public class ReverseArray {

    public static void main(String[] args) {

        // Input array
        int[] arr = {1, 2, 3, 4, 5};

        /*
         * left  -> starts from beginning
         * right -> starts from end
         */
        int left = 0;
        int right = arr.length - 1;

        // Swap elements until pointers meet
        while (left < right) {

            // Swap arr[left] and arr[right]
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            // Move pointers toward center
            left++;
            right--;
        }

        // Print reversed array
        System.out.print("Reversed Array: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}