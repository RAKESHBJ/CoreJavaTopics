package ArrayPrograms;

/*
 * Program to count even and odd numbers in an array.
 *
 * Example:
 * Input:  {1, 2, 3, 4, 5, 6}
 * Output: Even count = 3, Odd count = 3
 */

public class EvenOddCount {

    public static void main(String[] args) {

        // Input array
        int[] arr = {1, 2, 3, 4, 5, 6};

        // Counters for even and odd numbers
        int even = 0;
        int odd = 0;

        // Traverse the array using enhanced for-loop
        for (int num : arr) {

            /*
             * If number is divisible by 2 (remainder = 0),
             * it is even. Otherwise, it is odd.
             */
            if (num % 2 == 0) {
                even++;
            } else {
                odd++;
            }
        }

        // Print results
        System.out.println("Even count: " + even);
        System.out.println("Odd count: " + odd);
    }
}