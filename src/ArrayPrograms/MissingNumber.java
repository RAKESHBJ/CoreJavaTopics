package ArrayPrograms;

/*
 * Program to find the missing number in an array
 * containing numbers from 1 to n.
 *
 * Example:
 * Input:  {1, 2, 4, 5}
 * n = 5
 * Output: 3
 */

public class MissingNumber {

    public static void main(String[] args) {

        // Input array (one number missing)
        int[] arr = {1, 2, 4, 5};

        // Maximum number in the sequence
        int n = 5;

        /*
         * Step 1: Calculate expected sum of numbers from 1 to n
         * Formula: n * (n + 1) / 2
         */
        int expectedSum = n * (n + 1) / 2;

        /*
         * Step 2: Calculate actual sum of array elements
         */
        int actualSum = 0;
        for (int num : arr) {
            actualSum += num;
        }

        /*
         * Step 3: Missing number = expectedSum - actualSum
         */
        int missingNumber = expectedSum - actualSum;

        System.out.println("Missing number: " + missingNumber);
    }
}