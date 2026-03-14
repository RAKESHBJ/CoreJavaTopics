package StringPrograms;

/*
 * Program to remove extra spaces from a string.
 * It replaces multiple whitespace characters with a single space.
 */

public class RemoveSpaces {

    public static void main(String[] args) {

        // Input string with leading, trailing, and multiple spaces
        String str = "  Hello   World!  ";

        /*
         * \\s+  -> Matches one or more whitespace characters
         * replaceAll() replaces them with a single space " "
         */
        String result = str.replaceAll("\\s+", " ").trim();

        // trim() removes leading and trailing spaces

        System.out.println("After removing extra spaces: " + result);
    }
}