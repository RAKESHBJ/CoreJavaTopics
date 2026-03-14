package StringPrograms;

/*
 * Program to check whether a string contains only digits.
 * Example:
 * "123456"  -> Contains only digits
 * "123a56"  -> Contains non-digit characters
 */

public class OnlyDigitsCheck {

    public static void main(String[] args) {

        // Input string
        String str = "123456";

        // Assume string contains only digits initially
        boolean isDigit = true;

        // Loop through each character in the string
        for (int i = 0; i < str.length(); i++) {

            /*
             * Character.isDigit() checks whether the given
             * character is a numeric digit (0–9).
             */
            if (!Character.isDigit(str.charAt(i))) {
                isDigit = false;   // Found a non-digit character
                break;             // No need to check further
            }
        }

        // Print result
        if (isDigit) {
            System.out.println("Contains only digits");
        } else {
            System.out.println("Contains non-digit characters");
        }
    }
}