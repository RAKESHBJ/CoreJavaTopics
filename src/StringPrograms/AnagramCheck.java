package StringPrograms;

import java.util.Arrays;

/*
 * Program to check whether two strings are anagrams.
 * Two strings are anagrams if they contain the same
 * characters in the same frequency but in different order.
 * Example: "listen" and "silent"
 */

public class AnagramCheck {

    public static void main(String[] args) {

        // Input strings
        String str1 = "listen";
        String str2 = "silent";

        /*
         * Convert both strings to character arrays
         * so that we can sort and compare them
         */
        char[] arr1 = str1.toCharArray();
        char[] arr2 = str2.toCharArray();

        // Sort both character arrays
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        /*
         * Arrays.equals() compares both arrays element by element.
         * If they are equal after sorting, they are anagrams.
         */
        if (Arrays.equals(arr1, arr2)) {
            System.out.println("Anagrams");
        } else {
            System.out.println("Not Anagrams");
        }
    }
}