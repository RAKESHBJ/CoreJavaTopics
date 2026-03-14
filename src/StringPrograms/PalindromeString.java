package StringPrograms;

/*
 * Program to check if a string is a palindrome.
 * A palindrome is a word that reads the same forward and backward.
 * Example: "madam", "racecar"
 */

public class PalindromeString {

    public static void main(String[] args) {

        // Original string
        String str = "madam";

        // Reverse the string using StringBuilder
        String reversed = new StringBuilder(str).reverse().toString();

        // Check if original string and reversed string are equal
        if (str.equals(reversed)) {
            System.out.println("Palindrome string: " + str);
        } else {
            System.out.println("Not a palindrome string: " + str);
        }
    }
}