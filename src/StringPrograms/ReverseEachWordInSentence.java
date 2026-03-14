package StringPrograms;

/*
 * Program to reverse each word in a sentence
 * without changing the word order.
 * Example: "Hello World!" -> "olleH !dlroW"
 */

public class ReverseEachWordInSentence {

    public static void main(String[] args) {

        // Input sentence
        String str = "Hello World!";

        /*
         * Split sentence into words using space as delimiter
         */
        String[] words = str.split(" ");

        // StringBuilder is efficient for string manipulation
        StringBuilder result = new StringBuilder();

        // Loop through each word
        for (String word : words) {

            /*
             * Reverse each word individually
             * and append it to result
             */
            result.append(new StringBuilder(word).reverse())
                  .append(" ");   // Add space after each word
        }

        // trim() removes extra space at the end
        System.out.println("Reversed words: " + result.toString().trim());
    }
}