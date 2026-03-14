package StringPrograms;

/*
 * Program to perform basic string compression.
 * Consecutive repeating characters are replaced
 * with the character followed by its count.
 * 
 * Example:
 * "aaabb" -> "a3b2"
 */

public class StringCompression {

    public static void main(String[] args) {

        // Input string
        String str = "aaabb";

        // Variable to store compressed result
        String compressed = "";

        // Counter for repeated characters
        int count = 1;

        // Loop through string
        for (int i = 0; i < str.length(); i++) {

            /*
             * Check if next character exists
             * and is same as current character
             */
            if (i < str.length() - 1 &&
                str.charAt(i) == str.charAt(i + 1)) {

                count++;   // Increase count if same character

            } else {

                // Append character and its count
                compressed += str.charAt(i);
                compressed += count;

                // Reset counter for next character
                count = 1;
            }
        }

        System.out.println("Compressed String: " + compressed);
    }
}