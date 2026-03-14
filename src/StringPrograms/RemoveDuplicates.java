package StringPrograms;


/*
 * Program to remove duplicate characters from a string
 * Example: "programming" -> "progamin"
 */

public class RemoveDuplicates {

    public static void main(String[] args) {

        // Input string
        String str = "programming";

        // Variable to store result without duplicates
        String result = "";

        // Loop through each character of the string
        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            /*
             * indexOf(ch) checks if character already exists in result.
             * If it returns -1, character is not present,
             * so we append it to result.
             */
            if (result.indexOf(ch) == -1) {
                result += ch;
            }
        }

        // Print final string after removing duplicates
        System.out.println("After removing duplicates: " + result);
    }
}