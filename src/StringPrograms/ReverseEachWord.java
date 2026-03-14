package StringPrograms;

/*
 * Program to reverse each word in a sentence
 * without changing the word order.
 * Example: "Java is fun" -> "avaJ si nuf"
 */

public class ReverseEachWord {

    public static void main(String[] args) {

        // Input sentence
        String str = "Hello World!";

        // Split sentence into words using space as delimiter
        String[] words = str.split(" ");

        // Variable to store final result
        String result = "";

        // Loop through each word
        for (String word : words) {

            // Variable to store reversed word
            String reversedWord = "";

            // Reverse current word
            for (int i = word.length() - 1; i >= 0; i--) {
                reversedWord += word.charAt(i);
            }

            // Append reversed word and a space to result
            result += reversedWord + " ";
        }

        // trim() removes extra space at the end
        System.out.println(result.trim());
    }
}