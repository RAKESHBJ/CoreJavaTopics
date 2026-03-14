package StringPrograms;

/*
 * Program to count the number of words in a sentence.
 * Words are separated by one or more whitespace characters.
 */

public class WordCount {

	public static void main(String[] args) {

		// Input sentence
		String str = "Automation testing with Java";

		/*
		 * trim()       -> Removes leading and trailing spaces
		 * split("\\s+") -> Splits the string based on one or more whitespace characters
		 */
		String[] words = str.trim().split("\\s+");

		// Print total word count
		System.out.println("Word count: " + words.length);
	}
}